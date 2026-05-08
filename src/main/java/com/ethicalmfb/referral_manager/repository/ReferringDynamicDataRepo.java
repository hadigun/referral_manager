package com.ethicalmfb.referral_manager.repository;
import com.ethicalmfb.referral_manager.entities.ReferringDynamicDataEn;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ReferringDynamicDataRepo extends CrudRepository<ReferringDynamicDataEn, Integer> {

    Optional<ReferringDynamicDataEn> findById(int id);

    @Query(value = "SELECT referral_name referralName, referral_account_no referralAccountNo , referral_code referralCode FROM referring_details u WHERE u.referrer_code = :referrerCode", nativeQuery = true)
    List<ReferringDynamicDataEn> getReferringDynamicData(@Param("referrerCode") String referrerCode);

    @Override
    List<ReferringDynamicDataEn> findAll();

    long count();
}
