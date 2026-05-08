
package com.ethicalmfb.referral_manager.service;

import static com.ethicalmfb.referral_manager.config.AppUtil.*;
import com.ethicalmfb.referral_manager.config.AppUtil;
import com.ethicalmfb.referral_manager.entities.*;
import com.ethicalmfb.referral_manager.feign.CustomerDetailFeign;
import com.ethicalmfb.referral_manager.feign.TransactionFeign;
import com.ethicalmfb.referral_manager.feign.TransactionHistoryFeign;
import com.ethicalmfb.referral_manager.pojo.*;
import com.ethicalmfb.referral_manager.repository.*;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.crypto.bcrypt.BCrypt;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import javax.transaction.Transactional;
import java.math.BigDecimal;
import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.logging.Level;
import java.util.logging.Logger;

import org.springframework.http.*;
import java.util.Map;


@Service
public class AppService {

    private static final Logger LOG = Logger.getLogger(AppService.class.getName());
    final RestTemplate restTemplate = new RestTemplate();

    @Autowired
    ReferringDetailRepo referringDetailRepo;
    @Autowired
    ReferringDynamicDataRepo referringDynamicDataRepo;

    @Autowired
    PaymentHistoryRepo paymentHistoryRepo;

    @Autowired
    ReferrerDetailRepo referrerDetailRepo;

    @Autowired
    AggregatorRequestRepo aggregatorRequestRepo;

    @Autowired
    AggregatorRegistrationRepo aggregatorRegistrationRepo;

    @Autowired
    AggregatorExpressionRepo aggregatorExpressionRepo;


    @Autowired
    SubAggregatorReqRepo subAggregatorRequestRepo;

    @Autowired
    AggregatorRegistrationRepo AggRegRepo;

    @Autowired
    UserWhitelistRepo userWhitelistRepo;

    @Autowired
    MobilizerRepo mobilizerRepo;

    @Autowired
    TransactionFeign transactionFeign;

    @Autowired
    TransactionHistoryFeign transactionHistoryFeign;

    @Autowired
    CustomerDetailFeign customerDetailFeign;

    @Autowired
    UtilityRepo utilityRepo;
    Calendar cal = Calendar.getInstance();
    @Value("${app.channel-id}")
    private String channelId;

    @Value("${app.x-api-key}")
    private String xApiKey;

    @Value("${notification.channel-id}")
    private String notificationChannelId;

    @Value("${notification.x-api-key}")
    private String notificationXApiKey;

    @Value("${notification.url}")
    private String notificationUrl;


    @Value("${app.user-email}")
    private String userEmail;

    @Value("${mobilizer.url}")
    private String mobilizerUrl;

    @Value("${secure.code}")
    private String secureCode;

    @Value("${agg.registration.url}")
    private String aggRegistratioUrl;

    @Autowired
    private BCryptPasswordEncoder passwordEncoder;

    // Hash a password
    public String hashPassword(String rawPassword) {
        //    return passwordEncoder.encode(rawPassword);
        return BCrypt.hashpw(rawPassword, secureCode);
    }

    // Verify a password
    public boolean verifyPassword(String rawPassword, String hashedPassword) {
       return BCrypt.checkpw(rawPassword, hashedPassword);
    }


    public BaseResponse login(LoginReq loginReq) {
        System.out.println(" :::: DDDDDDDD :::");
        BaseResponse baseResponse = new BaseResponse(FAILED_STATUS_CODE, "Invalid Credential exist", null);

        HashMap<String, String> hMap = new HashMap<>();
        try {
            String hashedPwd = "";
            System.out.println("  1  "  + loginReq.getUsername());
            Optional<UserWhitelistEn> uwhlist = userWhitelistRepo.findByEmail(loginReq.getUsername());

            if (uwhlist.isPresent()) {
                System.out.println(" 2  "  + loginReq.getUsername());
                hashedPwd = uwhlist.get().getPassword();
            }

            System.out.println(" 3   "  + hashedPwd);

            if (verifyPassword(loginReq.getPassword(), hashedPwd)) {

                System.out.println("AAA.   ::: " + hashPassword(loginReq.getPassword()));

                Optional<UserWhitelistEn> userWhitelistEns = userWhitelistRepo.login(loginReq.getUsername(), hashPassword(loginReq.getPassword()));

                if (userWhitelistEns.isPresent()) {
                    System.out.println( " BBBBBB.  ::::" + userWhitelistEns );
                    hMap.put("account-no", userWhitelistEns.get().getAccountNo());
                    hMap.put("referrer-code", userWhitelistEns.get().getReferrerCode());
                    hMap.put("email", userWhitelistEns.get().getEmail());
                    hMap.put("role", userWhitelistEns.get().getRole());
                    hMap.put("names", userWhitelistEns.get().getNames());
                    hMap.put("password-status-change", userWhitelistEns.get().getPasswordStatusChange());
                    hMap.put("sub-referrer-code","");
                    System.out.println( " CCCCCC .  ::::" + userWhitelistEns );
                    if (userWhitelistEns.get().getRole().equals("AGGREGATOR")) {
                        System.out.println( " DDDDDD .  ::::" + userWhitelistEns );
                        List<ReferrerDetailEn> referrerDetailEns = referrerDetailRepo.findByReferrerAccountNo(userWhitelistEns.get().getAccountNo());
                        hMap.put("sub-referrer-code", referrerDetailEns.get(0).getSubReferrerCode());
                    }
                    if (userWhitelistEns.get().getStatus().equals("0")) {
                        baseResponse.setStatusCode(SUCCESS_STATUS_CODE);
                        baseResponse.setDescription(DEFAULT_SUCCESS_STATUS_MSG);
                        baseResponse.setData(hMap);
                    } else {
                        baseResponse.setStatusCode(FAILED_STATUS_CODE);
                        baseResponse.setDescription("The account is inactive");
                        baseResponse.setData(null);
                    }
                }
            }
        } catch (Exception ex) {
            ex.printStackTrace();
            baseResponse.setStatusCode(INTERNAL_SERVER_ERR_STATUS_CODE);
            baseResponse.setDescription(ex.getMessage());

            LOG.log(Level.SEVERE, ex.getMessage());
        }
        return baseResponse;
    }

