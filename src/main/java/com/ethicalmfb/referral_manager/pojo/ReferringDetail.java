package com.ethicalmfb.referral_manager.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.NotEmpty;

@Data
@AllArgsConstructor
@NoArgsConstructor

public class ReferringDetail {

    @NotEmpty
    private String referralName;  // the person that is referred
    @NotEmpty
    private String referralCode;
    @NotEmpty
    private String referralAccountNo;
    @NotEmpty
    private String referrerName;  // the person doing referring
    @NotEmpty
    private String referrerCode;
    @NotEmpty
    private String referrerType;

    @NotEmpty
    private String referrerAccountNo;

    @NotEmpty
    private String queryCode;

    private String paymentRef;

    private String insertedBy;

    private String insertedDt;

}
