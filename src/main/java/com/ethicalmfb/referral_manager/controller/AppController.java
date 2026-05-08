package com.ethicalmfb.referral_manager.controller;


//import com.ethicalmfb.referral_manager.config.JwtAdmin;
//import com.ethicalmfb.referral_manager.config.JwtMobile;
//import com.ethicalmfb.referral_manager.config.JwtUtil;
import com.ethicalmfb.referral_manager.pojo.*;
import com.ethicalmfb.referral_manager.service.AppService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
//import org.springframework.security.authentication.AuthenticationManager;
//import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
//import org.springframework.security.core.userdetails.UserDetails;
//import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCrypt;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import javax.validation.Valid;
import java.util.HashMap;
import java.util.Map;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/ref_api")
public class AppController {

    @Autowired
    AppService appService;

    /*
    @Autowired
    JwtMobile jwtMobile;

    @Autowired
    JwtAdmin jwtAdmin;


    /*
    private final AuthenticationManager authManager;
    private final JwtUtil jwtUtil ;
    private final UserDetailsService userDetailsService ;

    public AppController(AuthenticationManager authManager,
                          JwtUtil jwtUtil,
                          UserDetailsService userDetailsService) {
        this.authManager = authManager;
        this.jwtUtil = jwtUtil;
        this.userDetailsService = userDetailsService;
    }


    @PostMapping("/login")
    public ResponseEntity<LoginResp> login(@RequestBody LoginReq request) {
        // Authenticate username & password
        authManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getUsername(), request.getPassword()
                )
        );

        // Load user and generate token
        UserDetails userDetails = userDetailsService.loadUserByUsername(request.getUsername());
        String token = jwtUtil.generateToken(userDetails.getUsername());

        return ResponseEntity.ok(new LoginResp(token, userDetails.getUsername()));
    }

 */

    // Protected endpoint example
    @GetMapping("/profile")
    public ResponseEntity<String> profile() {
        return ResponseEntity.ok("You are authenticated!");
    }


    @RequestMapping(value = "/login", method = RequestMethod.POST)
    public ResponseEntity<?> login(@RequestBody LoginReq loginReq) {
        BaseResponse responseData = appService.login(loginReq);
        HttpStatus httpStatus = (responseData.getStatusCode() == 200) ? HttpStatus.OK : HttpStatus.BAD_REQUEST;
        return new ResponseEntity<>(responseData, httpStatus);
    }

    @GetMapping("/hello")
    public String hello(@RequestParam(value = "name", defaultValue = "World") String name) {

        return String.format("Hello %s!", name);
    }

    @GetMapping("/helloo")
    public String helloo(@RequestParam(value = "name", defaultValue = "World") String name) {
        return String.format("Helloo  %s!", name);
    }

    /*
    @GetMapping("/roi-jzb-method")
    public String jzbMethod(@RequestParam(value = "name", defaultValue = "test jzb investment method") String name) {
        appService.roiModel1();
        return String.format("Hello %s!", name);
    }

    @RequestMapping(value = "/get-referring-data", method = RequestMethod.GET)
    public ResponseEntity<?> getBusinessSector(@RequestParam(value = "business-sector-code") String businessSectorCode) {
        BaseResponse responseData = appService.getBusinessSector(businessSectorCode);
        HttpStatus httpStatus = (responseData.getStatusCode() == 200) ? HttpStatus.OK : HttpStatus.BAD_REQUEST;
        return new ResponseEntity<>(responseData, httpStatus);
    }
    */

    // "MOBILE"
    @RequestMapping(value = "/is-referrer-exist", method = RequestMethod.GET)
    public ResponseEntity<?> isReferrerExist(HttpServletRequest headerReq, @Valid @RequestParam(value = "account-no") String accountNo) {
        ResponseEntity<?> re = new ResponseEntity<>(new BaseResponse(300, "Token Expired", null), HttpStatus.UNAUTHORIZED);
       // if (!jwtMobile.isTokenValid(headerReq)) {
            BaseResponse responseData = appService.isReferrerExist(accountNo);
            HttpStatus httpStatus = (responseData.getStatusCode() == 200) ? HttpStatus.OK : HttpStatus.BAD_REQUEST;
            re = new ResponseEntity<>(responseData, httpStatus);
       // }
        return re;
    }

    //status:: submitted = 1 , approved = 0 , declined = 2;
    @RequestMapping(value = "/save-aggregator-expression", method = RequestMethod.POST)
    public ResponseEntity<?> saveAggregatorExpression(HttpServletRequest headerReq,  @Valid @RequestBody AggregatorExpression aggregatorExpression) {
        ResponseEntity<?> re = new ResponseEntity<>(new BaseResponse(300, "Token Expired", null), HttpStatus.UNAUTHORIZED);
        // if (!jwtAdmin.isTokenValid(headerReq)) {
        BaseResponse responseData = appService.saveAggregatorExpress(aggregatorExpression);
        HttpStatus httpStatus = (responseData.getStatusCode() == 200) ? HttpStatus.OK : HttpStatus.BAD_REQUEST;
        re = new ResponseEntity<>(responseData, httpStatus);
        //   }
        return re;
    }

    //status:: submitted = 1 , approved = 0 , declined = 2;
    @RequestMapping(value = "/aggregator-expression-process", method = RequestMethod.POST)
    public ResponseEntity<?> aggregatorRegistration(HttpServletRequest headerReq, @Valid @RequestBody AggregatorExpressProcessReq aggregatorExpressProcessReq) {
        ResponseEntity<?> re = new ResponseEntity<>(new BaseResponse(300, "Token Expired", null), HttpStatus.UNAUTHORIZED);
        // if (!jwtAdmin.isTokenValid(headerReq)) {
        BaseResponse responseData = appService.aggregatorRegistrationProcess(aggregatorExpressProcessReq);
        HttpStatus httpStatus = (responseData.getStatusCode() == 200) ? HttpStatus.OK : HttpStatus.BAD_REQUEST;
        re = new ResponseEntity<>(responseData, httpStatus);
        //   }
        return re;
    }