    public BaseResponse isReferrerExist(String accountNo) {
        BaseResponse baseResponse = new BaseResponse();
        boolean isExist = false;
        try {
            List<ReferrerDetailEn> referrerDetailEns = referrerDetailRepo.findByReferrerAccountNo(accountNo);
            String code = "referrer-code-";
            int i = 1;
            HashMap<String, String> codeMap = new HashMap<>();
            for (ReferrerDetailEn rf : referrerDetailEns) {
                String rfcode = code + i;
                codeMap.put(rfcode, rf.getReferrerCode());
                i++;
            }
            int refCount = referrerDetailEns.size();
            isExist = refCount > 0;
            HashMap<String, Object> responseMap = new HashMap<>();

            baseResponse.setStatusCode(SUCCESS_STATUS_CODE);
            baseResponse.setDescription(DEFAULT_SUCCESS_STATUS_MSG);
            responseMap.put("referrer-code", codeMap);
            responseMap.put("is-referrer-exist", isExist);

            baseResponse.setData(responseMap);
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return baseResponse;
    }

    public BaseResponse verifyReferrer(String referrerCode) {
        BaseResponse baseResponse = new BaseResponse(FAILED_STATUS_CODE, "Record not found", null);
        boolean isExist = false;
        try {
            List<VerifyRefererResp> referrerDetailEns = referrerDetailRepo.verifyReferrer(referrerCode);
            if (!referrerDetailEns.isEmpty()) {
                VerifyRefererDetails vrd = new VerifyRefererDetails();
                vrd.setReferrerCode(referrerDetailEns.get(0).getReferrerCode());
                vrd.setReferrerName(referrerDetailEns.get(0).getReferrerName());
                vrd.setAccountNo(referrerDetailEns.get(0).getAccountNo());
                vrd.setReferrerType(referrerDetailEns.get(0).getReferrerType());
                vrd.setQueryCode(referrerCode);
                baseResponse.setStatusCode(SUCCESS_STATUS_CODE);
                baseResponse.setDescription(DEFAULT_SUCCESS_STATUS_MSG);
                baseResponse.setData(vrd);
            }
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return baseResponse;
    }

    public BaseResponse saveAggregatorRequest(AggregatorRequest aggregatorRequest) {
        BaseResponse baseResponse = new BaseResponse();
        try {
            AggregatorRequestEn aggregatorRequestEn = new AggregatorRequestEn(aggregatorRequest, "I");
            aggregatorRequestRepo.save(aggregatorRequestEn);
            baseResponse.setStatusCode(SUCCESS_STATUS_CODE);
            baseResponse.setDescription(DEFAULT_SUCCESS_STATUS_MSG);

        } catch (Exception ex) {
            baseResponse.setStatusCode(INTERNAL_SERVER_ERR_STATUS_CODE);
            baseResponse.setDescription(ex.getMessage());
            LOG.log(Level.SEVERE, ex.getMessage());
        }
        return baseResponse;
    }

    public BaseResponse saveSubAggregatorRequest(SubAggregatorReq subAggregatorReq) {
        BaseResponse baseResponse = new BaseResponse(SUCCESS_STATUS_CODE, "Customer Already has Sub Aggregator code", null);
        try {
            Optional<SubAggregatorReqEn> subAggregatorReqEnOpt = subAggregatorRequestRepo.getReferralAccountNoAndStatus(subAggregatorReq.getReferralAccountNo());
            if (subAggregatorReqEnOpt.isEmpty()) {
                SubAggregatorReqEn subAggregatorReqEn = new SubAggregatorReqEn(subAggregatorReq, "1", "I");
                subAggregatorRequestRepo.save(subAggregatorReqEn);
                baseResponse.setStatusCode(SUCCESS_STATUS_CODE);
                baseResponse.setDescription(DEFAULT_SUCCESS_STATUS_MSG);
            }

        } catch (Exception ex) {
            baseResponse.setStatusCode(INTERNAL_SERVER_ERR_STATUS_CODE);
            baseResponse.setDescription(ex.getMessage());
            LOG.log(Level.SEVERE, ex.getMessage());
        }
        return baseResponse;
    }

    public BaseResponse createAggregator(ReferrerDetail referrerDetail) {
        BaseResponse baseResponse = new BaseResponse(FAILED_STATUS_CODE, "Referrer Code already exist", null);
        JsonObject jsonObject = null;
        try {
            List<ReferrerDetailEn> referrerDetailList = referrerDetailRepo.findByReferrerCode(referrerDetail.getReferrerCode());
            HashMap<String, String> gad = getAccountDetail(referrerDetail.getReferrerAccountNo());
            if (!gad.isEmpty()) {
                if (referrerDetailList.isEmpty()) {
                    referrerDetail.setSubReferrerCode(referrerDetail.getReferrerCode() + "1");
                    ReferrerDetailEn referrerDetailEn = new ReferrerDetailEn(referrerDetail);

                    String pwd = hashPassword("P@ssw0rd579#");

                    referrerDetailRepo.save(referrerDetailEn);
                    userWhitelistRepo.save(new UserWhitelistEn(new UserWhitelist(referrerDetail.getReferrerAccountNo(), referrerDetail.getReferrerCode(), pwd, gad.get("email"), gad.get("account-name"), "0", "1", referrerDetail.getReferrerType())));
                    baseResponse.setStatusCode(SUCCESS_STATUS_CODE);
                    baseResponse.setDescription(DEFAULT_SUCCESS_STATUS_MSG);
                }
            }
        } catch (Exception ex) {
            baseResponse.setStatusCode(INTERNAL_SERVER_ERR_STATUS_CODE);
            baseResponse.setDescription(ex.getMessage());
            LOG.log(Level.SEVERE, ex.getMessage());
        }
        return baseResponse;
    }

    /*
    @Transactional
    public BaseResponse updateAggregatorPassword(UpdateAggPasswordReq updateAggPasswordReq) {
        BaseResponse baseResponse = new BaseResponse(FAILED_STATUS_CODE, "Update Failed", null);
        JsonObject jsonObject = null;
        try {
            List<VerifyRefererResp> referrerDetailEns = referrerDetailRepo.verifyReferrer(updateAggPasswordReq.getReferrerCode());
            if (!referrerDetailEns.isEmpty()) {

                String pwd = hashPassword(updateAggPasswordReq.getPassword());
                // System.out.println("AAAAA. :::  "+userWhitelistRepo.updateAdminPassword(updateAggPasswordReq.getPassword(), updateAggPasswordReq.getReferrerCode()) + "   AAA. " + updateAggPasswordReq.getReferrerCode() + "   ggg " + updateAggPasswordReq.getPassword());
                userWhitelistRepo.updateAdminPassword(updateAggPasswordReq.getReferrerCode(), pwd);
                baseResponse.setStatusCode(SUCCESS_STATUS_CODE);
                baseResponse.setDescription(DEFAULT_SUCCESS_STATUS_MSG);
            }

        } catch (Exception ex) {
            baseResponse.setStatusCode(INTERNAL_SERVER_ERR_STATUS_CODE);
            baseResponse.setDescription(ex.getMessage());
            LOG.log(Level.SEVERE, ex.getMessage());
        }
        return baseResponse;
    }

    @Transactional
    public BaseResponse changeAggregatorPassword(UpdateAggPasswordReq updateAggPasswordReq) {
        BaseResponse baseResponse = new BaseResponse(FAILED_STATUS_CODE, "Referrer Code already exist", null);
        JsonObject jsonObject = null;
        try {
            List<VerifyRefererResp> referrerDetailEns = referrerDetailRepo.verifyReferrer(updateAggPasswordReq.getReferrerCode());
            if (!referrerDetailEns.isEmpty()) {

                String pwd = hashPassword( updateAggPasswordReq.getPassword());
                userWhitelistRepo.updateAdminPassword(updateAggPasswordReq.getReferrerCode(),pwd);
                baseResponse.setStatusCode(SUCCESS_STATUS_CODE);
                baseResponse.setDescription(DEFAULT_SUCCESS_STATUS_MSG);

            }
        } catch (Exception ex) {
            baseResponse.setStatusCode(INTERNAL_SERVER_ERR_STATUS_CODE);
            baseResponse.setDescription(ex.getMessage());
            LOG.log(Level.SEVERE, ex.getMessage());
        }
        return baseResponse;
    }
*/

    public BaseResponse createAdmin(UserWhitelist userWhitelist) {
        BaseResponse baseResponse = new BaseResponse(FAILED_STATUS_CODE, "Admin already exist", null);
        JsonObject jsonObject = null;
        try {
            Optional<UserWhitelistEn> userWhitelistList = userWhitelistRepo.findByAccountNo(userWhitelist.getAccountNo());
            HashMap<String, String> gad = getAccountDetail(userWhitelist.getAccountNo());

            if (!gad.isEmpty()) {
                if (userWhitelistList.isEmpty()) {

                    String pwd = hashPassword("P@ssw0rd579#");

                    userWhitelistRepo.save(new UserWhitelistEn(new UserWhitelist(userWhitelist.getAccountNo(), userWhitelist.getAccountNo(), pwd, gad.get("email"), gad.get("account-name"), "0", "1", userWhitelist.getRole())));
                    baseResponse.setStatusCode(SUCCESS_STATUS_CODE);
                    baseResponse.setDescription(DEFAULT_SUCCESS_STATUS_MSG);
                }
            }

        } catch (Exception ex) {
            baseResponse.setStatusCode(INTERNAL_SERVER_ERR_STATUS_CODE);
            baseResponse.setDescription(ex.getMessage());
            LOG.log(Level.SEVERE, ex.getMessage());
        }
        return baseResponse;
    }

    @Transactional
    public BaseResponse updateAdminStatus(String email, String status) {
        BaseResponse baseResponse = new BaseResponse(FAILED_STATUS_CODE, "Update process cannot be completed now", null);
        try {
            if (userWhitelistRepo.updateAdminStatus(email, status) > 0) {
                baseResponse.setStatusCode(SUCCESS_STATUS_CODE);
                baseResponse.setDescription(DEFAULT_SUCCESS_STATUS_MSG);
                baseResponse.setData(null);
            }
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return baseResponse;
    }

    @Transactional
    public BaseResponse changeAdminPwd(UpdateAdminPasswordReq req) {
        BaseResponse baseResponse = new BaseResponse(FAILED_STATUS_CODE, "Update Failed", null);
        JsonObject jsonObject = null;
        try {
            System.out.println(" req.getEmail().  :: " + req.getEmail());
            Optional<UserWhitelistEn> userWhitelistList = userWhitelistRepo.findByEmail(req.getEmail());

            System.out.println(" ::   userWhitelistList ::  " + userWhitelistList);
            if (userWhitelistList.isPresent()) {
                System.out.println(" :: AAAAAAAA ::  ");
                String pwd = hashPassword(req.getPassword());
                userWhitelistRepo.changeAdminPassword(req.getEmail(), pwd);
                baseResponse.setStatusCode(SUCCESS_STATUS_CODE);
                baseResponse.setDescription(DEFAULT_SUCCESS_STATUS_MSG);
            }


        } catch (Exception ex) {
            baseResponse.setStatusCode(INTERNAL_SERVER_ERR_STATUS_CODE);
            baseResponse.setDescription(ex.getMessage());
            LOG.log(Level.SEVERE, ex.getMessage());
        }
        return baseResponse;
    }

    @Transactional
    public BaseResponse updateAdminPwd(UpdateAdminPasswordReq req) {
        BaseResponse baseResponse = new BaseResponse(FAILED_STATUS_CODE, "Update Failed", null);
        JsonObject jsonObject = null;
        try {
            Optional<UserWhitelistEn> userWhitelistList = userWhitelistRepo.findByEmail(req.getEmail());
            if (userWhitelistList.isPresent()) {

                String pwd = hashPassword(req.getPassword());
                userWhitelistRepo.updateAdminPassword(req.getEmail(), pwd);
                baseResponse.setStatusCode(SUCCESS_STATUS_CODE);
                baseResponse.setDescription(DEFAULT_SUCCESS_STATUS_MSG);
            }
        } catch (Exception ex) {
            baseResponse.setStatusCode(INTERNAL_SERVER_ERR_STATUS_CODE);
            baseResponse.setDescription(ex.getMessage());
            LOG.log(Level.SEVERE, ex.getMessage());
        }
        return baseResponse;
    }

    public BaseResponse aggregatorList() {
        BaseResponse baseResponse = new BaseResponse();
        try {
            baseResponse.setStatusCode(SUCCESS_STATUS_CODE);
            baseResponse.setDescription(DEFAULT_SUCCESS_STATUS_MSG);
            baseResponse.setData(referrerDetailRepo.findAll());
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return baseResponse;
    }

    public BaseResponse adminList() {
        BaseResponse baseResponse = new BaseResponse(SUCCESS_STATUS_CODE, "No record found", null);
        try {
            baseResponse.setStatusCode(SUCCESS_STATUS_CODE);
            baseResponse.setDescription(DEFAULT_SUCCESS_STATUS_MSG);
            baseResponse.setData(userWhitelistRepo.findAll());
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return baseResponse;
    }

    public BaseResponse getStates() {
        BaseResponse baseResponse = new BaseResponse(SUCCESS_STATUS_CODE, "No record found", null);
        try {
            baseResponse.setStatusCode(SUCCESS_STATUS_CODE);
            baseResponse.setDescription(DEFAULT_SUCCESS_STATUS_MSG);
            baseResponse.setData(utilityRepo.getStates());
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return baseResponse;
    }

    public BaseResponse getAggregatorTypes() {
        BaseResponse baseResponse = new BaseResponse(SUCCESS_STATUS_CODE, "No record found", null);
        try {
            baseResponse.setStatusCode(SUCCESS_STATUS_CODE);
            baseResponse.setDescription(DEFAULT_SUCCESS_STATUS_MSG);
            baseResponse.setData(utilityRepo.getAggregatorTypes());
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return baseResponse;
    }

    public BaseResponse getLgas(String stateId) {
        BaseResponse baseResponse = new BaseResponse(SUCCESS_STATUS_CODE, "No record found", null);
        try {
            baseResponse.setStatusCode(SUCCESS_STATUS_CODE);
            baseResponse.setDescription(DEFAULT_SUCCESS_STATUS_MSG);
            baseResponse.setData(utilityRepo.getLgas(stateId));
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return baseResponse;
    }


    public BaseResponse saveAggregatorExpress(AggregatorExpression aggExp) {
        BaseResponse baseResponse = new BaseResponse();
        try {
            List<AggregatorExpressionList> aggExpList = aggregatorExpressionRepo.checkAggregatorExpression(aggExp.getPhonenumber(), aggExp.getEmail());

            if (aggExpList.isEmpty()) {
                AggregatorExpressionEn aggExpEn = new AggregatorExpressionEn(aggExp);
                aggregatorExpressionRepo.save(aggExpEn);
                baseResponse.setStatusCode(SUCCESS_STATUS_CODE);
                baseResponse.setDescription(DEFAULT_SUCCESS_STATUS_MSG);

                Map<String, String> placeholders = new HashMap<>();
                placeholders.put("firstName", aggExp.getLastname() + "  " + aggExp.getFirstname());
                sendEmail(placeholders, aggExp.getEmail(), "aggregatorExpressionOfInterest");
            } else {
                baseResponse.setStatusCode(400);
                baseResponse.setDescription("Aggregator ready submitted request");
            }

        } catch (Exception ex) {
            baseResponse.setStatusCode(INTERNAL_SERVER_ERR_STATUS_CODE);
            baseResponse.setDescription(ex.getMessage());
            LOG.warning(ex.getMessage());
        }
        return baseResponse;
    }

    @Transactional
    public BaseResponse aggregatorRegistrationProcess(AggregatorExpressProcessReq aggExpProcessReq) {
        BaseResponse baseResponse = new BaseResponse(INTERNAL_SERVER_ERR_STATUS_CODE, INTERNAL_SERVER_ERROR, "");
        Calendar cal = Calendar.getInstance();
        Map<String, String> placeholders = new HashMap<>();

        try {
            Optional<AggregatorExpressionEn> uwhlist = aggregatorExpressionRepo.findByEmail(aggExpProcessReq.getEmail());

            if (uwhlist.isPresent()) {

                String regCode = "";

                if (aggExpProcessReq.getStatus().equals("0")) {
                    regCode = AppUtil.getCodeGenerate(18);
                }

                String names = uwhlist.get().getFirstname() + "  " + uwhlist.get().getFirstname();
                int u = aggregatorExpressionRepo.updateAggregatorExpression(aggExpProcessReq.getStatus(), aggExpProcessReq.getProcessedBy(), new Timestamp(cal.getTimeInMillis()), aggExpProcessReq.getEmail(), regCode);
                baseResponse.setStatusCode(SUCCESS_STATUS_CODE);
                baseResponse.setDescription("Record updated successful");
                baseResponse.setData(null);

                placeholders.put("firstName", names);
                if (aggExpProcessReq.getStatus().equals("1")) {
                    sendEmail(placeholders, aggExpProcessReq.getEmail(), "aggregatorApplicationRejected");
                } else if (aggExpProcessReq.getStatus().equals("0")) {
                    placeholders.put("onboardingLink", aggRegistratioUrl);
                    placeholders.put("dynamicRegCode", regCode);
                    sendEmail(placeholders, aggExpProcessReq.getEmail(), "aggregatorApplicationApproved");
                }
            }

        } catch (Exception ex) {
            baseResponse.setStatusCode(INTERNAL_SERVER_ERR_STATUS_CODE);
            baseResponse.setDescription(ex.getMessage());
            LOG.warning(ex.getMessage());
        }
        return baseResponse;
    }


    public BaseResponse getAccountDetails(String accountNo) {
        BaseResponse baseResponse = new BaseResponse(FAILED_STATUS_CODE, "Check the account no", null);
        JsonObject jsonObject = null;
        HashMap<String, String> hmResp = new HashMap<>();
        HashMap<String, String> spaHeader = new HashMap<>();

        spaHeader.put("channel-id", channelId);
        spaHeader.put("x-api-key", xApiKey);
        spaHeader.put("userEmail", userEmail);
        try {
            baseResponse = customerDetailFeign.getCustomerDetailWithAddress(accountNo, spaHeader);
            System.out.println(" baseResponse ::  " + baseResponse);
            if (baseResponse.getStatusCode() == 200 && baseResponse.getData() != null) {
                jsonObject = new Gson().fromJson(new Gson().toJson(baseResponse.getData()),
                        JsonObject.class);
                hmResp.put("account-name", jsonObject.get("accountName").getAsString());
                hmResp.put("phonenumber", jsonObject.get("phoneNumber").getAsString());
                hmResp.put("email", jsonObject.get("email").getAsString());
                hmResp.put("address", jsonObject.get("address").getAsString());
                baseResponse.setStatusCode(SUCCESS_STATUS_CODE);
                baseResponse.setStatusCode(SUCCESS_STATUS_CODE);
                baseResponse.setDescription(DEFAULT_SUCCESS_STATUS_MSG);
                baseResponse.setData(hmResp);
            }

        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return baseResponse;
    }

    public BaseResponse updateAggregatorRequest(AggregatorRequest aggregatorRequest) {
        BaseResponse baseResponse = new BaseResponse();
        try {
            if (!aggregatorRequest.getStatus().isEmpty()) {
                Optional<AggregatorRequestEn> ipe = aggregatorRequestRepo.findByReferrerCode(aggregatorRequest.getReferrerCode());
                if (!ipe.isPresent()) {
                    baseResponse.setStatusCode(FAILED_STATUS_CODE);
                    baseResponse.setDescription("Does not exist");
                    return baseResponse;
                }
                AggregatorRequestEn oldEntity = ipe.get();
                int id = oldEntity.getId();
                AggregatorRequestEn newAggregatorRequest = new AggregatorRequestEn(aggregatorRequest, "U");
                newAggregatorRequest.setId(id);
                newAggregatorRequest.setInsertedDt(oldEntity.getInsertedDt());

                aggregatorRequestRepo.save(newAggregatorRequest);
                baseResponse.setStatusCode(SUCCESS_STATUS_CODE);
                baseResponse.setDescription("Record updated successful");
                baseResponse.setData(newAggregatorRequest);
            } else {
                baseResponse.setStatusCode(FAILED_STATUS_CODE);
                baseResponse.setDescription("Status field cannot be empty!");
            }
        } catch (Exception ex) {
            baseResponse.setStatusCode(INTERNAL_SERVER_ERR_STATUS_CODE);
            baseResponse.setDescription(ex.getMessage());
            LOG.warning(ex.getMessage());
        }
        return baseResponse;
    }


    public BaseResponse getAggregatorDetail(String referrerCode) {
        BaseResponse baseResponse = new BaseResponse();
        try {

            List<ReferrerDetailEn> rde = referrerDetailRepo.findByReferrerCode(referrerCode);
            if (!rde.isEmpty()) {
                if (!rde.get(0).getStatus().equals("0")) {
                    baseResponse.setStatusCode(FAILED_STATUS_CODE);
                    baseResponse.setDescription("Aggregator Deactivated");
                    baseResponse.setData(null);
                } else {
                    baseResponse.setStatusCode(SUCCESS_STATUS_CODE);
                    baseResponse.setDescription(DEFAULT_SUCCESS_STATUS_MSG);
                    baseResponse.setData(rde);
                }

            }
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return baseResponse;
    }

    public BaseResponse getAggregatorRequestStatus(String accountNo) {
        BaseResponse baseResponse = new BaseResponse();
        try {
            baseResponse.setStatusCode(SUCCESS_STATUS_CODE);
            baseResponse.setDescription(DEFAULT_SUCCESS_STATUS_MSG);
            baseResponse.setData(aggregatorRequestRepo.findByAccountNo(accountNo));
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return baseResponse;
    }

    public BaseResponse getAggregatorRequests() {
        BaseResponse baseResponse = new BaseResponse();
        try {
            baseResponse.setStatusCode(SUCCESS_STATUS_CODE);
            baseResponse.setDescription(DEFAULT_SUCCESS_STATUS_MSG);
            baseResponse.setData(aggregatorRequestRepo.findAll());
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return baseResponse;
    }

    // status :: SUBMITTED, APPROVED, DECLINED
    public BaseResponse getAggregatorRequestByStatus(String status) {
        BaseResponse baseResponse = new BaseResponse();

        try {
            baseResponse.setStatusCode(SUCCESS_STATUS_CODE);
            baseResponse.setDescription(DEFAULT_SUCCESS_STATUS_MSG);
            baseResponse.setData(aggregatorRequestRepo.findByStatus(status));
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return baseResponse;
    }

    public BaseResponse getAggregatorRequestStats() {
        BaseResponse baseResponse = new BaseResponse();
        int submittedCount = 0;
        int approvedCount = 0;
        int declinedCount = 0;
        HashMap<String, Integer> countMap = new HashMap<>();

        List<AggregatorRequestStats> aggregatorRequestStats;
        try {

            aggregatorRequestStats = aggregatorRequestRepo.getAggregatorRequestStats();
            for (AggregatorRequestStats ars : aggregatorRequestStats) {
                if (ars.getReqStatus().equals("SUBMITTED")) {
                    submittedCount = ars.getReqCount();
                }
                if (ars.getReqStatus().equals("APPROVED")) {
                    approvedCount = ars.getReqCount();
                }
                if (ars.getReqStatus().equals("DECLINED")) {
                    declinedCount = ars.getReqCount();
                }

            }

            countMap.put("submitted-count", submittedCount);
            countMap.put("approved-count", approvedCount);
            countMap.put("declined-count", declinedCount);
            baseResponse.setStatusCode(SUCCESS_STATUS_CODE);
            baseResponse.setDescription(DEFAULT_SUCCESS_STATUS_MSG);
            baseResponse.setData(countMap);
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return baseResponse;
    }

    public BaseResponse getAggregatorRequestDetails(String referrerCode) {
        BaseResponse baseResponse = new BaseResponse();
        try {
            baseResponse.setStatusCode(SUCCESS_STATUS_CODE);
            baseResponse.setDescription(DEFAULT_SUCCESS_STATUS_MSG);
            baseResponse.setData(aggregatorRequestRepo.findByReferrerCode(referrerCode));
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return baseResponse;
    }

    public BaseResponse aggregatorRequestResponse(AggregatorResponse aggregatorResponse) {
        BaseResponse baseResponse = new BaseResponse();
        Calendar cal = Calendar.getInstance();

        try {
            //  1 is used because the table will have a single/one record.
            Optional<AggregatorRequestEn> are = aggregatorRequestRepo.findById(aggregatorResponse.getId());
            if (!are.isPresent()) {
                baseResponse.setStatusCode(FAILED_STATUS_CODE);
                baseResponse.setDescription("Does not exist");
                return baseResponse;
            }
            AggregatorRequestEn oldEntity = are.get();
            // int id = oldEntity.getId();
            AggregatorRequest ar = new AggregatorRequest();

            ar.setReferrerCode(oldEntity.getReferrerCode());
            ar.setAccountName(oldEntity.getAccountName());
            ar.setAccountNo(oldEntity.getAccountNo());
            ar.setPublicName(oldEntity.getPublicName());
            ar.setStatus(aggregatorResponse.getStatus());
            ar.setProcessedBy(aggregatorResponse.getProcessedBy());
            ar.setReason(aggregatorResponse.getReason());
            AggregatorRequestEn updateAggregatorRequestEn = new AggregatorRequestEn(ar, "U");
            updateAggregatorRequestEn.setId(oldEntity.getId());
            aggregatorRequestRepo.save(updateAggregatorRequestEn);
            baseResponse.setStatusCode(SUCCESS_STATUS_CODE);
            baseResponse.setDescription("Record updated successful");
            baseResponse.setData(updateAggregatorRequestEn);
        } catch (Exception ex) {
            baseResponse.setStatusCode(INTERNAL_SERVER_ERR_STATUS_CODE);
            baseResponse.setDescription(ex.getMessage());
            LOG.warning(ex.getMessage());
        }
        return baseResponse;
    }

    @Transactional
    public BaseResponse saveReferringDetail(ReferringDetail referringDetail) {
        BaseResponse baseResponse = new BaseResponse();
        SingleTransferResp response = new SingleTransferResp();
        ReferringDetailEn referringDetailEn = new ReferringDetailEn(referringDetail, "I");
        Map<String, String> placeholders = new HashMap<>();
        try {
            List<ReferrerDetailEn> listReferrerDetailEn = referrerDetailRepo.findByReferrerCode(referringDetail.getReferrerCode());
            ReferrerDetail referrerDetail = new ReferrerDetail();

            // checking if the Referrer is new or old. if new we are saving into 2 tables.
            if (listReferrerDetailEn.isEmpty() && !referringDetail.getQueryCode().endsWith("1")) {
                referrerDetail.setReferrerCode(referringDetail.getReferrerCode());
                referrerDetail.setReferrerName(referringDetail.getReferrerName());
                referrerDetail.setReferrerAccountNo(referringDetail.getReferrerAccountNo());
                referrerDetail.setReferrerType(referringDetail.getReferrerType());


                ReferrerDetailEn referrerDetailEn = new ReferrerDetailEn(referrerDetail);

                System.out.println(" Both saved ");
                referringDetailRepo.save(referringDetailEn);
                referrerDetailRepo.save(referrerDetailEn);
                if (referringDetail.getReferrerType().equals("AGGREGATOR")) {
                    HashMap<String, String> gad = getAccountDetail(referrerDetail.getReferrerAccountNo());
                    if (!gad.isEmpty()) {
                        String pwd = hashPassword("P@ssw0rd579#");
                        userWhitelistRepo.save(new UserWhitelistEn(new UserWhitelist(referrerDetail.getReferrerAccountNo(), referrerDetail.getReferrerCode(), pwd, gad.get("email"), gad.get("account-name"), "0", "1", referrerDetail.getReferrerType())));
                    }
                }
            } else {

                System.out.println(" ::::::  Second Side ::::::: ");

                if (referringDetail.getReferrerType().equals("AGGREGATOR")) {

                    if (referringDetail.getQueryCode().endsWith("1")) {

                        referringDetailRepo.save(referringDetailEn);

                        System.out.println(" ::::::: Sub Aggregator Customer ::::::::");

                        referrerDetail.setReferrerCode(referringDetail.getReferralCode());
                        referrerDetail.setReferrerName(referringDetail.getReferralName());
                        referrerDetail.setReferrerAccountNo(referringDetail.getReferralAccountNo());
                        referrerDetail.setReferrerType("SUB-AGGREGATOR");

                        ReferrerDetailEn referrerDetailEn = new ReferrerDetailEn(referrerDetail);
                        referrerDetailRepo.save(referrerDetailEn);
                        HashMap<String, String> gad = getAccountDetail(referringDetail.getReferralAccountNo());
                        if (!gad.isEmpty()) {
                            String code = AppUtil.getCodeGenerate(15);
                            userWhitelistRepo.save(new UserWhitelistEn(new UserWhitelist(referrerDetail.getReferrerAccountNo(), referrerDetail.getReferrerCode(), hashPassword(code), gad.get("email"), gad.get("account-name"), "0", "1", referrerDetail.getReferrerType())));

                            HashMap<String, String> gad1 = getAccountDetail(referringDetail.getReferrerAccountNo());
                            if (!gad1.isEmpty()) {
                                //send mail
                                placeholders.put("subAggregatorName", gad.get("account-name"));
                                placeholders.put("email", gad.get("email"));
                                placeholders.put("password", code);
                                placeholders.put("aggregatorName", referringDetail.getReferrerName());
                                placeholders.put("aggregatorPhone", gad1.get("phonenumber"));
                                placeholders.put("aggregatorEmail", gad1.get("email"));
                                sendEmail(placeholders, gad.get("email"), "aggregatorApplicationAccepted");
                            }
                        }
                    } else {
                        System.out.println(" ::::::: Direct Aggregator Customer ::::::::");

                        referringDetailRepo.save(referringDetailEn);
                    }
                } else if (referringDetail.getReferrerType().equals("SUB-AGGREGATOR")) {
                    System.out.println(" :::::::: Down lines   Customers ::::::::");
                    referringDetailRepo.save(referringDetailEn);
                }
            }

            baseResponse.setStatusCode(SUCCESS_STATUS_CODE);
            baseResponse.setDescription(DEFAULT_SUCCESS_STATUS_MSG);

        } catch (Exception ex) {
            baseResponse.setStatusCode(INTERNAL_SERVER_ERR_STATUS_CODE);
            baseResponse.setDescription(ex.getMessage());
            LOG.log(Level.SEVERE, ex.getMessage());
        }
        System.out.println("<========  :: Detail Saving Response  ==========> " + baseResponse.getStatusCode());
        return baseResponse;
    }

    public BaseResponse getReferrers() {
        BaseResponse baseResponse = new BaseResponse(SUCCESS_STATUS_CODE, "No record found", null);
        try {
            baseResponse.setStatusCode(SUCCESS_STATUS_CODE);
            baseResponse.setDescription(DEFAULT_SUCCESS_STATUS_MSG);
            baseResponse.setData(referrerDetailRepo.findAll());
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return baseResponse;
    }

    @Transactional
    public BaseResponse updateReferrerStatus(String referrerCode, String value, String userId) {
        BaseResponse baseResponse = new BaseResponse();
        Calendar cal = Calendar.getInstance();

        try {
            //  1 is used because the table will have a single/one record.
            List<ReferrerDetailEn> are = referrerDetailRepo.findByReferrerCode(referrerCode);
            if (are.size() <= 0) {
                baseResponse.setStatusCode(FAILED_STATUS_CODE);
                baseResponse.setDescription("Does not exist");
                return baseResponse;
            }
            if (are.get(0).getStatus().equals(value)) {
                baseResponse.setStatusCode(FAILED_STATUS_CODE);
                baseResponse.setDescription("You are changing to the same status");
                return baseResponse;
            }
            int res = referrerDetailRepo.updateReferrerStatus(referrerCode, value, new Timestamp(cal.getTimeInMillis()), userId);
            baseResponse.setStatusCode(SUCCESS_STATUS_CODE);
            baseResponse.setDescription(DEFAULT_SUCCESS_STATUS_MSG);
        } catch (Exception ex) {
            baseResponse.setStatusCode(INTERNAL_SERVER_ERR_STATUS_CODE);
            baseResponse.setDescription(ex.getMessage());
            LOG.warning(ex.getMessage());
        }
        return baseResponse;
    }

    /*
    public BaseResponse getReferrerWithPaymentOption(String accountNo, String  paymentStatus) {
        BaseResponse baseResponse = new BaseResponse();
        try {
            List<ReferringDetailEn> ipe = referringDetailRepo.findReferrerWithPaymentOption(accountNo, paymentStatus);
            baseResponse.setStatusCode(SUCCESS_STATUS_CODE);
            baseResponse.setDescription(DEFAULT_SUCCESS_STATUS_MSG);
            baseResponse.setData(ipe);
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return baseResponse;
    }

     */


    public BaseResponse getReferringDynamicData() {
        BaseResponse baseResponse = new BaseResponse();
        try {
            List<ReferringDynamicDataEn> ipe = referringDynamicDataRepo.findAll();
            baseResponse.setStatusCode(SUCCESS_STATUS_CODE);
            baseResponse.setDescription(DEFAULT_SUCCESS_STATUS_MSG);
            baseResponse.setData(ipe);
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return baseResponse;
    }

    public BaseResponse saveReferringDynamicData(ReferringDynamicData referringDynamicData) {
        BaseResponse baseResponse = new BaseResponse();
        try {
            ReferringDynamicDataEn referringDynamicDataEn = new ReferringDynamicDataEn(referringDynamicData, "I");
            referringDynamicDataRepo.save(referringDynamicDataEn);
            baseResponse.setStatusCode(SUCCESS_STATUS_CODE);
            baseResponse.setDescription(DEFAULT_SUCCESS_STATUS_MSG);

        } catch (Exception ex) {
            baseResponse.setStatusCode(INTERNAL_SERVER_ERR_STATUS_CODE);
            baseResponse.setDescription(ex.getMessage());
            LOG.log(Level.SEVERE, ex.getMessage());
        }

        return baseResponse;
    }

    public BaseResponse updateReferralDynamicData(ReferringDynamicData referralDynamicData) {
        BaseResponse baseResponse = new BaseResponse();
        try {
            //  1 is used because the table will have a single/one record.
            Optional<ReferringDynamicDataEn> ipe = referringDynamicDataRepo.findById(1);
            if (!ipe.isPresent()) {
                baseResponse.setStatusCode(FAILED_STATUS_CODE);
                baseResponse.setDescription("Does not exist");
                return baseResponse;
            }
            ReferringDynamicDataEn oldEntity = ipe.get();
            int id = oldEntity.getId();
            ReferringDynamicDataEn newReferringDynamicData = new ReferringDynamicDataEn(referralDynamicData, "U");
            newReferringDynamicData.setId(id);
            newReferringDynamicData.setInsertedDt(oldEntity.getInsertedDt());
            newReferringDynamicData.setInsertedBy(oldEntity.getInsertedBy());
            referringDynamicDataRepo.save(newReferringDynamicData);
            baseResponse.setStatusCode(SUCCESS_STATUS_CODE);
            baseResponse.setDescription("Record updated successful");
            baseResponse.setData(newReferringDynamicData);
        } catch (Exception ex) {
            baseResponse.setStatusCode(INTERNAL_SERVER_ERR_STATUS_CODE);
            baseResponse.setDescription(ex.getMessage());
            LOG.warning(ex.getMessage());
        }
        return baseResponse;
    }

    public BaseResponse getReferrerStats(String accountNo) {
        BaseResponse baseResponse = new BaseResponse();
        int asDirectReferred = 0;
        int asAggregatorReferred = 0;
        int asSubAggregatorReferred = 0;

        aggregatorRequestRepo.findByAccountNo(accountNo);

        List<ReferrerTypeStat> referrerStatList;
        String description = "NO RECORD FOUND";
        //    getTotalReferred getTotalReferredAndFund getTotalReferredCardHolder
        Map<String, Integer> referrerCountMap = new HashMap<>();
        Map<String, Object> responseMap = new HashMap<>();
        // Map<String, Integer> resultMap = new HashMap<>();
        //  Map<String, Integer> resultMap = new HashMap<>();
        try {

            List<AggregatorRequestEn> aggregatorRequestEns = aggregatorRequestRepo.findByAccountNo(accountNo);
            List<ReferrerDetailEn> referrerDetailEns = referrerDetailRepo.findByReferrerAccountNo(accountNo);
            // Optional<Double> totalEarned = paymentHistoryRepo.getTotalEarned(accountNo);

            Double totalEarned = paymentHistoryRepo.getTotalEarned(accountNo).orElse(0.0);

            referrerStatList = referringDetailRepo.getReferrerStats(accountNo);
            for (ReferrerTypeStat rts : referrerStatList) {
                if (rts.getReferrerType().equals("NON-AGGREGATOR")) {
                    asDirectReferred = rts.getReferrerTypeCount();
                }
                if (rts.getReferrerType().equals("AGGREGATOR")) {
                    asAggregatorReferred = rts.getReferrerTypeCount();
                }
                if (rts.getReferrerType().equals("SUB-AGGREGATOR")) {
                    asDirectReferred = rts.getReferrerTypeCount();
                }

            }

            referrerCountMap.put("direct-code-referred-count", asDirectReferred);
            referrerCountMap.put("aggregator-code-referred-count", asAggregatorReferred);
            //referrerCountMap.put("total-amount-earned", totalEarned);
            // resultMap.put("sub-aggregator-referred-count", asSubAggregatorReferred);

            responseMap.put("referrer-stats", referrerCountMap);
            responseMap.put("aggregator-req-status", aggregatorRequestEns);
            responseMap.put("referrer-detail", referrerDetailEns);
            responseMap.put("total-amount-earned", totalEarned);

            baseResponse.setStatusCode(SUCCESS_STATUS_CODE);
            baseResponse.setData(responseMap);

        } catch (Exception ex) {
            LOG.log(Level.SEVERE, ex.getMessage());
        }
        return baseResponse;

    }


    public BaseResponse getReferrerStatsForAdmin(String referrerCode) {
        BaseResponse baseResponse = new BaseResponse(SUCCESS_STATUS_CODE, "No Record Found", null);
        int asDirectReferred = 0;
        int asAggregatorReferred = 0;
        int asSubAggregatorReferred = 0;

        List<ReferrerTypeStat> referrerStatList;

        Map<String, Object> responseMap = new HashMap<>();
        try {
            List<ReferrerDetailEn> referrerDetailEns = referrerDetailRepo.findByReferrerCode(referrerCode);
            //Double totalEarned = paymentHistoryRepo.getTotalEarnedByReferrerCode(referrerCode).orElse(0.0);
            referrerStatList = referringDetailRepo.getIndividualReferrerStats(referrerCode);
            responseMap.put("referrer-detail", referrerDetailEns);
            responseMap.put("referred-count", referrerStatList.get(0).getReferrerTypeCount());
            // responseMap.put("total-amount-earned", totalEarned);
            baseResponse.setStatusCode(SUCCESS_STATUS_CODE);
            baseResponse.setDescription(DEFAULT_SUCCESS_STATUS_MSG);
            baseResponse.setData(responseMap);

        } catch (Exception ex) {
            LOG.log(Level.SEVERE, ex.getMessage());
        }
        return baseResponse;
    }


    public BaseResponse getAggregatorStats() {
        BaseResponse baseResponse = new BaseResponse(SUCCESS_STATUS_CODE, "No record found", null);
        try {
            baseResponse.setStatusCode(SUCCESS_STATUS_CODE);
            baseResponse.setDescription(DEFAULT_SUCCESS_STATUS_MSG);
            baseResponse.setData(referringDetailRepo.getAggregatorStats());

        } catch (Exception ex) {
            LOG.log(Level.SEVERE, ex.getMessage());
        }
        return baseResponse;

    }

    public BaseResponse getAggregatorKpi() {
        BaseResponse baseResponse = new BaseResponse(SUCCESS_STATUS_CODE, "No record found", null);
        try {
            baseResponse.setStatusCode(SUCCESS_STATUS_CODE);
            baseResponse.setDescription(DEFAULT_SUCCESS_STATUS_MSG);
            baseResponse.setData(referringDetailRepo.getAggregatorKpi());

        } catch (Exception ex) {
            LOG.log(Level.SEVERE, ex.getMessage());
        }
        return baseResponse;

    }

    public BaseResponse getReferrerTypeStats() {
        BaseResponse baseResponse = new BaseResponse(SUCCESS_STATUS_CODE, "No record found", null);
        int totalAggregator = 0;
        int totalSubAggregator = 0;
        int totalNonAggregator = 0;

        List<ReferrerTypeStat> referrerTypeStat;
        String description = "NO record found";
        //    getTotalReferred getTotalReferredAndFund getTotalReferredCardHolder
        Map<String, Integer> resultMap = new HashMap<>();
        try {
            referrerTypeStat = referringDetailRepo.getReferrerTypeStats();

            for (ReferrerTypeStat rts : referrerTypeStat) {
                if (rts.getReferrerType().equals("AGGREGATOR")) {
                    totalAggregator = rts.getReferrerTypeCount();
                }
                if (rts.getReferrerType().equals("SUB-AGGREGATOR")) {
                    totalSubAggregator = rts.getReferrerTypeCount();
                }
                if (rts.getReferrerType().equals("NON-AGGREGATOR")) {
                    totalNonAggregator = rts.getReferrerTypeCount();
                }

            }

            resultMap.put("total-aggregator", totalAggregator);
            resultMap.put("total-sub-aggregator", totalSubAggregator);
            resultMap.put("total-non-aggregator", totalNonAggregator);
            baseResponse.setStatusCode(SUCCESS_STATUS_CODE);
            baseResponse.setDescription(DEFAULT_SUCCESS_STATUS_MSG);
            baseResponse.setData(resultMap);

        } catch (Exception ex) {
            LOG.log(Level.SEVERE, ex.getMessage());
        }
        return baseResponse;

    }

    public BaseResponse getReferrerTypeList(String referrerType) {
        BaseResponse baseResponse = new BaseResponse(SUCCESS_STATUS_CODE, "No record found", null);

        try {
            baseResponse.setStatusCode(SUCCESS_STATUS_CODE);
            baseResponse.setDescription(DEFAULT_SUCCESS_STATUS_MSG);
            baseResponse.setData(referringDetailRepo.getReferrerTypeList(referrerType));

        } catch (Exception ex) {
            LOG.log(Level.SEVERE, ex.getMessage());
        }
        return baseResponse;

    }

    public BaseResponse getReferrals(String referrerCode) {
        BaseResponse baseResponse = new BaseResponse(SUCCESS_STATUS_CODE, "No record found", null);
        try {
            baseResponse.setStatusCode(SUCCESS_STATUS_CODE);
            baseResponse.setDescription(DEFAULT_SUCCESS_STATUS_MSG);
            baseResponse.setData(referringDetailRepo.getReferrals(referrerCode));

        } catch (Exception ex) {
            LOG.log(Level.SEVERE, ex.getMessage());
        }
        return baseResponse;

    }


    public BaseResponse getReferralCount(String referrerCode) {
        BaseResponse baseResponse = new BaseResponse(SUCCESS_STATUS_CODE, "No record found", null);
        Map<String, Long> resultMap = new HashMap<>();
        try {
            Long count = referringDetailRepo.countByReferrerCode(referrerCode);
            resultMap.put("referral-count", count);
            baseResponse.setStatusCode(SUCCESS_STATUS_CODE);
            baseResponse.setDescription(DEFAULT_SUCCESS_STATUS_MSG);
           // baseResponse.setData(resultMap.put("referral-count",referringDetailRepo.countByReferrerCode(referrerCode) ));
            baseResponse.setData(resultMap);

        } catch (Exception ex) {
            LOG.log(Level.SEVERE, ex.getMessage());
        }
        return baseResponse;

    }


    public BaseResponse getPaymentHistory(String accountNo, String startDt, String endDt) {
        BaseResponse baseResponse = new BaseResponse(SUCCESS_STATUS_CODE, "No record found", null);

        try {
            baseResponse.setStatusCode(SUCCESS_STATUS_CODE);
            baseResponse.setDescription(DEFAULT_SUCCESS_STATUS_MSG);
            baseResponse.setData(paymentHistoryRepo.getPaymentHistory(accountNo, startDt, endDt));

        } catch (Exception ex) {
            LOG.log(Level.SEVERE, ex.getMessage());
        }
        return baseResponse;

    }


    private SingleTransferResp handleSingleTransferRq(BigDecimal amount, String crAccountNumber, String drAccountNumber, String paymentRef, String narration, HashMap<String, String> spaHeader) {
        SingleTransferResp response = new SingleTransferResp();
        SimpleDateFormat sf = new SimpleDateFormat("ddMMyyyyHHmmss");
        SinglePostRq singlePostRq = new SinglePostRq();
        singlePostRq.setAmount(amount);
        singlePostRq.setBeneficiaryNarration(narration);
        singlePostRq.setNarration(narration);
        singlePostRq.setChannelId(channelId);
        singlePostRq.setCreditAccountNumber(crAccountNumber);//3855257006
        singlePostRq.setDebitAccountNumber("5642853724");
        singlePostRq.setExternalRef(paymentRef);
        singlePostRq.setSenderNarration(narration);
        singlePostRq.setUsername(APP_SERVICE);
        singlePostRq.setIpAddress(IP_ADDRESS);
        singlePostRq.setProductCode("");
        singlePostRq.setTransType("LOCAL");
        singlePostRq.setValueDate(AppUtil.getDateAsString("yyyy-MM-dd"));
        try {
            System.out.println("<<=======Request==========>>");
            System.out.println(singlePostRq);
            System.out.println("<<========================>>");
            BaseResponse transferResponse = transactionFeign.singlePostAndAuth(singlePostRq, spaHeader);
            //  BaseResponse transferResponse = transactionFeign.singlePostAndAuth(singlePostRq);
            System.out.println("<<=======Response==========>>");
            System.out.println(transferResponse);
            System.out.println("<<==========================>>");
            if (transferResponse.getStatusCode() == 200) {
                response.setResponseCode("00");
                response.setResponseText("Transfer completed successfully for " + singlePostRq.getAmount());
                response.setTransactionDate(sf.format(new Date()));
                response.setTransRef(singlePostRq.getExternalRef());
            } else {
                response.setResponseCode(String.valueOf(transferResponse.getStatusCode()));
                response.setResponseText(transferResponse.getDescription());
                response.setTransactionDate(sf.format(new Date()));
                response.setTransRef(singlePostRq.getExternalRef());
            }
        } catch (Exception ex) {
            ex.printStackTrace();
            response.setResponseCode("7799");
            response.setResponseText("UNKNOWN ERROR");
            response.setTransactionDate(sf.format(new Date()));
            response.setTransRef(singlePostRq.getExternalRef());
        }
        return response;
    }

    @Transactional
    public void handleReferrerPayment() throws Exception {

        JsonObject jsonObject = null;
        SingleTransferResp response = new SingleTransferResp();
        BaseResponse baseResponse = new BaseResponse();

        HashMap<String, String> spaHeader = new HashMap<>();
        // spaHeader.put("customerId", this.getCustomerId(rd.getReferrerAccountNo()));
        spaHeader.put("customerId", "2");
        spaHeader.put("channel-Id", channelId);
        spaHeader.put("x-api-key", xApiKey);
        spaHeader.put("userEmail", userEmail);

        System.out.println(" Process Started ");

        try {
            List<ReferringDetailEn> referringDetail = referringDetailRepo.getReferringDetail("1");

            Optional<ReferringDynamicDataEn> referringDynamicData = referringDynamicDataRepo.findById(1);

            System.out.println("List count " + referringDetail.size());

            if (referringDynamicData.isPresent()) {

                ReferringDynamicDataEn rDd = referringDynamicData.get();

                for (ReferringDetailEn rd : referringDetail) {

                    try {
                        System.out.println("<========  :: Here in payment section :: ==========>");

                        CummulativeByDateTypeReq cummulativeByDateTypeReq = new CummulativeByDateTypeReq();
                        cummulativeByDateTypeReq.setEndDate("2026-04-31");
                        cummulativeByDateTypeReq.setStartDate("2026-03-01");
                        cummulativeByDateTypeReq.setAccountNumber(rd.getReferralAmountNo());
                        String[] transType = new String[2];
                        transType[0] = "AIRTIME";
                        transType[1] = "BUNDLE";
                        cummulativeByDateTypeReq.setTransType(transType);

                        System.out.println(">>>>> :::::  Header  ::::: <<<<<");
                        System.out.println(spaHeader);
                        System.out.println(">>>>> :::::  cummulativeByDateTypeReq ::::: <<<<<");
                        System.out.println(cummulativeByDateTypeReq);

                        baseResponse = transactionHistoryFeign.getCummulativeByDateType(cummulativeByDateTypeReq, spaHeader);
                        System.out.println(">>>>> :::::  Cummulative  By DateType Response ::::: <<<<<");
                        System.out.println(baseResponse);

                        if (baseResponse.getStatusCode() == 200) {

                            jsonObject = new Gson().fromJson(new Gson().toJson(baseResponse.getData()),
                                    JsonObject.class);

                            double cumulativeAmount = Double.parseDouble(jsonObject.get("cumulativeAmount").getAsString());

                            if (cumulativeAmount >= rDd.getTargetAmount()) {

                                String narration = "Onboard referring payment from " + rd.getReferralName();

                                response = handleSingleTransferRq(BigDecimal.valueOf(rDd.getReferrerRegularPayAmount()), rd.getReferrerAccountNo(), rDd.getReferLedgerAccountNumber(), rd.getPaymentRef(), narration, spaHeader);

                                System.out.println("<========  ::  payment response :: ==========>");
                                System.out.println(response);

                                PaymentHistory ph = new PaymentHistory();

                                String status = response.getResponseCode().equals("00") ? "0" : "1";

                                ph.setAmount(BigDecimal.valueOf(rDd.getReferrerOnboardFirstPayAmount()));
                                ph.setPayment_dt(new Date());
                                ph.setPaymentDescription(response.getResponseText());
                                ph.setPaymentPurpose("ONBOARDING-PAYMENT");
                                ph.setPaymentStatus(status);
                                ph.setReferralName(rd.getReferralName());
                                ph.setReferrerAccountNo(rd.getReferrerAccountNo());
                                ph.setPaymentRef(rd.getPaymentRef());

                               // paymentHistoryRepo.save(new PaymentHistoryEn(ph));
                                referringDetailRepo.updateReferringDetails(rd.getId(), status);
                            }

                        }
                    } catch (Exception e) {
                        // Generic handler for any other unexpected exceptions
                        System.out.println("An unexpected error occurred: " + e.getMessage() + ". Continuing to next payment");
                    }
                }

            } else {
                System.out.println("Referrer Payment is yet to be configured");
            }
        } catch (Exception ex) {
            // transferRequest.setResponseCode("01");
            //  ftSingleCreditRequestRepo.updateFundTransferReq(response.getSessionID(), "01", "EXCEPTION", "");
            LOG.log(Level.SEVERE, ex.getMessage());
        }

    }

    private String getCustomerId(String accountNo) {

        String response = "";
        JsonObject jsonObject = null;
        BaseResponse accountDetailResponse = customerDetailFeign.getCustomerDetail(accountNo);
        System.out.println("AccountDetail  :: " + accountDetailResponse);


        if (accountDetailResponse.getStatusCode() == 200) {
            // parse response from baseResponse data
            jsonObject = new Gson().fromJson(new Gson().toJson(accountDetailResponse.getData()),
                    JsonObject.class);
            boolean pnc = jsonObject.get("pnc").getAsBoolean();
            response = jsonObject.get("customerId").getAsString();

        }
        return response;
    }

    private HashMap<String, String> getAccountDetail(String accountNo) {
        BaseResponse baseResponse = new BaseResponse();
        HashMap<String, String> spaHeader = new HashMap<>();
        HashMap<String, String> hmResp = new HashMap<>();
        JsonObject jsonObject = null;
        spaHeader.put("channel-id", channelId);
        spaHeader.put("x-api-key", xApiKey);
        spaHeader.put("userEmail", userEmail);
        try {
            baseResponse = customerDetailFeign.getCustomerDetailWithAddress(accountNo, spaHeader);
            System.out.println(" baseResponse ::  " + baseResponse);
            if (baseResponse.getStatusCode() == 200 && baseResponse.getData() != null) {
                jsonObject = new Gson().fromJson(new Gson().toJson(baseResponse.getData()),
                        JsonObject.class);
                hmResp.put("account-name", jsonObject.get("accountName").getAsString());
                hmResp.put("email", jsonObject.get("email").getAsString());
                hmResp.put("phonenumber", jsonObject.get("phoneNumber").getAsString());
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return hmResp;

    }


    public BaseResponse saveAggregatorRegistration(AggregatorRegistration aggReg) {
        BaseResponse baseResponse = new BaseResponse(FAILED_STATUS_CODE, "Referrer Code already exist", null);
        JsonObject jsonObject = null;
        Map<String, String> placeholders = new HashMap<>();
        try {

            String referrerCode = aggReg.getReferrerCode();

            if (referrerCode.isEmpty()) {
                String code = AppUtil.getCodeGenerate(6);
                aggReg.setReferrerCode("A" + code);
                aggReg.setSubReferrerCode("A" + code + "1");
            } else {
                aggReg.setSubReferrerCode(aggReg.getReferrerCode() + "1");
            }

            HashMap<String, String> gad = getAccountDetail(aggReg.getAccountNo());

            if (!gad.isEmpty()) {

                String password = AppUtil.getCodeGenerate(15);
                ReferrerDetailEn referrerDetailEn = new ReferrerDetailEn(new ReferrerDetail(gad.get("account-name"), aggReg.getAccountNo(), aggReg.getReferrerCode(), aggReg.getSubReferrerCode(), "AGGREGATOR", "", null, null, null));
                referrerDetailRepo.save(referrerDetailEn);
                userWhitelistRepo.save(new UserWhitelistEn(new UserWhitelist(aggReg.getAccountNo(), aggReg.getReferrerCode(), hashPassword(password), gad.get("email"), gad.get("account-name"), "0", "1", "AGGREGATOR")));
                AggregatorRegistrationEn aggregatorRegistrationEn = new AggregatorRegistrationEn(aggReg);
                aggregatorRegistrationRepo.save(aggregatorRegistrationEn);
                baseResponse.setStatusCode(SUCCESS_STATUS_CODE);
                baseResponse.setDescription(DEFAULT_SUCCESS_STATUS_MSG);

                //send mail
                placeholders.put("aggregatorName", gad.get("account-name"));
                placeholders.put("username", gad.get("email"));
                placeholders.put("password", password);
                placeholders.put("managerName", "Ayodele Adedugba");
                placeholders.put("managerPhone", "07062029292");
                placeholders.put("managerEmail", "aadedugba@ethicamfb.com");
                sendEmail(placeholders, gad.get("email"), "aggregatorApplicationAccepted");

            } else {
                baseResponse = new BaseResponse(FAILED_STATUS_CODE, "Account Number not found", null);

            }

            //  }
        } catch (Exception ex) {
            baseResponse.setStatusCode(INTERNAL_SERVER_ERR_STATUS_CODE);
            baseResponse.setDescription(ex.getMessage());
            LOG.log(Level.SEVERE, ex.getMessage());
        }
        return baseResponse;
    }

    public BaseResponse aggregatorExpressList(String status) {
        BaseResponse baseResponse = new BaseResponse(SUCCESS_STATUS_CODE, "No Record found", null);
        List<AggregatorExpressionList> aggregatorEnrollmentList = null;
        try {
            if (status.isEmpty()) {
                aggregatorEnrollmentList = aggregatorExpressionRepo.getAggregatorExpression();
            } else {
                aggregatorEnrollmentList = aggregatorExpressionRepo.getAggregatorExpressionStatus(status);
            }
            baseResponse.setStatusCode(SUCCESS_STATUS_CODE);
            baseResponse.setDescription(DEFAULT_SUCCESS_STATUS_MSG);
            baseResponse.setData(aggregatorEnrollmentList);
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return baseResponse;
    }

    public BaseResponse aggregatorExpressionByMobilizerCode(String code) {
        BaseResponse baseResponse = new BaseResponse(SUCCESS_STATUS_CODE, "No record found", null);
        try {
            baseResponse.setStatusCode(SUCCESS_STATUS_CODE);
            baseResponse.setDescription(DEFAULT_SUCCESS_STATUS_MSG);
            baseResponse.setData(aggregatorExpressionRepo.getAggregatorByMobilizerCode(code));

        } catch (Exception ex) {
            LOG.log(Level.SEVERE, ex.getMessage());
        }
        return baseResponse;
    }

    /*
    public void airtimeBundleCallbackProcess(AirtimeBundleCBReq airtimeBundleCBReq) {

        airtimeBundleCBReq.getAccountNo();

           Optional<ReferrerPaymentDetailResp> lowerResponse = referrerDetailRepo.lowerLevelDetail(airtimeBundleCBReq.getAccountNo());

        if (lowerResponse.isPresent()) {
            if (lowerResponse.get().getReferrerType().equals("SUB-AGGREGATOR")) {

                Optional<ReferrerPaymentDetailResp> upperResponse = referrerDetailRepo.upperLevelDetail(lowerResponse.get().getReferrerAccountNo());
                if (upperResponse.get().getReferrerType().equals("AGGREGATOR")) {


                }
            } else if (lowerResponse.get().getReferrerType().equals("INFLUENCER")) {


            }

        }
    }
*/

    public BaseResponse createMobilizer(Mobilizer mobilizer) {
        BaseResponse baseResponse = new BaseResponse();
        try {
            List<MobilizerEn> mobilizerEnList = mobilizerRepo.checkAggregatorExpression(mobilizer.getPhonenumber(), mobilizer.getEmail());

            if (mobilizerEnList.isEmpty()) {
                String code = AppUtil.generateId();
                mobilizer.setUrl(mobilizerUrl + code);
                mobilizer.setCode(code);
                MobilizerEn MobilizerEn = new MobilizerEn(mobilizer);
                mobilizerRepo.save(MobilizerEn);
                baseResponse.setStatusCode(SUCCESS_STATUS_CODE);
                baseResponse.setDescription(DEFAULT_SUCCESS_STATUS_MSG);

                Map<String, String> placeholders = new HashMap<>();
                placeholders.put("url", mobilizer.getNames());
                sendEmail(placeholders, mobilizer.getEmail(), "aggregatorExpressionOfInterest");
            } else {
                baseResponse.setStatusCode(400);
                baseResponse.setDescription("Aggregator ready submitted request");
            }

        } catch (Exception ex) {
            baseResponse.setStatusCode(INTERNAL_SERVER_ERR_STATUS_CODE);
            baseResponse.setDescription(ex.getMessage());
            LOG.warning(ex.getMessage());
        }
        return baseResponse;
    }

    public BaseResponse mobilizerList(String status) {
        BaseResponse baseResponse = new BaseResponse(SUCCESS_STATUS_CODE, "No record found", null);
        try {
            baseResponse.setStatusCode(SUCCESS_STATUS_CODE);
            baseResponse.setDescription(DEFAULT_SUCCESS_STATUS_MSG);
            if (!status.isEmpty()) {
                baseResponse.setData(mobilizerRepo.findByStatus(status));
            } else {
                baseResponse.setData(mobilizerRepo.findAll());
            }

        } catch (Exception ex) {
            LOG.log(Level.SEVERE, ex.getMessage());
        }
        return baseResponse;
    }

    public BaseResponse verifyMobilizer(String code) {
        BaseResponse baseResponse = new BaseResponse(FAILED_STATUS_CODE, "Record not found", null);
        boolean isExist = false;
        try {
            List<MobilizerEn> mobilizerEnList = mobilizerRepo.verifyMobilizerCode(code);
            if (!mobilizerEnList.isEmpty()) {
                baseResponse.setStatusCode(SUCCESS_STATUS_CODE);
                baseResponse.setDescription(DEFAULT_SUCCESS_STATUS_MSG);
                if (mobilizerEnList.get(0).getStatus().equals("1")) {
                    baseResponse.setDescription("INACTIVE-MOBILIZER-CODE");
                }
                baseResponse.setData(mobilizerEnList);
            }
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return baseResponse;
    }

    @Transactional
    public BaseResponse changeMobilizerStatus(String code, String status) {
        BaseResponse baseResponse = new BaseResponse(FAILED_STATUS_CODE, "Record not found", null);

        try {
            List<MobilizerEn> mobilizerEnList = mobilizerRepo.verifyMobilizerCode(code);
            if (!mobilizerEnList.isEmpty()) {
                mobilizerRepo.changeMobilizerStatus(code, status);
                baseResponse.setStatusCode(SUCCESS_STATUS_CODE);
                baseResponse.setDescription(DEFAULT_SUCCESS_STATUS_MSG);
                baseResponse.setData(null);
            }
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return baseResponse;
    }

    public void sendEmail(Map<String, String> placeholders, String email, String template) {

        // Build emailDto
        EmailDto emailSender = new EmailDto();
        emailSender.setAttachment("");
        emailSender.setAttachmentName("");
        emailSender.setPlaceholders(placeholders);
        emailSender.setReceiverEmail(email);
        emailSender.setTemplateName(template);

        // Build request body
        EmailRequest requestBody = new EmailRequest();
        requestBody.setEmailActive("true");
        requestBody.setEmailDto(emailSender);

        // Set headers
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.add("channel-id", notificationChannelId);
        headers.add("x-api-key", notificationXApiKey);

        HttpEntity<EmailRequest> entity = new HttpEntity<>(requestBody, headers);

        // Send POST request
        ResponseEntity<String> response = restTemplate.exchange(
                notificationUrl,
                HttpMethod.POST,
                entity,
                String.class
        );

        System.out.println("Status : " + response.getStatusCode());
        System.out.println("Response: " + response.getBody());
    }

    public BaseResponse verifyRegCode(String code) {
        BaseResponse baseResponse = new BaseResponse(FAILED_STATUS_CODE, "Record not found", null);
        try {
            List<AggregatorExpressionEn> mobilizerEnList = aggregatorExpressionRepo.verifyRegCode(code);
            if (!mobilizerEnList.isEmpty()) {
                baseResponse.setStatusCode(SUCCESS_STATUS_CODE);
                baseResponse.setDescription(DEFAULT_SUCCESS_STATUS_MSG);
                baseResponse.setData(null);
            }
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return baseResponse;
    }


}





