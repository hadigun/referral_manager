package com.ethicalmfb.referral_manager.repository;

import com.ethicalmfb.referral_manager.entities.AggregatorRequestEn;
import com.ethicalmfb.referral_manager.pojo.AggregatorRequestStats;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;


import java.util.List;
import java.util.Optional;

public interface AggregatorRequestRepo extends CrudRepository<AggregatorRequestEn, Integer> {
    Optional<AggregatorRequestEn> findByReferrerCode(String referrerCode);

    @Query(value = "select * from aggregator_requests u where u.status = :status", nativeQuery = true)
    List<AggregatorRequestEn> findByStatus(String status);

    @Query(value = "select * from aggregator_requests u where u.referrer_account_no =:accountNo", nativeQuery = true)
    List<AggregatorRequestEn> findByAccountNo(String accountNo);

    @Query(value="select count(*) reqCount , status reqStatus from aggregator_requests group by status", nativeQuery = true)
    List<AggregatorRequestStats> getAggregatorRequestStats();

}