   //status:: submitted = 1 , approved = 0 , declined = 2;
    @RequestMapping(value = "/aggregator-expression-list", method = RequestMethod.GET)
    public ResponseEntity<?> aggregatorExpressionList(HttpServletRequest headerReq, @RequestParam(value = "status") String status) {
        ResponseEntity<?> re = new ResponseEntity<>(new BaseResponse(300, "Token Expired", null), HttpStatus.UNAUTHORIZED);
        // if (!jwtAdmin.isTokenValid(headerReq)) {
        BaseResponse responseData = appService.aggregatorExpressList(status);
        HttpStatus httpStatus = (responseData.getStatusCode() == 200) ? HttpStatus.OK : HttpStatus.BAD_REQUEST;
        re = new ResponseEntity<>(responseData, httpStatus);
        //   }
        return re;
    }

    @RequestMapping(value = "/aggregator-registration", method = RequestMethod.POST)
    public ResponseEntity<?> aggregatorRegistration(HttpServletRequest headerReq, @Valid @RequestBody AggregatorRegistration aggregatorRegistration) {
        ResponseEntity<?> re = new ResponseEntity<>(new BaseResponse(300, "Token Expired", null), HttpStatus.UNAUTHORIZED);
        // if (!jwtAdmin.isTokenValid(headerReq)) {
        BaseResponse responseData = appService.saveAggregatorRegistration( aggregatorRegistration );
        HttpStatus httpStatus = (responseData.getStatusCode() == 200) ? HttpStatus.OK : HttpStatus.BAD_REQUEST;
        re = new ResponseEntity<>(responseData, httpStatus);
        //   }
        return re;
    }

    // change admin password.
    @RequestMapping(value = "/change-admin-password", method = RequestMethod.POST)
    public ResponseEntity<?> changeAdminPassword(HttpServletRequest headerReq,  @Valid @RequestBody UpdateAdminPasswordReq updateAdminPasswordReq) {
        ResponseEntity<?> re = new ResponseEntity<>(new BaseResponse(300, "Token Expired", null), HttpStatus.UNAUTHORIZED);
        //  if (!jwtAdmin.isTokenValid(headerReq)) {
        BaseResponse responseData = appService.changeAdminPwd(updateAdminPasswordReq);
        HttpStatus httpStatus = (responseData.getStatusCode() == 200) ? HttpStatus.OK : HttpStatus.BAD_REQUEST;
        re = new ResponseEntity<>(responseData, httpStatus);
        //  }
        return re;
    }

    // Update admin password.
    @RequestMapping(value = "/update-admin-password", method = RequestMethod.POST)
    public ResponseEntity<?> updateAdminPassword(HttpServletRequest headerReq,  @Valid @RequestBody UpdateAdminPasswordReq updateAdminPasswordReq) {
        ResponseEntity<?> re = new ResponseEntity<>(new BaseResponse(300, "Token Expired", null), HttpStatus.UNAUTHORIZED);
        //  if (!jwtAdmin.isTokenValid(headerReq)) {
        BaseResponse responseData = appService.updateAdminPwd(updateAdminPasswordReq);
        HttpStatus httpStatus = (responseData.getStatusCode() == 200) ? HttpStatus.OK : HttpStatus.BAD_REQUEST;
        re = new ResponseEntity<>(responseData, httpStatus);
        //  }
        return re;
    }



    // Create admin user.
    @RequestMapping(value = "/create-admin", method = RequestMethod.POST)
    public ResponseEntity<?> createAdmin(HttpServletRequest headerReq,  @Valid @RequestBody UserWhitelist userWhitelist) {
        ResponseEntity<?> re = new ResponseEntity<>(new BaseResponse(300, "Token Expired", null), HttpStatus.UNAUTHORIZED);
        //  if (!jwtAdmin.isTokenValid(headerReq)) {
        BaseResponse responseData = appService.createAdmin(userWhitelist);
        HttpStatus httpStatus = (responseData.getStatusCode() == 200) ? HttpStatus.OK : HttpStatus.BAD_REQUEST;
        re = new ResponseEntity<>(responseData, httpStatus);
        //  }
        return re;
    }


    // get admins. (APP Admin, Aggregator, Sub Aggregator, and influencer)
    @RequestMapping(value = "/admins", method = RequestMethod.GET)
    public ResponseEntity<?> admins(HttpServletRequest headerReq) {
        ResponseEntity<?> re = new ResponseEntity<>(new BaseResponse(300, "Token Expired", null), HttpStatus.UNAUTHORIZED);
        //  if (!jwtAdmin.isTokenValid(headerReq)) {
        BaseResponse responseData = appService.adminList();
        HttpStatus httpStatus = (responseData.getStatusCode() == 200) ? HttpStatus.OK : HttpStatus.BAD_REQUEST;
        re = new ResponseEntity<>(responseData, httpStatus);
        //  }
        return re;
    }

    // get admin status. (APP Admin, Aggregator, Sub Aggregator, and influencer)
    @RequestMapping(value = "/update-admin-status", method = RequestMethod.GET)
    public ResponseEntity<?> updateAdminStatus(HttpServletRequest headerReq,  @Valid @RequestParam(value = "email") String email,   @Valid @RequestParam(value = "status") String status) {
        ResponseEntity<?> re = new ResponseEntity<>(new BaseResponse(300, "Token Expired", null), HttpStatus.UNAUTHORIZED);
        //  if (!jwtAdmin.isTokenValid(headerReq)) {
        BaseResponse responseData = appService.updateAdminStatus(email,status);
        HttpStatus httpStatus = (responseData.getStatusCode() == 200) ? HttpStatus.OK : HttpStatus.BAD_REQUEST;
        re = new ResponseEntity<>(responseData, httpStatus);
        //  }
        return re;
    }

