package com.ethicalmfb.referral_manager.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.NotEmpty;
import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor

public class AggregatorRegistration {

    @NotEmpty
    private String accountNo;

    private String status;
    private String referrerCode;
    private String subReferrerCode; //code to be given to sub aggregator to registration
    private Date insertedDt;

}
