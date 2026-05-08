package com.ethicalmfb.referral_manager.pojo;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.Column;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor

public class AggregatorExpression {

    @NotEmpty
    private String firstname;

    @NotEmpty
    private String lastname;

    @NotEmpty
    private String  phonenumber;

    @NotEmpty
    private String  email;

    @NotNull
    private int stateId;

    @NotNull
    private int lgaId;

    private String state;

    private String lga;

    @NotEmpty
    private String coverage;

    private  String entityType;

    @NotEmpty
    private String  mobilizerCode;

    private String  regCode;

    //@NotEmpty
    //private String currentPartnerships;

    @NotEmpty
    private String aggregatorType;

    @NotEmpty
    private String monthlySignoffCapacity;

    private String websiteOrSocialMedia;

    @NotEmpty
    private String agreedToTerms;

    private Date createdAt;

}