    // get Account Details
    @RequestMapping(value = "/get_account_details", method = RequestMethod.GET)
    public ResponseEntity<?> getAccountDetails(HttpServletRequest headerReq,  @Valid @RequestParam(value = "account-no") String accountNo) {
        ResponseEntity<?> re = new ResponseEntity<>(new BaseResponse(300, "Token Expired", null), HttpStatus.UNAUTHORIZED);
        //  if (!jwtAdmin.isTokenValid(headerReq)) {
        BaseResponse responseData = appService.getAccountDetails(accountNo);
        HttpStatus httpStatus = (responseData.getStatusCode() == 200) ? HttpStatus.OK : HttpStatus.BAD_REQUEST;
        re = new ResponseEntity<>(responseData, httpStatus);
        //  }
        return re;
    }

    //"MOBILE"
    @RequestMapping(value = "/save-aggregator-request", method = RequestMethod.POST)
    public ResponseEntity<?> saveAggregatorRequest(HttpServletRequest headerReq, @Valid @RequestBody AggregatorRequest aggregatorRequest) {
        ResponseEntity<?> re = new ResponseEntity<>(new BaseResponse(300, "Token Expired", null), HttpStatus.UNAUTHORIZED);
      //  if (!jwtMobile.isTokenValid(headerReq)) {
            BaseResponse responseData = appService.saveAggregatorRequest(aggregatorRequest);
            HttpStatus httpStatus = (responseData.getStatusCode() == 200) ? HttpStatus.OK : HttpStatus.BAD_REQUEST;
            re = new ResponseEntity<>(responseData, httpStatus);
       // }
        return re;
    }

    // to verify if referrer exist and share the details
    @RequestMapping(value = "/verify-referrer", method = RequestMethod.GET)
    public ResponseEntity<?> verifyReferrer(HttpServletRequest headerReq, @Valid @RequestParam(value = "referrer-code") String referrerCode) {
        ResponseEntity<?> re = new ResponseEntity<>(new BaseResponse(300, "Token Expired", null), HttpStatus.UNAUTHORIZED);
        // if (!jwtMobile.isTokenValid(headerReq)) {
            BaseResponse responseData = appService.verifyReferrer(referrerCode);
            HttpStatus httpStatus = (responseData.getStatusCode() == 200) ? HttpStatus.OK : HttpStatus.BAD_REQUEST;
            re = new ResponseEntity<>(responseData, httpStatus);
        // }
        return re;
     }

    @RequestMapping(value = "/save-sub-aggregator-request", method = RequestMethod.POST)
    public ResponseEntity<?> saveSubAggregatorRequest(HttpServletRequest headerReq, @Valid @RequestBody SubAggregatorReq subAggregatorReq) {
        ResponseEntity<?> re = new ResponseEntity<>(new BaseResponse(300, "Token Expired", null), HttpStatus.UNAUTHORIZED);
      //  if (!jwtMobile.isTokenValid(headerReq)) {
        if (true) {
            BaseResponse responseData = appService.saveSubAggregatorRequest(subAggregatorReq);
            HttpStatus httpStatus = (responseData.getStatusCode() == 200) ? HttpStatus.OK : HttpStatus.BAD_REQUEST;
            re = new ResponseEntity<>(responseData, httpStatus);
        }
        return re;
    }
 /*   @RequestMapping(value = "/update-aggregator-request", method = RequestMethod.POST)
    public ResponseEntity<?> updateAggregatorRequest(@Valid @RequestBody AggregatorRequest aggregatorRequest) {
        BaseResponse responseData = appService.updateAggregatorRequest(aggregatorRequest);
        HttpStatus httpStatus = (responseData.getStatusCode() == 200) ? HttpStatus.OK : HttpStatus.BAD_REQUEST;
        return new ResponseEntity<>(responseData, httpStatus);
    }*/

    @RequestMapping(value = "/get-aggregator-request-status", method = RequestMethod.POST)
    public ResponseEntity<?> getAggregatorRequestStatus(HttpServletRequest headerReq, @Valid @RequestParam(value = "account-no") String accountNo) {
        ResponseEntity<?> re = new ResponseEntity<>(new BaseResponse(300, "Token Expired", null), HttpStatus.UNAUTHORIZED);
      //  if (!jwtAdmin.isTokenValid(headerReq)) {
            BaseResponse responseData = appService.getAggregatorRequestStatus(accountNo);
            HttpStatus httpStatus = (responseData.getStatusCode() == 200) ? HttpStatus.OK : HttpStatus.BAD_REQUEST;
            re = new ResponseEntity<>(responseData, httpStatus);
      //  }
        return re;
    }

    //"MOBILE"
    @RequestMapping(value = "/get-aggregator-detail", method = RequestMethod.GET)
    public ResponseEntity<?> saveAggregatorRequest(HttpServletRequest headerReq, @Valid @RequestParam(value = "referrer-code") String referrerCode) {
        ResponseEntity<?> re = new ResponseEntity<>(new BaseResponse(300, "Token Expired", null), HttpStatus.UNAUTHORIZED);
     //   if (!jwtMobile.isTokenValid(headerReq)) {
            BaseResponse responseData = appService.getAggregatorDetail(referrerCode);
            HttpStatus httpStatus = (responseData.getStatusCode() == 200) ? HttpStatus.OK : HttpStatus.BAD_REQUEST;
            re = new ResponseEntity<>(responseData, httpStatus);
     //   }
        return re;
    }

