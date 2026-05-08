package com.ethicalmfb.referral_manager.pojo;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor

public class EmailRequest {

    private String emailActive;
    private EmailDto emailDto;
}
