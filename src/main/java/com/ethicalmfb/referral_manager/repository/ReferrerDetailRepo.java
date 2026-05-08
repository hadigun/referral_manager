package com.ethicalmfb.referral_manager.repository;

import com.ethicalmfb.referral_manager.entities.AggregatorRequestEn;
import com.ethicalmfb.referral_manager.entities.ReferrerDetailEn;
import com.ethicalmfb.referral_manager.entities.UserWhitelistEn;
import com.ethicalmfb.referral_manager.pojo.ReferrerPaymentDetailResp;
import com.ethicalmfb.referral_manager.pojo.VerifyRefererResp;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;

import java.util.Date;
import java.util.List;
import java.util.Optional;

public interface ReferrerDetailRepo extends CrudRepository<ReferrerDetailEn, Integer> {

    List<ReferrerDetailEn> findByReferrerCode(String referrerCode);

    List<ReferrerDetailEn> findByReferrerAccountNo(String referrerAccountNo);

    @Modifying
    @Query(value = "update referrer_details u set u.status =:status, deactivated_dt =:deactivatedDt, deactivated_by =:deactivatedBy WHERE u.referrer_code =:referrerCode", nativeQuery = true)
    int updateReferrerStatus(@Param("referrerCode") String referrerCode, @Param("status") String status, @Param("deactivatedDt") Date deactivatedDt, @Param("deactivatedBy") String deactivatedBy);


    @Query(value="select referrer_account_no accountNo, referrer_type referrerType, referrer_code referrerCode , referrer_name referrerName from referrer_details u where u.referrer_code =:referrerCode OR u.sub_referrer_code =:referrerCode" , nativeQuery = true)
    List<VerifyRefererResp> verifyReferrer(@Param("referrerCode") String referrerCode);

/*
    @Query(value="select referrer_account_no accountNo, referrer_type referrerType, referrer_code referrerCode , referrer_name referrerName from referrer_details u where u.referrer_code =:referrerCode OR u.sub_referrer_code =:referrerCode union " +
            "select referrer_account_no accountNo, referrer_type referrerType , referrer_code referrerCode, referrer_name referrerName from referring_details u where u.referrer_code =:referrerCode", nativeQuery = true)
    List<VerifyRefererResp> verifyReferrer(@Param("referrerCode") String referrerCode);
*/

    @Query(value = "select referral_name referralName, referrer_name referrerName, referrer_account_no referrerAccountNo, referrer_type referrerType from referring_details " +
            " where referral_account_no =:accountNo and referrer_type = 'AGGREGATOR'", nativeQuery = true)
    Optional<ReferrerPaymentDetailResp> upperLevelDetail(String accountNo);

    @Query(value = "select referral_name referralName, referrer_name referrerName, referrer_account_no referrerAccountNo, referrer_type referrerType from referring_details " +
            " where referral_account_no =:accountNo and  ( referrer_type = 'SUB-AGGREGATOR' or referrer_type = 'INFLUENCER' ) ", nativeQuery = true)
    Optional<ReferrerPaymentDetailResp> lowerLevelDetail(String accountNo);

}


