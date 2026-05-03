package com.siemens.siemgenius.model.dto.openAi;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class Message {

    String role;
    String content;
}
