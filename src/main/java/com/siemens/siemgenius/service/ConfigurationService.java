package com.siemens.siemgenius.service;

import com.siemens.siemgenius.model.dto.DataAndConfiguration;
import lombok.Data;
import org.springframework.stereotype.Component;

@Component
@Data
public class ConfigurationService
{
    private DataAndConfiguration dataAndConfiguration;
}
