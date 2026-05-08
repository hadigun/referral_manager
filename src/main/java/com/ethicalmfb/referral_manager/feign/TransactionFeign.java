/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.ethicalmfb.referral_manager.feign;


//import com.ethicalmfb.referral_manager.config.EthicaCoreFeignClients;
import com.ethicalmfb.referral_manager.pojo.BaseResponse;

import com.ethicalmfb.referral_manager.pojo.SinglePostRq;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import java.util.Map;

/**
 *
 * @author gol
 *
 * https://cba.payvantageapi.com/api/transaction/single-post-and-authorized
 */

@FeignClient(name = "transaction-service", url="${app.core.url}", path="transaction")
//@FeignClient(name = "transaction-service")
public interface TransactionFeign {
    @RequestMapping(value = "/channel/single-post-and-authorized", method = RequestMethod.POST)
     //public BaseResponse singlePostAndAuth(@RequestBody SinglePostRq singlePostRq );
       public BaseResponse singlePostAndAuth(@RequestBody SinglePostRq singlePostRq, @RequestHeader Map<String, String> header);

}

