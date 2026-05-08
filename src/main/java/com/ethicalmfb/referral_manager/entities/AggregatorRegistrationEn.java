package com.ethicalmfb.referral_manager.entities;


import com.ethicalmfb.referral_manager.pojo.AggregatorRegistration;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;
import java.sql.Timestamp;
import java.util.Calendar;
import java.util.Date;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Data
@Table(name = "aggregator_enrollments")
public class AggregatorRegistrationEn {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    //@JsonIgnore
    private Long id;

    @Column(name = "account_no")
    private String accountNo;

    @Column(name = "status")
    private String status;

    @Column(name = "referrer_code")
    private String referrerCode;

    @Column(name = "sub_referrer_code")
    private String subReferrerCode;

    @Column(name = "inserted_dt")
    private Date insertedDt;

    public AggregatorRegistrationEn(AggregatorRegistration aggReg){
        Calendar cal = Calendar.getInstance();
        this.accountNo = aggReg.getAccountNo();
        this.referrerCode = aggReg.getReferrerCode();
        this.status = aggReg.getStatus();
        this.subReferrerCode = aggReg.getSubReferrerCode();
        this.insertedDt  = new Timestamp(cal.getTimeInMillis());
    }

}