    @RequestMapping(value = "/get-aggregator-requests", method = RequestMethod.GET)
    public ResponseEntity<?> getAggregatorRequests(HttpServletRequest headerReq) {
        ResponseEntity<?> re = new ResponseEntity<>(new BaseResponse(300, "Token Expired", null), HttpStatus.UNAUTHORIZED);
      //  if (!jwtMobile.isTokenValid(headerReq)) {
            BaseResponse responseData = appService.getAggregatorRequests();
            HttpStatus httpStatus = (responseData.getStatusCode() == 200) ? HttpStatus.OK : HttpStatus.BAD_REQUEST;
            re = new ResponseEntity<>(responseData, httpStatus);
//        }
        return re;
    }

    // get aggregator request stats/count based on status
    //  {
    //        "declined-count": 0,
    //        "submitted-count": 1,
    //        "approved-count": 2
    //    }
    @RequestMapping(value = "/get-aggregator-request-stats", method = RequestMethod.GET)
    public ResponseEntity<?> getAggregatorRequestStats(HttpServletRequest headerReq) {
        ResponseEntity<?> re = new ResponseEntity<>(new BaseResponse(300, "Token Expired", null), HttpStatus.UNAUTHORIZED);
      //  if (!jwtAdmin.isTokenValid(headerReq)) {
            BaseResponse responseData = appService.getAggregatorRequestStats();
            HttpStatus httpStatus = (responseData.getStatusCode() == 200) ? HttpStatus.OK : HttpStatus.BAD_REQUEST;
            re = new ResponseEntity<>(responseData, httpStatus);
       // }
        return re;
    }

    @RequestMapping(value = "/get-aggregator-request-by-status", method = RequestMethod.GET)
    public ResponseEntity<?> getAggregatorRequestByStatus(HttpServletRequest headerReq, @Valid @RequestParam(value = "status") String status) {
        ResponseEntity<?> re = new ResponseEntity<>(new BaseResponse(300, "Token Expired", null), HttpStatus.UNAUTHORIZED);
      //  if (!jwtAdmin.isTokenValid(headerReq)) {
            BaseResponse responseData = appService.getAggregatorRequestByStatus(status);
            HttpStatus httpStatus = (responseData.getStatusCode() == 200) ? HttpStatus.OK : HttpStatus.BAD_REQUEST;
            re = new ResponseEntity<>(responseData, httpStatus);
      //  }
        return re;
    }

    @RequestMapping(value = "/get-aggregator-request-details", method = RequestMethod.GET)
    public ResponseEntity<?> getAggregatorRequestDetails(HttpServletRequest headerReq, @Valid @RequestParam(value = "referrer-code") String referrerCode) {
        ResponseEntity<?> re = new ResponseEntity<>(new BaseResponse(300, "Token Expired", null), HttpStatus.UNAUTHORIZED);
     //   if (!jwtAdmin.isTokenValid(headerReq)) {
            BaseResponse responseData = appService.getAggregatorRequestDetails(referrerCode);
            HttpStatus httpStatus = (responseData.getStatusCode() == 200) ? HttpStatus.OK : HttpStatus.BAD_REQUEST;
            re = new ResponseEntity<>(responseData, httpStatus);
      //  }
        return re;
    }


    @RequestMapping(value = "/update-aggregator-request", method = RequestMethod.POST)
    public ResponseEntity<?> updateAggregatorRequest(HttpServletRequest headerReq, @Valid @RequestBody AggregatorResponse aggregatorResponse) {
        ResponseEntity<?> re = new ResponseEntity<>(new BaseResponse(300, "Token Expired", null), HttpStatus.UNAUTHORIZED);
      //  if (!jwtAdmin.isTokenValid(headerReq)) {
            BaseResponse responseData = appService.aggregatorRequestResponse(aggregatorResponse);
            HttpStatus httpStatus = (responseData.getStatusCode() == 200) ? HttpStatus.OK : HttpStatus.BAD_REQUEST;
            re = new ResponseEntity<>(responseData, httpStatus);
      //  }
        return re;
    }

    /* callback endpoint for the onboarding for referring operation */
    //"MOBILE"
    @RequestMapping(value = "/save-referring-data", method = RequestMethod.POST)
    public ResponseEntity<?> saveReferringDetail(HttpServletRequest headerReq, @Valid @RequestBody ReferringDetail referringDetail) {
            BaseResponse responseData = appService.saveReferringDetail(referringDetail);
            HttpStatus httpStatus = (responseData.getStatusCode() == 200) ? HttpStatus.OK : HttpStatus.BAD_REQUEST;
            return new ResponseEntity<>(responseData, httpStatus);
    }

    @RequestMapping(value = "/get-aggregator-stats", method = RequestMethod.GET)
    public ResponseEntity<?> getAggregatorData(HttpServletRequest headerReq) {
        ResponseEntity<?> re = new ResponseEntity<>(new BaseResponse(300, "Token Expired", null), HttpStatus.UNAUTHORIZED);
      //  if (!jwtAdmin.isTokenValid(headerReq)) {
            BaseResponse responseData = appService.getAggregatorStats();
            HttpStatus httpStatus = (responseData.getStatusCode() == 200) ? HttpStatus.OK : HttpStatus.BAD_REQUEST;
            re = new ResponseEntity<>(responseData, httpStatus);
       // }
        return re;
    }

    @RequestMapping(value = "/get-aggregator-kpi", method = RequestMethod.GET)
    public ResponseEntity<?> getAggregatorKpiList(HttpServletRequest headerReq) {
        ResponseEntity<?> re = new ResponseEntity<>(new BaseResponse(300, "Token Expired", null), HttpStatus.UNAUTHORIZED);
       // if (!jwtAdmin.isTokenValid(headerReq)) {
            BaseResponse responseData = appService.getAggregatorKpi();
            HttpStatus httpStatus = (responseData.getStatusCode() == 200) ? HttpStatus.OK : HttpStatus.BAD_REQUEST;
            re = new ResponseEntity<>(responseData, httpStatus);
      //  }
        return re;
    }


