package com.ethicalmfb.referral_manager.pojo;

import java.util.Date;

public interface AggregatorExpressionList {
    String getFirstname();

    String getLastname();

    String getPhonenumber();

    String getEmail();

    int getStateId();

    int getLgaId();

    String getState();

    String getLga();

    String getCoverage();

    String getEntityType();

    String getExistingPlatform();

    String getCurrentPartnerships();

    String getAggregatorType();

    String getMonthlySignoffCapacity();

    String getWebsiteOrSocialMedia();

    String getAgreedToTerms();

    Date getCreatedAt();

    String processedBy();

    Date processedDt();

    String  getMobilizerName();

    String  getUrl();
}
