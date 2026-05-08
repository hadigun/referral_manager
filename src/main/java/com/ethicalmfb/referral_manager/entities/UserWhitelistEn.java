package com.ethicalmfb.referral_manager.entities;


import com.ethicalmfb.referral_manager.pojo.UserWhitelist;
import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;
import java.sql.Timestamp;
import java.util.Calendar;
import java.util.Date;


@Entity
@NoArgsConstructor
@AllArgsConstructor
@Data
@Table(name = "user_whitelists")

public class UserWhitelistEn {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    //@JsonIgnore
    private Integer id;

    @Column(name = "account_no")
    private String accountNo;

    @Column(name = "referrer_code")
    private String referrerCode;

    @JsonIgnore
    @Column(name = "password")
    private String password;

    @Column(name = "status")
    private String  status;

    @Column(name = "role")
    private String  role;

    @Column(name = "names")
    private String names;

    @Column(name = "email")
    private String email;

    @Column(name = "password_status_change")
    private String passwordStatusChange;

    @Column(name = "inserted_dt")
    private Date insertedDt;

    public UserWhitelistEn(UserWhitelist userWhitelist){
        Calendar cal = Calendar.getInstance();
        this.accountNo = userWhitelist.getAccountNo();
        this.referrerCode = userWhitelist.getReferrerCode();
        this.password = userWhitelist.getPassword();
        this.passwordStatusChange = "1";
        this.status = userWhitelist.getStatus();
        this.role = userWhitelist.getRole();
        this.names = userWhitelist.getNames();
        this.email = userWhitelist.getEmail();
        this.insertedDt = new Timestamp(cal.getTimeInMillis());

    }

}