    @RequestMapping(value = "/save-referring-dynamic-data", method = RequestMethod.POST)
    public ResponseEntity<?> saveReferringDynamicData(HttpServletRequest headerReq, @Valid @RequestBody ReferringDynamicData referralDynamicData) {
        ResponseEntity<?> re = new ResponseEntity<>(new BaseResponse(300, "Token Expired", null), HttpStatus.UNAUTHORIZED);
       // if (!jwtAdmin.isTokenValid(headerReq)) {
            BaseResponse responseData = appService.saveReferringDynamicData(referralDynamicData);
            HttpStatus httpStatus = (responseData.getStatusCode() == 200) ? HttpStatus.OK : HttpStatus.BAD_REQUEST;
            re = new ResponseEntity<>(responseData, httpStatus);
     //   }
        return re;
    }

    @RequestMapping(value = "/get-referrers", method = RequestMethod.GET)
    public ResponseEntity<?> getReferrers(HttpServletRequest headerReq) {
        ResponseEntity<?> re = new ResponseEntity<>(new BaseResponse(300, "Token Expired", null), HttpStatus.UNAUTHORIZED);
      //  if (!jwtAdmin.isTokenValid(headerReq)) {
            BaseResponse responseData = appService.getReferrers();
            HttpStatus httpStatus = (responseData.getStatusCode() == 200) ? HttpStatus.OK : HttpStatus.BAD_REQUEST;
            re = new ResponseEntity<>(responseData, httpStatus);
       // }
        return re;
    }


    //    {
    //        "direct-code-referred-count": 1,
    //        "aggregator-code-referred-count": 2
    //    }
    //"MOBILE"
    @RequestMapping(value = "/get-referrer-stats", method = RequestMethod.GET)
    public ResponseEntity<?> getReferrerStats(HttpServletRequest headerReq, @Valid @RequestParam(value = "account-no") String accountNo) {
        ResponseEntity<?> re = new ResponseEntity<>(new BaseResponse(300, "Token Expired", null), HttpStatus.UNAUTHORIZED);
       // if (!jwtMobile.isTokenValid(headerReq)) {
            BaseResponse responseData = appService.getReferrerStats(accountNo);
            HttpStatus httpStatus = (responseData.getStatusCode() == 200) ? HttpStatus.OK : HttpStatus.BAD_REQUEST;
            re = new ResponseEntity<>(responseData, httpStatus);
       // }
        return re;
    }

    @RequestMapping(value = "/get-referrer-stats-for-admin", method = RequestMethod.GET)
    public ResponseEntity<?> getReferrerStatsForAdmin(HttpServletRequest headerReq, @Valid @RequestParam(value = "referrer-code") String referrerCode) {
        ResponseEntity<?> re = new ResponseEntity<>(new BaseResponse(300, "Token Expired", null), HttpStatus.UNAUTHORIZED);
       // if (!jwtAdmin.isTokenValid(headerReq)) {
            BaseResponse responseData = appService.getReferrerStatsForAdmin(referrerCode);
            HttpStatus httpStatus = (responseData.getStatusCode() == 200) ? HttpStatus.OK : HttpStatus.BAD_REQUEST;
            re = new ResponseEntity<>(responseData, httpStatus);
      //  }
        return re;
    }

    //{"aggregator_count" : 0, "sub_aggregator_count" : 0 , "non_aggregator_count" : 0 }
    @RequestMapping(value = "/get-referrer-type-stats", method = RequestMethod.GET)
    public ResponseEntity<?> getReferrerTypeStats(HttpServletRequest headerReq) {
        ResponseEntity<?> re = new ResponseEntity<>(new BaseResponse(300, "Token Expired", null), HttpStatus.UNAUTHORIZED);
      //  if (!jwtAdmin.isTokenValid(headerReq)) {
            BaseResponse responseData = appService.getReferrerTypeStats();
            HttpStatus httpStatus = (responseData.getStatusCode() == 200) ? HttpStatus.OK : HttpStatus.BAD_REQUEST;
            re = new ResponseEntity<>(responseData, httpStatus);
        //}
        return re;
    }

    // to get all customer depending on the referrer type (AGG, SUB, NON). e.g if the referrer type is AGG, it will list all Aggregators.
    @RequestMapping(value = "/get-referrer-type-list", method = RequestMethod.GET)
    public ResponseEntity<?> getReferrerTypeList(HttpServletRequest headerReq, @RequestParam(value = "referrer-type") String referrerType) {
        ResponseEntity<?> re = new ResponseEntity<>(new BaseResponse(300, "Token Expired", null), HttpStatus.UNAUTHORIZED);
      //  if (!jwtAdmin.isTokenValid(headerReq)) {
            BaseResponse responseData = appService.getReferrerTypeList(referrerType);
            HttpStatus httpStatus = (responseData.getStatusCode() == 200) ? HttpStatus.OK : HttpStatus.BAD_REQUEST;
            re = new ResponseEntity<>(responseData, httpStatus);
       // }
        return re;
    }

    // to get the customer belongs to each referrer.
    @RequestMapping(value = "/get-referrals", method = RequestMethod.GET)
    public ResponseEntity<?> getReferrals(HttpServletRequest headerReq, @RequestParam(value = "referrer-code") String referrerCode) {
        ResponseEntity<?> re = new ResponseEntity<>(new BaseResponse(300, "Token Expired", null), HttpStatus.UNAUTHORIZED);
       // if (!jwtAdmin.isTokenValid(headerReq)) {
            BaseResponse responseData = appService.getReferrals(referrerCode);
            HttpStatus httpStatus = (responseData.getStatusCode() == 200) ? HttpStatus.OK : HttpStatus.BAD_REQUEST;
            re = new ResponseEntity<>(responseData, httpStatus);
       // }
        return re;
    }

