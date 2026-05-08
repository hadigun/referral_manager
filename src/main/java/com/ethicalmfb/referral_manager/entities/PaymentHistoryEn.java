package com.ethicalmfb.referral_manager.entities;

import com.ethicalmfb.referral_manager.pojo.PaymentHistory;
import com.ethicalmfb.referral_manager.pojo.ReferringDetail;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;
import java.io.Serializable;
import java.math.BigDecimal;
import java.sql.Timestamp;
import java.util.Calendar;
import java.util.Date;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Data
@Table(name = "refering_payment_logs")
public class PaymentHistoryEn implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    //@JsonIgnore
    private Integer id;

    @Column(name = "referrer_account_no")
    private String referrerAccountNo;

    @Column(name = "referral_name")
    private String referralName;

    @Column(name = "amount")
    private BigDecimal amount;

    @Column(name = "payment_status")
    private String paymentStatus;

    @Column(name = "payment_description")
    private String paymentDescription;

    @Column(name = "payment_purpose")
    private String paymentPurpose;

    @Column(name = "payment_ref")
    private String paymentRef;

    @Column(name = "payment_dt")
    private Date payment_dt;

    public  PaymentHistoryEn(PaymentHistory paymentHistory){
        Calendar cal = Calendar.getInstance();
        this.referralName = paymentHistory.getReferralName();
        this.referrerAccountNo = paymentHistory.getReferrerAccountNo();
        this.paymentPurpose = paymentHistory.getPaymentPurpose();
        this.amount = paymentHistory.getAmount();
        this.paymentStatus = paymentHistory.getPaymentStatus();
        this.paymentDescription = paymentHistory.getPaymentDescription();
        this.paymentRef = paymentHistory.getPaymentRef();
        this.payment_dt = new Timestamp(cal.getTimeInMillis());

    }

}
