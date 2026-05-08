package com.ethicalmfb.referral_manager.repository;

import com.ethicalmfb.referral_manager.entities.AggregatorExpressionEn;

import com.ethicalmfb.referral_manager.pojo.AggregatorExpressionList;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;

import java.util.Date;
import java.util.List;
import java.util.Optional;

public interface AggregatorExpressionRepo extends CrudRepository<AggregatorExpressionEn, Long> {

    Optional<AggregatorExpressionEn> findByEmail(String email);

    @Query(value = "select a.created_at, a.phone_number phonenumber, a.email, d.name mobilizerName , d.url , d.name mobilizer_name ,  d.code ,  a.state_id stateId, a.lga_id lgaId, a.coverage, " +
            "a.entity_type entityType, a.aggregator_type aggregatorType, a.monthly_sign_off_capacity monthlySignoffCapacity, " +
            "a.website_or_social_media  websiteOrSocialMedia, a.agreed_to_terms agreedToTerms, a.terms_agreed_at termsAgreedAt, a.status, a.firstname, a.lastname, " +
            "b.name state, c.name lga from aggregator_expression_of_interest a, states b, lgas c , mobilizer_details d where " +
            "a.state_id = b.id and a.lga_id =c.id and b.id = c.stateid and a.mobilizer_code = d.code", nativeQuery = true)
    List<AggregatorExpressionList> getAggregatorExpression();

    @Query(value = "select  a.phone_number phonenumber from aggregator_expression_of_interest a where  phone_number =:phonenumber or email =:email ", nativeQuery = true)
    List<AggregatorExpressionList> checkAggregatorExpression(@Param("phonenumber") String phonenumber,@Param("email") String email);

    @Query(value = "select  a.created_at,  a.phone_number phonenumber, a.email,  d.name mobilizerName , d.url,  d.code  , a.state_id stateId, a.lga_id lgaId, a.coverage, " +
            " a.entity_type entityType, a.aggregator_type aggregatorType, a.monthly_signoff_capacity monthlySignoffCapacity, " +
            " a.website_or_social_media  websiteOrSocialMedia, a.agreed_to_terms agreedToTerms, a.terms_agreed_at termsAgreedAt, a.status, a.firstname, a.lastname, " +
            " b.name state, c.name lga, a.processed_by processedBy , a.processed_dt processedDt from aggregator_expression_of_interest a, states b, " +
            "lgas c,  mobilizer_details d  where a.state_id = b.id and a.lga_id =c.id and b.id = c.stateid and a.mobilizer_code = d.code and a.status =:status", nativeQuery = true)
    List<AggregatorExpressionList> getAggregatorExpressionStatus(String status);

    @Query(value = "select a.created_at, a.phone_number phonenumber, a.email,  d.name mobilizerName , d.url, d.code , a.state_id stateId, a.lga_id lgaId, a.coverage, " +
            " a.entity_type entityType, a.aggregator_type aggregatorType, a.monthly_signoff_capacity monthlySignoffCapacity, " +
            " a.website_or_social_media  websiteOrSocialMedia, a.agreed_to_terms agreedToTerms, a.terms_agreed_at termsAgreedAt, a.status, a.firstname, a.lastname, " +
            " b.name state, c.name lga, a.processed_by processedBy , a.processed_dt processedDt from aggregator_expression_of_interest a, states b, " +
            "lgas c,  mobilizer_details d  where a.state_id = b.id and a.lga_id =c.id and b.id = c.stateid and a.mobilizer_code = d.code and d.code=:code", nativeQuery = true)
    List<AggregatorExpressionList> getAggregatorByMobilizerCode(String code);

    @Modifying
    @Query(value = "update aggregator_expression_of_interest u set u.status =:status, u.processed_by =:processedBy, u.processed_dt =:processedDt , u.reg_code =:regCode where u.email =:email", nativeQuery = true)
    int updateAggregatorExpression(@Param("status") String status, @Param("processedBy") String processedBy, @Param("processedDt") Date processedDt, @Param("email") String email, @Param("regCode") String regCode);

    @Modifying
    @Query(value = "update aggregator_expression_of_interest u set u.reg_code =:regCode where u.email =:email", nativeQuery = true)
    int updateAggregatorExpressionRegCode(@Param("regCode") String regCode,  @Param("email") String email);

    @Query(value="select * from aggregator_expression_of_interest u where u.reg_code =:regCode and status='0'", nativeQuery = true)
    List<AggregatorExpressionEn> verifyRegCode(@Param("regCode") String regCode);

}
