package com.ethicalmfb.referral_manager.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor

public class ReferringDynamicData {
    //private Double referralnAmount;  // the person that is referred
    // the payment for the referrer
    private Double referrerOnboardFirstPayAmount;
    private Double referrerOnboardSecondPayAmount;
    private Double referrerRegularPayAmount;
    private Double targetAmount;
    private String referLedgerAccountNumber;
    private String referName;
    private String insertedBy;
  //  private String referralAmount;

}
