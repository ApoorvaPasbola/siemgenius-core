package com.siemens.siemgenius.model.dto;

import com.google.gson.JsonObject;
import lombok.Data;

@Data
public class DataAndConfiguration
{
    private Metadata metadata;
    private JsonObject sampleData;
    private EndpointConfiguration endpointConfiguration;
}
