package com.ethicalmfb.referral_manager.pojo;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.NotEmpty;
import java.util.Date;

@Data
@NoArgsConstructor
@AllArgsConstructor

public class ReferrerDetail {

    @NotEmpty
    private String referrerName;

    @NotEmpty
    private String referrerAccountNo;

    @NotEmpty
    private String referrerCode;

    private String subReferrerCode;

    @NotEmpty
    private String referrerType;

    private String status;

    private Date insertedDt;

    private Date deactivatedDt;

    private Date deactivatedBy;


}
