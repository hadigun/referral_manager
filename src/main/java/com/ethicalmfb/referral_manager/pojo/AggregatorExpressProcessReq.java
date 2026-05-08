package com.ethicalmfb.referral_manager.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.NotEmpty;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AggregatorExpressProcessReq {
    @NotEmpty
    private String status;
    @NotEmpty
    private String email;
    @NotEmpty
    private String processedBy;
    private String processedDt;
}
