package com.ethicalmfb.referral_manager.entities;

import com.ethicalmfb.referral_manager.pojo.SubAggregatorReq;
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
@Table(name = "sub_aggregator_requests")
public class SubAggregatorReqEn {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    //@JsonIgnore
    private Integer id;

    @Column(name = "referrer_code")
    private String referrerCode;

    @Column(name = "referrer_account_no")
    private String referrerAccountNo;

    @Column(name = "referrer_names")
    private String referrerNames;

    @Column(name = "referral_account_no")
    private String referralAccountNo;

    @Column(name = "referral_names")
    private String referralNames;

    @Column(name = "processed_by")
    private String processedBy;

    @Column(name = "inserted_dt")
    private Date insertedDt;

    @Column(name = "process_status")
    private String  processStatus;

    @Column(name = "processed_dt")
    private Date processedDt;

    public SubAggregatorReqEn(SubAggregatorReq subAggregatorReq,String processStatus, String operation){
        Calendar cal = Calendar.getInstance();
        this.referrerCode = subAggregatorReq.getReferrerCode();
        this.referrerAccountNo = subAggregatorReq.getReferrerAccountNo();
        this.referrerNames = subAggregatorReq.getReferrerNames();
        this.referralAccountNo = subAggregatorReq.getReferralAccountNo();
        this.referralNames = subAggregatorReq.getReferralNames();
        this.processStatus = processStatus;
        if (operation.equals("I")){
         //   this.insertedBy = referringData.getInsertedBy();
            this.insertedDt =new Timestamp(cal.getTimeInMillis());
        }
        if (operation.equals("U")){
            this.processedBy = subAggregatorReq.getProcessedBy();
            this.processedDt = new Timestamp(cal.getTimeInMillis());
        }

    }

}
