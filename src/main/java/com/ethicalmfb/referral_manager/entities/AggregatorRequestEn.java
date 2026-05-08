package com.ethicalmfb.referral_manager.entities;

import com.ethicalmfb.referral_manager.pojo.AggregatorRequest;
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
@Table(name = "aggregator_requests")
public class AggregatorRequestEn implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    //@JsonIgnore
    private Integer id;

    @Column(name = "referrer_account_no")
    private String accountNo;

    @Column(name = "account_name")
    private String accountName;

    @Column(name = "public_name")
    private String publicName;

    @Column(name = "referrer_code")
    private String referrerCode;

    @Column(name = "status")
    private String status;

    @Column(name = "reason")
    private String reason;

    @Column(name = "inserted_dt")
    private Date insertedDt;

    @Column(name = "processed_by")
    private String processedBy;

    @Column(name = "processed_dt")
    private Date processedDt;

    public  AggregatorRequestEn(AggregatorRequest aggregatorRequest,  String operation){
        Calendar cal = Calendar.getInstance();
        this.accountName = aggregatorRequest.getAccountName();
        this.accountNo = aggregatorRequest.getAccountNo();
        this.publicName = aggregatorRequest.getPublicName();
        this.referrerCode = aggregatorRequest.getReferrerCode();
        if (operation.equals("I")) {
            this.status = "SUBMITTED";
            this.insertedDt = new Timestamp(cal.getTimeInMillis());
        }
        if (operation.equals("U")) {
            this.status = aggregatorRequest.getStatus();
            this.reason = aggregatorRequest.getReason();
            this.processedBy = aggregatorRequest.getProcessedBy();
            this.processedDt = new Timestamp(cal.getTimeInMillis());
        }

    }

}
