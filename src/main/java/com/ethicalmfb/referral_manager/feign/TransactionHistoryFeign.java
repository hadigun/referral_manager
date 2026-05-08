/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.ethicalmfb.referral_manager.feign;


import com.ethicalmfb.referral_manager.config.EthicaCoreFeignClients;
import com.ethicalmfb.referral_manager.pojo.BaseResponse;
import com.ethicalmfb.referral_manager.pojo.CummulativeByDateTypeReq;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

/**
 *
 * @author hmd
 */

@FeignClient(name = "transaction-history-service", url="${app.core.url}", path="transaction-history", configuration = EthicaCoreFeignClients.class)
public interface TransactionHistoryFeign {

    @RequestMapping(value = "/get-transaction-by-external-ref", method = RequestMethod.GET)
    public BaseResponse getTransactionByExternalRef(@RequestParam String externalRef, @RequestHeader String authorization);


    @RequestMapping(value = "/channel/get-cummulative-by-date-and-type", method = RequestMethod.POST)
    public BaseResponse getCummulativeByDateType(@RequestBody CummulativeByDateTypeReq cummulativeByDateTypeReq,  @RequestHeader Map<String, String> header);

}
