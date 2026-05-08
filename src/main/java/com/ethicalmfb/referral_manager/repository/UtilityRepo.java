package com.ethicalmfb.referral_manager.repository;

import com.ethicalmfb.referral_manager.entities.UtilityEn;
import com.ethicalmfb.referral_manager.pojo.AggregatorTypes;
import com.ethicalmfb.referral_manager.pojo.Lgas;
import com.ethicalmfb.referral_manager.pojo.States;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface UtilityRepo extends JpaRepository<UtilityEn,Long> {

    @Query(value = "select id stateId, name state from states u order by id asc", nativeQuery = true)
    List<States> getStates();

    @Query(value = "select id lgaId, name lga FROM lgas u WHERE u.stateid =:stateId", nativeQuery = true)
    List<Lgas> getLgas(@Param("stateId") String stateId);

    @Query(value = "select aggregator_type aggregatorType, description description from aggregator_types u order by id asc", nativeQuery = true)
    List<AggregatorTypes> getAggregatorTypes();
    @Modifying
    @Query(value = "update txn_token_managers u set u.token = :token, updated_at =:dt WHERE u.provider = :provider", nativeQuery = true)
    int updateToken(@Param("token") String token, @Param("provider") String provider, @Param("dt") String dt);

}
