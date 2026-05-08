package com.ethicalmfb.referral_manager.repository;


import com.ethicalmfb.referral_manager.entities.ReferringDetailEn;
import com.ethicalmfb.referral_manager.pojo.*;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;


@Repository
public interface ReferringDetailRepo extends CrudRepository<ReferringDetailEn, Long> {

    List<ReferringDetailEn> findByReferrerCode(String ReferrerCode);

    @Override
    List<ReferringDetailEn> findAll();

    long countByReferrerCode(String referrerCode);

    @Query(value = "select count(*) referrerTypeCount, referrer_type referrerType\n" +
            "from referring_details where referrer_account_no = :referrerAccountNo group by referrer_type", nativeQuery = true)
    List<ReferrerTypeStat> getReferrerStats(@Param("referrerAccountNo") String referrerAccountNo);


    @Query(value = "select count(*) referrerTypeCount, referrer_type referrerType\n" +
            "from referring_details where referrer_code = :referrerCode group by referrer_type", nativeQuery = true)
    List<ReferrerTypeStat> getIndividualReferrerStats(@Param("referrerCode") String referrerCode);


    @Query(value = "select count(distinct(referrer_account_no)) referrerTypeCount,referrer_type referrerType from referrer_details group by referrer_type", nativeQuery = true)
    List<ReferrerTypeStat> getReferrerTypeStats();

    @Query(value = "SELECT referrer_code referrerCode, referrer_name referrerName, referrer_account_no referrerAccountNo , referrer_type referrerType FROM referrer_details u WHERE u.referrer_type = :referrerType", nativeQuery = true)
    List<ReferrerTypeDetail> getReferrerTypeList(@Param("referrerType") String referrerType);

    @Query(value = "SELECT referral_name referralName, referral_account_no referralAccountNo , referral_code referralCode FROM referring_details u WHERE u.referrer_code = :referrerCode", nativeQuery = true)
    List<ReferralDetail> getReferrals(@Param("referrerCode") String referrerCode);


    @Query(value = "select  (select ifnull(count(*),0) from referrer_details where referrer_type = 'AGGREGATOR') aggregatorCount , " +
            " (select ifnull(count(*),0) from referring_details where referrer_type like 'AGG%' and referrer_account_no in (select referrer_account_no from aggregator_requests where status = 'APPROVED')) activeAggregatorCount ," +
            " (select ifnull(count(*),0) from referring_details where referrer_type = 'SUB-AGGREGATOR') subAggregatorCount, " +
            " (select ifnull(sum(amount), 0)  from refering_payment_logs where referrer_account_no in (select referrer_account_no from referrer_details where referrer_type = 'AGGREGATOR' )) totalEarned from dual", nativeQuery = true)
    List<AggregatorDetailStats> getAggregatorStats();


    @Query(value = "select sum(amount) amountEarned, count(*) referrerCount , referrer_name referrerName from referrer_details a, refering_payment_logs b where\n" +
            "  a.referrer_type = 'AGGREGATOR' and a.referrer_account_no = b.referrer_account_no group by a.referrer_account_no", nativeQuery = true)
    List<AggregatorKpi> getAggregatorKpi();


    @Query(value = "select * from referring_details where payment_status =:paymentStatus" , nativeQuery = true)
    List<ReferringDetailEn> getReferringDetail(@Param("paymentStatus") String paymentStatus);



    @Modifying
    @Query(value = "update referring_details u set u.payment_status = :status WHERE u.id =:id", nativeQuery = true)
    int updateReferringDetails(@Param("id") long id, @Param("status") String status);

/*
    long count();



aggregator_count
select count(*) from referrer_details where referrer_type = 'AGGREGATOR'

active_agg
select count(*) from referring_details where referrer_type like 'AGG%'  and
referrer_account_no in (select referrer_account_no from aggregator_requests where status = 'APPROVED')

sub_agg_count
select count(*) from referring_details where referrer_type = 'SUB-AGGREGATOR'

total-earned
select ifnull(sum(amount), 0)  from refering_payment_logs where
referrer_account_no in (select referrer_account_no from referrer_details where referrer_type = 'AGGREGATOR' )


table list
  select sum(amount), count(*), referrer_name from referrer_details a, refering_payment_logs b where
  a.referrer_type = 'AGGREGATOR' and a.referrer_account_no = b.referrer_account_no group by a.referrer_account_no
    */
}
