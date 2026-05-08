package com.ethicalmfb.referral_manager.config;

import feign.RequestInterceptor;
import feign.RequestTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;



public class EthicaCoreFeignClients {


    @Value("${app.x-api-key}")
    private String xApiKey;

    @Value("${app.channel-id}")
    private String channelId;

    @Value("${app.core.email}")
    private String coreEmail;


    @Bean
    public RequestInterceptor bearerTokenRequestInterceptor() {
        return new RequestInterceptor() {
            @Override
            public void apply(RequestTemplate template) {
                template.header("channel-Id", channelId );
                template.header("x-api-key", xApiKey );
                template.header("userEmail",coreEmail);
            }
        };
    }
}
