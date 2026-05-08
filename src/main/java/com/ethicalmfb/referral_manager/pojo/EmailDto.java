package com.ethicalmfb.referral_manager.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Map;

@Data
@AllArgsConstructor
@NoArgsConstructor

public class EmailDto {

    private String attachment;
    private String attachmentName;
    private Map<String, String> placeholders;
    private String receiverEmail;
    private String templateName;
}
