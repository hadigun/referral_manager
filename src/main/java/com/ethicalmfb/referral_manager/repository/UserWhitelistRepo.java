package com.ethicalmfb.referral_manager.repository;

import com.ethicalmfb.referral_manager.entities.AggregatorRequestEn;
import com.ethicalmfb.referral_manager.entities.ReferringDynamicDataEn;
import com.ethicalmfb.referral_manager.entities.UserWhitelistEn;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;

import java.util.Date;
import java.util.List;
import java.util.Optional;

public interface UserWhitelistRepo extends CrudRepository<UserWhitelistEn, Integer> {

    Optional<UserWhitelistEn> findByAccountNo(String accountNo);

    Optional<UserWhitelistEn> findByEmail(String email);

    @Query(value="select * from user_whitelists u where u.email =:username and u.password =:password", nativeQuery = true)
    Optional<UserWhitelistEn> login(@Param("username") String username, @Param("password") String password);

    // 1
    @Modifying
    @Query(value = "update user_whitelists u set u.status =:status WHERE u.email =:email", nativeQuery = true)
    int updateAdminStatus(@Param("email") String email, @Param("status") String status);
    // 2
    @Modifying
    @Query(value = "update user_whitelists u set u.password_status_change = '0', password=:password  WHERE u.email =:email", nativeQuery = true)
    int updateAdminPassword( @Param("email") String email,  @Param("password") String password);

    // 3
    @Modifying
    @Query(value = "update user_whitelists u set u.password=:password  WHERE u.email =:email", nativeQuery = true)
    int changeAdminPassword( @Param("email") String email,  @Param("password") String password);



}
