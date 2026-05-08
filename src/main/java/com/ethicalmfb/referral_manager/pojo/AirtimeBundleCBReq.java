package com.ethicalmfb.referral_manager.pojo;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AirtimeBundleCBReq {
    private String txnId;
    private Double amount;
    private String accountNo;
}
