package com.siemens.siemgenius.model.dto;

import java.io.Serializable;
import java.util.List;

import lombok.*;

/**
 * Run time configuration for data generator
 */
@Data
@Builder
@ToString
@NoArgsConstructor
@AllArgsConstructor
public class Metadata implements Serializable {
    private int totalObjectCount;
    private int batchCount;
    private List<Customization> customizations;
}
