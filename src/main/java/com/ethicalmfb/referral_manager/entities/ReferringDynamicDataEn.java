package com.ethicalmfb.referral_manager.entities;

import com.ethicalmfb.referral_manager.pojo.ReferringDynamicData;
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
@Table(name = "referring_dynamic_datas")
// This is a configuration table that store the amount to be pay for the referral model.
public class ReferringDynamicDataEn implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    //@JsonIgnore
    private Integer id;

    @Column(name = "referral_onboard_first_pay_amount")
    private Double referrerOnboardFirstPayAmount;;

    @Column(name = "referral_onboard_second_pay_amount")
    private Double referrerOnboardSecondPayAmount;;

    @Column(name = "referrer_regular_pay_amount")
    private Double referrerRegularPayAmount;

    @Column(name = "target_amount")
    private Double targetAmount;

    @Column(name = "refer_ledger_account_no")
    private String referLedgerAccountNumber;

    @Column(name = "refer_name")
    private String referName;;

    @Column(name = "inserted_by")
    @JsonIgnore
    private String insertedBy;

    @Column(name = "updated_by")
    @JsonIgnore
    private String updatedBy;

    @Column(name = "inserted_dt")
    @JsonIgnore
    private Timestamp insertedDt;

    @Column(name = "updated_dt")
    @JsonIgnore
    private Timestamp updatedDt;

    public ReferringDynamicDataEn(ReferringDynamicData referringDynamicData, String operation) {
        Calendar cal = Calendar.getInstance();
        this.referrerOnboardFirstPayAmount = referringDynamicData.getReferrerOnboardFirstPayAmount();
        this.referrerOnboardSecondPayAmount = referringDynamicData.getReferrerOnboardSecondPayAmount();
        this.referrerRegularPayAmount= referringDynamicData.getReferrerRegularPayAmount();
        this.referLedgerAccountNumber = referringDynamicData.getReferLedgerAccountNumber();
        this.referName = referringDynamicData.getReferName();
        this.targetAmount = referringDynamicData.getTargetAmount();
        if (operation.equals("I")) {
            this.insertedBy = referringDynamicData.getInsertedBy();
            this.insertedDt = new Timestamp(cal.getTimeInMillis());
        }

        if (operation.equals("U")) {
            this.updatedBy = referringDynamicData.getInsertedBy();
            this.updatedDt = new Timestamp(cal.getTimeInMillis());
        }
    }

}
