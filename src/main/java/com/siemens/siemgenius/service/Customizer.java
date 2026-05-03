package com.siemens.siemgenius.service;

import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.time.Instant;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Random;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.jayway.jsonpath.Configuration;
import com.jayway.jsonpath.DocumentContext;
import com.jayway.jsonpath.JsonPath;
import com.jayway.jsonpath.spi.json.GsonJsonProvider;
import com.siemens.siemgenius.model.dto.Customization;
import com.siemens.siemgenius.model.dto.Metadata;
import lombok.SneakyThrows;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.expression.MapAccessor;
import org.springframework.expression.Expression;
import org.springframework.expression.spel.standard.SpelExpressionParser;
import org.springframework.expression.spel.support.StandardEvaluationContext;
import org.springframework.stereotype.Component;

/**
 * Generator job class
 */
@Slf4j
@Component
public class Customizer
{
    Configuration configuration = Configuration.builder().jsonProvider(new GsonJsonProvider()).build();
    @Autowired
    ConfigurationService configurationService;
    @Autowired
    SmartDataService service;

    private Random random = new Random();

    public static final DateTimeFormatter DATE_TIME_FORMATTER = DateTimeFormatter.ofPattern(
            "yyyy-MM-dd'T'HH:mm:ss.SSS'Z'").withZone(ZoneOffset.UTC);

    private static final List<String> losList = Arrays.asList("free", "free-dense", "dense", "denso-congested",
            "congested");

    private Random rand = SecureRandom.getInstanceStrong();

    private Gson gson = new Gson();

    private List<JsonObject> jsonObjects = new ArrayList<>();
    private boolean initialRun = false;


    public void setInitialRun(boolean initialRun) {
        this.initialRun = initialRun;
    }

    public Customizer() throws NoSuchAlgorithmException
    {
    }

    @SneakyThrows
    public List<JsonObject> execute()
    {
        Metadata runConfig = configurationService.getDataAndConfiguration().getMetadata();
        log.info("Running job for : {}", runConfig);
        if (this.jsonObjects.isEmpty())
        {
            this.jsonObjects = this.prepareInitialDataSet(runConfig);
            return this.jsonObjects;
        }
        List<Integer> randomIndexes = randomIndexes(runConfig.getTotalObjectCount(), runConfig.getBatchCount());

        var lis = randomIndexes.stream().map(index -> {
            final JsonObject data = this.jsonObjects.get(index);
            //Call by reference. Modify the passed object 'data' itself
            customiseData(data, index, runConfig, initialRun);
            return data;
        }).toList();
        this.setInitialRun(false);
        return lis;
    }

    private List<JsonObject> prepareInitialDataSet(Metadata runConfig)
    {
        List<JsonObject> objects = new ArrayList<>();
        for (int i = 0; i < runConfig.getTotalObjectCount(); i++)
        {
            JsonObject data = gson.fromJson(configurationService.getDataAndConfiguration().getSampleData(),
                    JsonObject.class).deepCopy();
            customiseData(data, i, runConfig, true);
            objects.add(data);
        }
        return objects;
    }

    private List<Integer> randomIndexes(int messageCount, int batchCount)
    {
        List<Integer> arr = new ArrayList<>();
        while (arr.size() < batchCount)
        {
            int r = random.nextInt(messageCount);
            if (!arr.contains(r))
                arr.add(r);
        }
        return arr;
    }

    private void customiseData(JsonObject data, int i, Metadata runConfig, boolean initialRun)
    {
        runConfig.getCustomizations().stream().filter(customization -> initialRun || !customization.isFixed())
                .forEach(customization -> customiseData(data, i, runConfig, customization));
    }

