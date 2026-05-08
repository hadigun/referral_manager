package com.ethicalmfb.referral_manager.repository;

import com.ethicalmfb.referral_manager.entities.SubAggregatorReqEn;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;

import java.util.Optional;

public interface SubAggregatorReqRepo  extends CrudRepository<SubAggregatorReqEn, Integer> {
    @Query(value = "select account_no from sub_aggregator_requests u where u.referral_account_no =:referralAccountNo and process_status ='0'", nativeQuery = true)
    Optional<SubAggregatorReqEn> getReferralAccountNoAndStatus(String referralAccountNo);
}
