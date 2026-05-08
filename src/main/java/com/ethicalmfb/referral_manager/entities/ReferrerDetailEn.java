package com.ethicalmfb.referral_manager.entities;


import com.ethicalmfb.referral_manager.pojo.ReferrerDetail;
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
@Table(name = "referrer_details")
public class ReferrerDetailEn implements Serializable  {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    //@JsonIgnore
    private Integer id;

    @Column(name = "referrer_account_no")
    private String referrerAccountNo;

    @Column(name = "referrer_name")
    private String referrerName;

    @Column(name = "referrer_type")
    private String referrerType;

    @Column(name = "referrer_code")
    private String referrerCode;

    @Column(name = "sub_referrer_code")
    private String subReferrerCode;

    @Column(name = "status")
    private String status;

    @Column(name = "agreement")
    private String agreement;

    @Column(name = "inserted_dt")
    private Date insertedDt;

    @Column(name = "deactivated_dt")
    private Date deactivatedDt;

    @Column(name = "deactivated_by")
    private String deactivatedBy;

    public  ReferrerDetailEn(ReferrerDetail referrerDetail){
        Calendar cal = Calendar.getInstance();
        this.referrerName = referrerDetail.getReferrerName();
        this.referrerAccountNo = referrerDetail.getReferrerAccountNo();
        this.referrerCode = referrerDetail.getReferrerCode();
        this.subReferrerCode = referrerDetail.getSubReferrerCode();
        this.referrerType = referrerDetail.getReferrerType();
        this.agreement = "0";
        this.status = "0";
        this.insertedDt = new Timestamp(cal.getTimeInMillis());

    }
}
