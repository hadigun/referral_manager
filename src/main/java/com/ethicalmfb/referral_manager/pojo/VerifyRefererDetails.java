package com.ethicalmfb.referral_manager.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class VerifyRefererDetails {
    private String referrerCode;
    private String accountNo;
    private String referrerType;
    private String referrerName;
    private String queryCode;
}
