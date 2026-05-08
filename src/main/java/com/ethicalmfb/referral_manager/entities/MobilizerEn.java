package com.ethicalmfb.referral_manager.entities;


import com.ethicalmfb.referral_manager.pojo.Mobilizer;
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
@Table(name = "mobilizer_details")
public class MobilizerEn {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    //@JsonIgnore
    private Long id;

    @Column(name = "name")
    private String names;

    @Column(name = "url")
    private String url;

    @Column(name = "status")
    private String status;

    @Column(name = "email")
    private String email;

    @Column(name = "code")
    private String code;

    @Column(name = "phonenumber")
    private String phonenumber;

    @Column(name = "inserted_dt")
    private Date insertedDt;

    @Column(name = "inserted_by")
    private String insertedBy;

    public  MobilizerEn(Mobilizer mobilizer){
        Calendar cal = Calendar.getInstance();
        this.names = mobilizer.getNames();
        this.email = mobilizer.getEmail();
        this.phonenumber = mobilizer.getPhonenumber();
        this.insertedBy = mobilizer.getInsertedBy();
        this.url = mobilizer.getUrl();
        this.code = mobilizer.getCode();
        this.status = "0";
        this.insertedDt = new Timestamp(cal.getTimeInMillis());
    }
}