    // to get the customer belongs to each referrer.
    @RequestMapping(value = "/get-referral-count", method = RequestMethod.GET)
    public ResponseEntity<?> getReferralCount(HttpServletRequest headerReq, @RequestParam(value = "referrer-code") String referrerCode) {
        ResponseEntity<?> re = new ResponseEntity<>(new BaseResponse(300, "Token Expired", null), HttpStatus.UNAUTHORIZED);
        // if (!jwtAdmin.isTokenValid(headerReq)) {
        BaseResponse responseData = appService.getReferralCount(referrerCode);
        HttpStatus httpStatus = (responseData.getStatusCode() == 200) ? HttpStatus.OK : HttpStatus.BAD_REQUEST;
        re = new ResponseEntity<>(responseData, httpStatus);
        // }
        return re;
    }

    // get-payment-history
    @RequestMapping(value = "/get-payment-history", method = RequestMethod.GET)
    public ResponseEntity<?> getPaymentHistory(HttpServletRequest headerReq, @RequestParam(value = "account-no") String accountNo, @RequestParam(value = "start-dt") String startDt, @RequestParam(value = "end-dt") String endDt) {
        ResponseEntity<?> re = new ResponseEntity<>(new BaseResponse(300, "Token Expired", null), HttpStatus.UNAUTHORIZED);
      //  if (!jwtAdmin.isTokenValid(headerReq)) {
            BaseResponse responseData = appService.getPaymentHistory(accountNo, startDt, endDt);
            HttpStatus httpStatus = (responseData.getStatusCode() == 200) ? HttpStatus.OK : HttpStatus.BAD_REQUEST;
            re = new ResponseEntity<>(responseData, httpStatus);
       // }
        return re;
    }

    // Create Aggregator via admin, aggregator is part of referrer .
    @RequestMapping(value = "/create-aggregator", method = RequestMethod.POST)
    public ResponseEntity<?> createAggregator(HttpServletRequest headerReq,  @Valid @RequestBody ReferrerDetail referrerDetail) {
        ResponseEntity<?> re = new ResponseEntity<>(new BaseResponse(300, "Token Expired", null), HttpStatus.UNAUTHORIZED);
      //  if (!jwtAdmin.isTokenValid(headerReq)) {
            BaseResponse responseData = appService.createAggregator(referrerDetail);
            HttpStatus httpStatus = (responseData.getStatusCode() == 200) ? HttpStatus.OK : HttpStatus.BAD_REQUEST;
            re = new ResponseEntity<>(responseData, httpStatus);
      //  }
        return re;
    }

    /*

    @RequestMapping(value = "/aggregator-registration", method = RequestMethod.POST)
    public ResponseEntity<?> aggregatorRegistration(HttpServletRequest headerReq,  @Valid @RequestBody ReferrerDetail referrerDetail) {
        ResponseEntity<?> re = new ResponseEntity<>(new BaseResponse(300, "Token Expired", null), HttpStatus.UNAUTHORIZED);
        //  if (!jwtAdmin.isTokenValid(headerReq)) {
        BaseResponse responseData = appService.aggregatorRegistration(referrerDetail);
        HttpStatus httpStatus = (responseData.getStatusCode() == 200) ? HttpStatus.OK : HttpStatus.BAD_REQUEST;
        re = new ResponseEntity<>(responseData, httpStatus);
        //  }
        return re;
    }

    @RequestMapping(value = "/update-aggregator-password", method = RequestMethod.POST)
    public ResponseEntity<?> updateAggregatorPassword(HttpServletRequest headerReq,  @Valid @RequestBody UpdateAggPasswordReq updateAggPasswordReq) {
        ResponseEntity<?> re = new ResponseEntity<>(new BaseResponse(300, "Token Expired", null), HttpStatus.UNAUTHORIZED);
        //  if (!jwtAdmin.isTokenValid(headerReq)) {
        BaseResponse responseData = appService.updateAggregatorPassword(updateAggPasswordReq);
        HttpStatus httpStatus = (responseData.getStatusCode() == 200) ? HttpStatus.OK : HttpStatus.BAD_REQUEST;
        re = new ResponseEntity<>(responseData, httpStatus);
        //  }
        return re;
    }

    @RequestMapping(value = "/change-aggregator-password", method = RequestMethod.POST)
    public ResponseEntity<?> changeAggregatorPassword(HttpServletRequest headerReq,  @Valid @RequestBody UpdateAggPasswordReq updateAggPasswordReq) {
        ResponseEntity<?> re = new ResponseEntity<>(new BaseResponse(300, "Token Expired", null), HttpStatus.UNAUTHORIZED);
        //  if (!jwtAdmin.isTokenValid(headerReq)) {
        BaseResponse responseData = appService.changeAggregatorPassword(updateAggPasswordReq);
        HttpStatus httpStatus = (responseData.getStatusCode() == 200) ? HttpStatus.OK : HttpStatus.BAD_REQUEST;
        re = new ResponseEntity<>(responseData, httpStatus);
        //  }
        return re;
    }
    */

