package com.ethicalmfb.referral_manager.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import java.sql.Timestamp;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AvailableInvestmentProduct {

    private String name;
    private String description;
    private Timestamp investmentStartDt;
    private String permission;
    private int projectedReturn;
    private int investmentTenure;
    private String investmentProductCode;

}
