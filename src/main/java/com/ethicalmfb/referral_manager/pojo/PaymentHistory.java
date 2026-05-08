package com.ethicalmfb.referral_manager.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.Date;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PaymentHistory {
    private BigDecimal amount;
    private String referrerAccountNo;
    private String referralName;
    private String paymentStatus;
    private String paymentPurpose;
    private String paymentDescription;
    private String paymentRef;
    private Date payment_dt;
}
