package com.ethicalmfb.referral_manager.repository;

import com.ethicalmfb.referral_manager.entities.AggregatorRegistrationEn;
import org.springframework.data.repository.CrudRepository;

import java.util.List;

public interface AggregatorRegistrationRepo extends CrudRepository<AggregatorRegistrationEn, Long> {

    List<AggregatorRegistrationEn> findByStatus(String status);
    List<AggregatorRegistrationEn> findAll();

}