    // List Aggregator via admin.
    @RequestMapping(value = "/list-aggregator", method = RequestMethod.GET)
    public ResponseEntity<?> AggregatorList(HttpServletRequest headerReq) {
        ResponseEntity<?> re = new ResponseEntity<>(new BaseResponse(300, "Token Expired", null), HttpStatus.UNAUTHORIZED);
       // if (!jwtAdmin.isTokenValid(headerReq)) {
            BaseResponse responseData = appService.aggregatorList();
            HttpStatus httpStatus = (responseData.getStatusCode() == 200) ? HttpStatus.OK : HttpStatus.BAD_REQUEST;
            re = new ResponseEntity<>(responseData, httpStatus);
       // }
        return re;
    }


    // Activate and Deactivate Aggregator  0 active, 1 inactive
    @RequestMapping(value = "/update-referrer-status", method = RequestMethod.GET)
    public ResponseEntity<?> updataReferrerStatus(HttpServletRequest headerReq, @RequestParam(value = "referrer-code") String referrerCode, @RequestParam(value = "status") String status, @RequestParam(value = "user-id") String userId) {
        ResponseEntity<?> re = new ResponseEntity<>(new BaseResponse(300, "Token Expired", null), HttpStatus.UNAUTHORIZED);
       // if (!jwtAdmin.isTokenValid(headerReq)) {
            BaseResponse responseData = appService.updateReferrerStatus(referrerCode, status, userId);
            HttpStatus httpStatus = (responseData.getStatusCode() == 200) ? HttpStatus.OK : HttpStatus.BAD_REQUEST;
            re = new ResponseEntity<>(responseData, httpStatus);
       // }
        return re;
    }

    @RequestMapping(value = "/states", method = RequestMethod.GET)
    public ResponseEntity<?> states(HttpServletRequest headerReq) {
        ResponseEntity<?> re = new ResponseEntity<>(new BaseResponse(300, "Token Expired", null), HttpStatus.UNAUTHORIZED);
        // if (!jwtAdmin.isTokenValid(headerReq)) {
        BaseResponse responseData = appService.getStates();
        HttpStatus httpStatus = (responseData.getStatusCode() == 200) ? HttpStatus.OK : HttpStatus.BAD_REQUEST;
        re = new ResponseEntity<>(responseData, httpStatus);
        //   }
        return re;
    }

    @RequestMapping(value = "/lgas", method = RequestMethod.GET)
    public ResponseEntity<?> lgas(HttpServletRequest headerReq, @RequestParam(value = "state-id") String stateId) {
        ResponseEntity<?> re = new ResponseEntity<>(new BaseResponse(300, "Token Expired", null), HttpStatus.UNAUTHORIZED);
        // if (!jwtAdmin.isTokenValid(headerReq)) {
        BaseResponse responseData = appService.getLgas(stateId);
        HttpStatus httpStatus = (responseData.getStatusCode() == 200) ? HttpStatus.OK : HttpStatus.BAD_REQUEST;
        re = new ResponseEntity<>(responseData, httpStatus);
        //   }
        return re;
    }

    @RequestMapping(value = "/aggregator-types", method = RequestMethod.GET)
    public ResponseEntity<?> aggregatorTypes(HttpServletRequest headerReq) {
        ResponseEntity<?> re = new ResponseEntity<>(new BaseResponse(300, "Token Expired", null), HttpStatus.UNAUTHORIZED);
        // if (!jwtAdmin.isTokenValid(headerReq)) {
        BaseResponse responseData = appService.getAggregatorTypes();
        HttpStatus httpStatus = (responseData.getStatusCode() == 200) ? HttpStatus.OK : HttpStatus.BAD_REQUEST;
        re = new ResponseEntity<>(responseData, httpStatus);
        //   }
        return re;
    }

    // Create Aggregator via admin, aggregator is part of referrer .
    @RequestMapping(value = "/airtime-bundle-callback", method = RequestMethod.POST)
    public ResponseEntity<?> airtimeBundleCallback(HttpServletRequest headerReq,  @Valid @RequestBody AirtimeBundleCBReq airtimeBundleCBReq) {
        ResponseEntity<?> re = new ResponseEntity<>(new BaseResponse(200, "Successful", null), HttpStatus.OK);
        //  if (!jwtAdmin.isTokenValid(headerReq)) {
       // BaseResponse responseData =
        //        appService.airtimeBundleCallbackProcess(airtimeBundleCBReq);
       // HttpStatus httpStatus = (responseData.getStatusCode() == 200) ? HttpStatus.OK : HttpStatus.BAD_REQUEST;
       // re = new ResponseEntity<>(responseData, httpStatus);
        //  }
        return re;
    }

    @RequestMapping(value = "/create-mobilizer", method = RequestMethod.POST)
    public ResponseEntity<?> createMobilizer(HttpServletRequest headerReq,  @Valid @RequestBody Mobilizer mobilizer) {
        ResponseEntity<?> re = new ResponseEntity<>(new BaseResponse(300, "Token Expired", null), HttpStatus.UNAUTHORIZED);
        // if (!jwtAdmin.isTokenValid(headerReq)) {
        BaseResponse responseData = appService.createMobilizer(mobilizer);
        HttpStatus httpStatus = (responseData.getStatusCode() == 200) ? HttpStatus.OK : HttpStatus.BAD_REQUEST;
        re = new ResponseEntity<>(responseData, httpStatus);
        //   }
        return re;
    }

    //status:: inactive = 1 , active = 0;
    @RequestMapping(value = "/mobilizer-list", method = RequestMethod.GET)
    public ResponseEntity<?> mobilizerList(HttpServletRequest headerReq, @RequestParam(value = "status") String status) {
        ResponseEntity<?> re = new ResponseEntity<>(new BaseResponse(300, "Token Expired", null), HttpStatus.UNAUTHORIZED);
        // if (!jwtAdmin.isTokenValid(headerReq)) {
        BaseResponse responseData = appService.mobilizerList(status);
        HttpStatus httpStatus = (responseData.getStatusCode() == 200) ? HttpStatus.OK : HttpStatus.BAD_REQUEST;
        re = new ResponseEntity<>(responseData, httpStatus);
        //   }
        return re;
    }

