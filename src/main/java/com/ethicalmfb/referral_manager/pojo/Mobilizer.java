package com.ethicalmfb.referral_manager.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor

public class Mobilizer {
    private String names;
    private String email;
    private String phonenumber;
    private String code;
    private String url;
    private String status;
    private String insertedBy;
    private Date insertedDt;
}
