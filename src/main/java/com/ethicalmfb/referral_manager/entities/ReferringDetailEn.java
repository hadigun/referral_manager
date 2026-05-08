package com.ethicalmfb.referral_manager.entities;


import com.ethicalmfb.referral_manager.pojo.ReferringDetail;
import com.fasterxml.jackson.annotation.JsonIgnore;

import javax.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.sql.Timestamp;
import java.util.Calendar;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Data
@Table(name = "referring_details")
public class ReferringDetailEn implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
   //@JsonIgnore
    private Long id;

    @Column(name = "referral_name")
    private String referralName;

    @Column(name = "referral_code")
    private String referralCode;

    @Column(name = "referral_account_no")
    private String referralAmountNo;

    @Column(name = "referrer_name")
    private String referrerName;

    @Column(name = "referrer_code")
    private String referrerCode;

    @Column(name = "referrer_account_no")
    private String referrerAccountNo;

    @Column(name = "referrer_type")
    private String referrerType;

    @Column(name = "payment_status")
    private String paymentStatus;

    @Column(name = "payment_ref")
    private String paymentRef;

    @Column(name = "card_collected_status")
    private String cardCollectedStatus;

    @Column(name = "inserted_by")
    @JsonIgnore
    private String insertedBy;

    @Column(name = "updated_by")
    @JsonIgnore
    private String updatedBy;

    @Column(name = "insert_dt")
    @JsonIgnore
    private Timestamp insertedDt;

    @Column(name = "updated_dt")
    @JsonIgnore
    private Timestamp updatedDt;

    public  ReferringDetailEn(ReferringDetail referringData, String operation){
        Calendar cal = Calendar.getInstance();
        this.referralCode = referringData.getReferralCode();
        this.referralName = referringData.getReferralName();
        this.referrerCode = referringData.getReferrerCode();
        this.referrerName = referringData.getReferrerName();
        this.referralAmountNo = referringData.getReferralAccountNo();
        this.referrerAccountNo = referringData.getReferrerAccountNo();
        this.referrerType = referringData.getReferrerType();
        this.paymentStatus = "1";
        this.paymentRef = referringData.getPaymentRef();;
        this.cardCollectedStatus ="1";
        if (operation.equals("I")){
        this.insertedBy = referringData.getInsertedBy();
        this.insertedDt =new Timestamp(cal.getTimeInMillis());
        }
        if (operation.equals("U")){
            this.updatedBy = referringData.getInsertedBy();
            this.updatedDt = new Timestamp(cal.getTimeInMillis());

        }
    }
}
