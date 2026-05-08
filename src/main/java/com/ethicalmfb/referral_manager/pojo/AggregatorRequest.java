package com.ethicalmfb.referral_manager.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.NotEmpty;
import java.util.Date;

@Data
@NoArgsConstructor
@AllArgsConstructor

public class AggregatorRequest {
    @NotEmpty
    private String accountName;

    @NotEmpty
    private String publicName;

    @NotEmpty
    private String referrerCode;

    @NotEmpty
    private String accountNo;

    private String status;

    private String reason;

    private String processedBy;

    private Date inserted_dt;

    private Date process_dt;

}