    @RequestMapping(value = "/verify-mobilizer", method = RequestMethod.GET)
    public ResponseEntity<?> verifyMobilizer(HttpServletRequest headerReq, @RequestParam(value = "code") String code) {
        ResponseEntity<?> re = new ResponseEntity<>(new BaseResponse(300, "Token Expired", null), HttpStatus.UNAUTHORIZED);
        // if (!jwtAdmin.isTokenValid(headerReq)) {
        BaseResponse responseData = appService.verifyMobilizer(code);
        HttpStatus httpStatus = (responseData.getStatusCode() == 200) ? HttpStatus.OK : HttpStatus.BAD_REQUEST;
        re = new ResponseEntity<>(responseData, httpStatus);
        //   }
        return re;
    }

    //status:: inactive = 1 , active = 0;
    @RequestMapping(value = "/change-mobilizer-status", method = RequestMethod.GET)
    public ResponseEntity<?> changeMobilizerStatus(HttpServletRequest headerReq, @RequestParam(value = "status") String status , @RequestParam(value = "code") String code) {
        ResponseEntity<?> re = new ResponseEntity<>(new BaseResponse(300, "Token Expired", null), HttpStatus.UNAUTHORIZED);
        // if (!jwtAdmin.isTokenValid(headerReq)) {
        BaseResponse responseData = appService.changeMobilizerStatus(code, status);
        HttpStatus httpStatus = (responseData.getStatusCode() == 200) ? HttpStatus.OK : HttpStatus.BAD_REQUEST;
        re = new ResponseEntity<>(responseData, httpStatus);
        //   }
        return re;
    }


    @RequestMapping(value = "/get-aggregator-expression-by-mobilizer-code", method = RequestMethod.GET)
    public ResponseEntity<?> aggregatorExpressionByMobilizerCode(HttpServletRequest headerReq, @RequestParam(value = "mobilizer-code") String mobilizerCode) {
        ResponseEntity<?> re = new ResponseEntity<>(new BaseResponse(300, "Token Expired", null), HttpStatus.UNAUTHORIZED);
        // if (!jwtAdmin.isTokenValid(headerReq)) {
        BaseResponse responseData = appService.aggregatorExpressionByMobilizerCode(mobilizerCode);
        HttpStatus httpStatus = (responseData.getStatusCode() == 200) ? HttpStatus.OK : HttpStatus.BAD_REQUEST;
        re = new ResponseEntity<>(responseData, httpStatus);
        //   }
        return re;
    }

    @RequestMapping(value = "/verify-reg-code", method = RequestMethod.GET)
    public ResponseEntity<?> verifyRegCode(HttpServletRequest headerReq, @Valid @RequestParam(value = "reg-code") String regCode) {
        ResponseEntity<?> re = new ResponseEntity<>(new BaseResponse(300, "Token Expired", null), HttpStatus.UNAUTHORIZED);
        // if (!jwtMobile.isTokenValid(headerReq)) {
        BaseResponse responseData = appService.verifyRegCode(regCode);
        HttpStatus httpStatus = (responseData.getStatusCode() == 200) ? HttpStatus.OK : HttpStatus.BAD_REQUEST;
        re = new ResponseEntity<>(responseData, httpStatus);
        // }
        return re;
    }





/*

    @RequestMapping(value = "/update-referring-data", method = RequestMethod.POST)
    public ResponseEntity<?> updateReferringData(@Valid @RequestBody ReferringDynamicData referralDynamicData) {
        BaseResponse responseData = appService.updateReferringData(referralDynamicData);
        HttpStatus httpStatus = (responseData.getStatusCode() == 200) ? HttpStatus.OK : HttpStatus.BAD_REQUEST;
        return new ResponseEntity<>(responseData, httpStatus);
    }

    @RequestMapping(value = "/get-referring-datas", method = RequestMethod.GET)
    public ResponseEntity<?> getReferringDatas() {
        BaseResponse responseData = appService.getReferringDatas();
        HttpStatus httpStatus = (responseData.getStatusCode() == 200) ? HttpStatus.OK : HttpStatus.BAD_REQUEST;
        return new ResponseEntity<>(responseData, httpStatus);
    }

    @RequestMapping(value = "/get-referring-data", method = RequestMethod.GET)
    public ResponseEntity<?> getReferringData() {
        BaseResponse responseData = appService.getReferringData();
        HttpStatus httpStatus = (responseData.getStatusCode() == 200) ? HttpStatus.OK : HttpStatus.BAD_REQUEST;
        return new ResponseEntity<>(responseData, httpStatus);
    }


    @RequestMapping(value = "/get-referred-list", method = RequestMethod.GET)
    public ResponseEntity<?> getReferredList(@Valid @RequestParam(value = "referral-code") String referralCode) {
        BaseResponse responseData = appService.getReferredList(referralCode);
        HttpStatus httpStatus = (responseData.getStatusCode() == 200) ? HttpStatus.OK : HttpStatus.BAD_REQUEST;
        return new ResponseEntity<>(responseData, httpStatus);
    }
    */

    @ResponseStatus(HttpStatus.BAD_REQUEST)
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public BaseResponse handleValidationExceptions(
            MethodArgumentNotValidException ex) {
        BaseResponse baseResponse = new BaseResponse();
        baseResponse.setStatusCode(400);
        baseResponse.setDescription("An error occured");
        Map<String, String> errors = new HashMap<>();
        ex.getBindingResult().getFieldErrors().forEach((error) -> {
            errors.put(error.getField(), error.getDefaultMessage());
        });
        baseResponse.setData(errors);
        return baseResponse;
    }



}
