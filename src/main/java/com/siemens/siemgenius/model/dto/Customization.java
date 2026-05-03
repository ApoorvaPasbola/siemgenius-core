package com.siemens.siemgenius.model.dto;

import java.util.Map;

import lombok.*;

@Data
@Builder
@ToString
@NoArgsConstructor
@AllArgsConstructor
public class Customization
{
    String path;
    boolean fixed;
    Formula formula;
    Map<String, Object> arguments;

    public enum Formula
    {
        INDEX,
        ENUM_UNIQUE,
        RANGE,
        ENUM,
        CURRENT_TIME,
        EXPRESSION,
        GENAI,
        BOOLEAN

    }


}
