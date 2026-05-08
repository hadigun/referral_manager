/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.ethicalmfb.referral_manager.feign;




import com.ethicalmfb.referral_manager.pojo.BaseResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.Map;

/**

 * @author gol

 *  https://cba.payvantageapi.com/api/customer-detail/channel/get-account-detail?accountNumber=1007661305
 *
 *  https://cba.payvantageapi.com/api/customer-detail/channel/get-account-balance?accountNumber=1007661305

 @FeignClient(name = "accountmanager-service", url="https://cba.payvantageapi.com/api", path="customer-detail", configuration = FeignClientConsumerDetailConfig.class)

 , configuration = EthicaCoreFeignClients.class
 */

@FeignClient(name = "accountmanager-service", url="${app.core.url}", path="customer-detail")
public interface CustomerDetailFeign{
    
   @RequestMapping(value = "/channel/get-account-detail", method = RequestMethod.GET)
   public BaseResponse getAccountDetail(@RequestParam("accountNumber") String accountNumber);
   
    @RequestMapping(value = "/channel/get-account-balance", method = RequestMethod.GET)
    public BaseResponse getAccountBalance(@RequestParam("accountNumber") String accountNumber);


    @RequestMapping(value = "/channel/get-customer-detail-inflow", method = RequestMethod.GET)
    BaseResponse getCustomerDetail(@RequestParam("accountNumber") String accountNumber);

    @RequestMapping(value = "/channel/get-account-detail-with-address", method = RequestMethod.GET)
    BaseResponse getCustomerDetailWithAddress(@RequestParam("accountNumber") String accountNumber , @RequestHeader Map<String, String> header);


}
