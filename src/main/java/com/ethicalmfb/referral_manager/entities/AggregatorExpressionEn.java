package com.ethicalmfb.referral_manager.entities;

import com.ethicalmfb.referral_manager.pojo.AggregatorExpression;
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
@Table(name = "aggregator_expression_of_interest")
public class AggregatorExpressionEn {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    //@JsonIgnore
    private Long id;

    @Column(name = "firstname")
    private String firstname;
    @Column(name = "lastname")
    private String lastname;

    @Column(name = "phone_number")
    private String phonenumber;

    @Column(name = "email")
    private String email;

    @Column(name = "state_id")
    private int stateId;

    @Column(name = "Lga_id")
    private int lgaId;

    @Column(name = "coverage")
    private String coverage;

    @Column(name = "entity_type")
    private String entityType;


    @Column(name = "mobilizer_code")
    private String mobilizerCode;

    @Column(name = "reg_code")
    private String regCode;

    /*
    @Column(name = "current_partnerships")
    private String currentPartnerships;
*/
    @Column(name = "aggregator_type")
    private String aggregatorType;

    @Column(name = "monthly_sign_off_capacity")
    private String monthlySignoffCapacity;

    @Column(name = "website_or_social_media")
    private String websiteOrSocialMedia;

    @Column(name = "agreed_to_terms")
    private String agreedToTerms;

    @Column(name = "created_at")
    private Date createdAt;

    @Column(name = "updated_at")
    private Date updatedAt;

    @Column(name = "terms_agreed_at")
    private Date termsAgreedAt;

    @Column(name = "status")
    private String status;

    public AggregatorExpressionEn(AggregatorExpression aggExp) {
        Calendar cal = Calendar.getInstance();
        this.firstname = aggExp.getFirstname();
        this.lastname = aggExp.getLastname();
        this.email = aggExp.getEmail();
        this.phonenumber = aggExp.getPhonenumber();
        this.stateId = aggExp.getStateId();
        this.lgaId = aggExp.getLgaId();
        this.coverage = aggExp.getCoverage();
        this.entityType = aggExp.getEntityType();
        this.mobilizerCode = aggExp.getMobilizerCode();
        this.regCode = aggExp.getRegCode();
        // this.existingPlatform = aggExp.getExistingPlatform();
        // this.currentPartnerships  = aggExp.getCurrentPartnerships();
        this.aggregatorType = aggExp.getAggregatorType();
        this.monthlySignoffCapacity = aggExp.getMonthlySignoffCapacity();
        this.websiteOrSocialMedia = aggExp.getWebsiteOrSocialMedia();
        this.agreedToTerms = "1";
        this.status = "1";
        this.createdAt = new Timestamp(cal.getTimeInMillis());
        ;
        this.updatedAt = new Timestamp(cal.getTimeInMillis());
        ;
    }


}
