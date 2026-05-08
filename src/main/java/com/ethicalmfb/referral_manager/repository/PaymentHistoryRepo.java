package com.ethicalmfb.referral_manager.repository;

import com.ethicalmfb.referral_manager.entities.PaymentHistoryEn;
import com.ethicalmfb.referral_manager.entities.ReferrerDetailEn;
import com.ethicalmfb.referral_manager.pojo.ReferralDetail;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PaymentHistoryRepo extends CrudRepository<PaymentHistoryEn, Integer> {

    @Query(value = "select * from refering_payment_logs u where u.account_no = :accountNo and date(u.payment_dt) between :startDt and :endDt", nativeQuery = true)
    List<PaymentHistoryEn> getPaymentHistory(String accountNo, String startDt, String endDt);

    @Query(value = "select ifnull(sum(amount), 0) total_amount_earned from refering_payment_logs where referrer_account_no = :accountNo and payment_status = '0' ", nativeQuery = true)
    Optional<Double> getTotalEarned(@Param("accountNo") String accountNo);


    @Query(value = "select ifnull(sum(amount), 0) total_amount_earned from refering_payment_logs a , referrer_details b where b.referrer_code =:referrerCode and a.payment_status = '0' \n" +
            "and a.referrer_account_no = b.referrer_account_no", nativeQuery = true)
    Optional<Double> getTotalEarnedByReferrerCode(@Param("referrerCode") String referrerCode);

    /* @Query(value = "SELECT referral_name referralName, referral_account_no referralAccountNo , referral_code referralCode FROM referring_details u WHERE u.referrer_code = :referrerCode", nativeQuery = true)
    List<ReferralDetail> getReferrals(@Param("referrerCode") String referrerCode);
   */
}

