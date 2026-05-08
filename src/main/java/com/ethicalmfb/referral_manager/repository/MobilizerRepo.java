package com.ethicalmfb.referral_manager.repository;

import com.ethicalmfb.referral_manager.entities.AggregatorExpressionEn;
import com.ethicalmfb.referral_manager.entities.MobilizerEn;
import com.ethicalmfb.referral_manager.pojo.AggregatorExpressionList;
import com.ethicalmfb.referral_manager.pojo.VerifyRefererResp;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface MobilizerRepo  extends CrudRepository<MobilizerEn, Long> {

    @Query(value = "select  *  from mobilizer_details a where  phonenumber =:phonenumber or email =:email ", nativeQuery = true)
    List<MobilizerEn> checkAggregatorExpression(@Param("phonenumber") String phonenumber, @Param("email") String email);

    @Query(value="select * from mobilizer_details u where u.code =:code", nativeQuery = true)
    List<MobilizerEn> verifyMobilizerCode(@Param("code") String code);

   // @Query(value="select names from mobilizer_details u where u.code =:code", nativeQuery = true)
    List<MobilizerEn> findByStatus( String status);

    @Modifying
    @Query(value = "update mobilizer_details u set u.status =:status WHERE u.code =:code", nativeQuery = true)
    int changeMobilizerStatus(@Param("code") String code, @Param("status") String status);

}
