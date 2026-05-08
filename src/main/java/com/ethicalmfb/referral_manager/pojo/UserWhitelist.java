package com.ethicalmfb.referral_manager.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.NotEmpty;
@Data
@AllArgsConstructor
@NoArgsConstructor

public class UserWhitelist {

    @NotEmpty
    private String accountNo;

    private String referrerCode;

    private String password;

    private String email;

    private String names;

    private String status;

    private String passwordStatusChange;

    @NotEmpty
    private String role;

}
