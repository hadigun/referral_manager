package com.ethicalmfb.referral_manager.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SingleTransferResp {
    private String transRef;
    private String transactionDate;
    private String responseCode;
    private String responseText;

}
