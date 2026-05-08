package com.ethicalmfb.referral_manager.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor

public class CummulativeByDateTypeReq {

    private String accountNumber;
    private String endDate;
    private String startDate;
    private String[] transType;

}
