//package com.siemens.siemgenius;
//
//import java.net.URI;
//import java.net.http.HttpClient;
//import java.net.http.HttpRequest;
//import java.net.http.HttpResponse;
//import java.nio.charset.StandardCharsets;
//
//public class GPT3CountryNames {
//
//    public static void main(String[] args) {
//        String apiKey = "YOUR_OPENAI_API_KEY"; // Replace with your OpenAI API key
//
//        try {
//            String gpt3Endpoint = "https://api.openai.com/v1/chat/completions";
//            String prompt = "Generate a list of 10 country names:";
//
//            String requestBody = "{ \"prompt\": \"" + prompt + "\", \"max_tokens\": 5 }";
//
//            String rbody = "{\"model\": \"gpt-3.5-turbo\",\n" + "    \"messages\": [\n" + "      {\n"
//                    + "        \"role\": \"system\",\n"
//                    + "        \"content\": \"You are a helpful assistant.\"\n"
//                    + "      },\n" + "      {\n" + "        \"role\": \"user\",\n"
//                    + "        \"content\": \"Generate a list of 10 country names:\"\n"
//                    + "      }\n" + "    ]\n" + "  }";
//
//            HttpRequest request = HttpRequest.newBuilder()
//                    .uri(URI.create(gpt3Endpoint))
//                    .header("Content-Type", "application/json")
//                    .header("Authorization", "Bearer " + apiKey)
//                    .POST(HttpRequest.BodyPublishers.ofString(rbody, StandardCharsets.UTF_8))
//                    .build();
//
//            HttpClient client = HttpClient.newHttpClient();
//
//            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
//
//            // Check the response status
//            int statusCode = response.statusCode();
//            System.out.println("Response Code: " + statusCode);
//
//            // Print the response body
//            String responseBody = response.body();
//            System.out.println("Response Body: " + responseBody);
//
//            // You can parse and process the response as needed
//
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
//    }
//}
