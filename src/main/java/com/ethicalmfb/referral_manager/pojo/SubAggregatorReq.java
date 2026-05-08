package com.ethicalmfb.referral_manager.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.NotEmpty;
import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor

public class SubAggregatorReq {

    private String referrerCode;

    @NotEmpty
    private String referrerAccountNo;

    private String referrerNames;

    @NotEmpty
    private String referralAccountNo;

    @NotEmpty
    private String referralNames;

    private String processedBy;

    private Date inserted_dt;

    private String process_status;

    private Date processed_dt;
}