    private void customiseData(JsonObject data, int index, Metadata runConfig, Customization customization)
    {
        switch (customization.getFormula())
        {
            case INDEX:
                calculateIndex(data, index, customization);
                break;
            case ENUM_UNIQUE:
                calculateEnumUnique(data, index, customization);
                break;
            case ENUM:
                calculateEnum(data, index, customization);
                break;
            case RANGE:
                calculateRange(data, index, customization);
                break;
            case CURRENT_TIME:
                calculateCurrentTime(data, index, customization);
                break;
            case EXPRESSION:
                calculateExpression(data, index, customization);
                break;
            case GENAI:
                calculateGenAI(data, index, customization);
                break;
            case BOOLEAN:
                calculateBoolean(data, index, customization);
                break;
            default:
        }
    }

    private void calculateBoolean(JsonObject data, int index, Customization customization){
        updateProperty(data, customization.getPath(), random.nextBoolean());
    }

    private void calculateGenAI(JsonObject data, int index, Customization customization)
    {
        if(!customization.getArguments().containsKey("list")){
            String promptKey = customization.getArguments().get("promptKey").toString();
            String count = customization.getArguments().get("count").toString();
            final String result = this.service.getSmartData(promptKey, count);
            final JsonObject jsonObject = gson.fromJson(result, JsonObject.class);

            final List list = gson.fromJson(jsonObject.getAsJsonArray(jsonObject.keySet().stream().findFirst().get()), ArrayList.class);
            customization.getArguments().put("list", Objects.requireNonNullElse(list, Collections.emptyList()));
        }
        final List list = (List) customization.getArguments().get("list");
        int r = random.nextInt(list.size());
        updateProperty(data, customization.getPath(), list.get(r));

    }

    private void calculateIndex(JsonObject data, int index, Customization customization)
    {
        // TODO: need to use type property from configuration
        int id = ((Double) customization.getArguments().get("offset")).intValue() + index;
        updateProperty(data, customization.getPath(), id);
    }

    private void calculateEnumUnique(JsonObject data, int index, Customization customization)
    {
        List<?> list = ((List) customization.getArguments().get("list"));
        updateProperty(data, customization.getPath(), list.get(index));
    }

    private void calculateEnum(JsonObject data, int index, Customization customization)
    {
        List list = ((List) customization.getArguments().get("list"));
        int r = random.nextInt(list.size());
        updateProperty(data, customization.getPath(), list.get(r));
    }

    private void calculateRange(JsonObject data, int index, Customization customization)
    {
        List list = (List) customization.getArguments().get("range");
        int maxValue = ((Double) list.get(1)).intValue();
        int minValue = ((Double) list.get(0)).intValue();
        int r = random.nextInt(maxValue - minValue +1) + minValue;
        updateProperty(data, customization.getPath(), r);
    }

    private void calculateCurrentTime(JsonObject data, int index, Customization customization)
    {
        long latencySeconds = ((Double) customization.getArguments().get("latencySeconds")).longValue();
        updateProperty(data, customization.getPath(),
                DATE_TIME_FORMATTER.format(Instant.now().minusSeconds(latencySeconds)));
    }

    @SneakyThrows
    private void calculateExpression(JsonObject data, int index, Customization customization)
    {
        String expression = customization.getArguments().get("expression").toString();
        StandardEvaluationContext context = createContextForObject(gson.fromJson(data, Map.class));
        Object result = evaluateSpelExpression(expression, context);
        updateProperty(data, customization.getPath(), result);

    }

    private static StandardEvaluationContext createContextForObject(Object object)
    {
        // ObjectMapper objectMapper = new ObjectMapper();
        // final Map jsonNode = objectMapper.readValue(gson.toJson(data), Map.class);
        // Parse JSON string into a StandardEvaluationContext
        StandardEvaluationContext context = new StandardEvaluationContext(object);
        context.addPropertyAccessor(new MapAccessor());
        context.setRootObject(object);
        return context;
    }

    private static Object evaluateSpelExpression(String expression, StandardEvaluationContext context)
    {
        SpelExpressionParser parser = new SpelExpressionParser();
        Expression exp = parser.parseExpression(expression);
        return exp.getValue(context);
    }

    private void updateProperty(JsonObject data, String name, Object value)
    {
        DocumentContext documentContext = JsonPath.using(configuration).parse(data);
        documentContext.set(name, value);
    }
}
