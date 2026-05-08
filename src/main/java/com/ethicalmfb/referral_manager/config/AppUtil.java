
/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.ethicalmfb.referral_manager.config;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.security.SecureRandom;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.UUID;

/**
 * @author gol
 */

public class AppUtil {
    public static final int FAILED_STATUS_CODE = 400;
    public static final String DEFAULT_FAILED_STATUS_MSG = "An error occurred";

    public static final int SUCCESS_STATUS_CODE = 200;
    public static final String DEFAULT_SUCCESS_STATUS_MSG = "SUCCESSFUL";

    public static final int INTERNAL_SERVER_ERR_STATUS_CODE = 500;
    public static final String INTERNAL_SERVER_ERROR = "Internal server error";

    public static final int UNATHOURIZE_STATUS_CODE = 401;
    public static final String UNATHORIZE_STATUS_MSG = "Permission denied";

    public static final int FORBIDDEN_STATUS_CODE = 401;
    public static final String FORBIDDEN_STATUS_MSG = "Forbidden";

    public static final String IP_ADDRESS = "127.0.0.1";
    public static final String APP_SERVICE = "103";

    public static final String BVN_VALIDATION_REGEX = "^\\d{11}$";
    public static final String BVN_VALIDATION_ERROR = "BVN must be 11 digits";
    public static final String DATE_OF_BIRTH_REGEX = "^\\d{4}-\\d{2}-\\d{2}$";
    public static final String DATE_OF_BIRTH_VALIDATE_ERR = "Date of birth must be in the format YYYY-DD-MM";

    public static final String NAME_VALIDATION_REGEX = "^[a-zA-Z]{3,}(?: [a-zA-Z]+){0,2}$";
    public static final String PHONENUMBER_VALIDATION_REGEX = "^\\d{11}$";
    public static final String PHONENUMBER_VALIDATION_ERROR_MESSAGE = "Phonenumber must be 11 digits";
    public static final String FULLNAME_VALIDATION_REGEX = "^[a-zA-Z]{3,}.*[s.]*$";


    public static final String PASSWORD_PATTERN = "^(?=.*[0-9])(?=.*[a-z])(?=.*[A-Z])(?=.*[!@#&()–[{}]:;',?/*~$^+=<>]).{6,20}$";

    public static final String PASSWORD_VALIDATION_ERR_MESSAGE = "New password must contain at least one lowercase, one uppercase, one special character, one digit and a length of at least 6 characters.";

    public static final String GENDER_REGEX = "^[M|F]{1}$";

    public static final String GENDER_REGEX_ERR_MESSAGE = "Gender Must be M or F";

    public static final String OTP_VALIDATION_REGEX = "^\\d{6}$";
    public static final String OTP_VALIDATION_MSG = "OTP must be 6 digits";


    public static String convertDateFormat(String sourceDate, String sourceFormat, String finalFormat) {
        DateFormat originalFormat = new SimpleDateFormat(sourceFormat);
        DateFormat targetFormat = new SimpleDateFormat(finalFormat);
        // Date date;
        try {
            Date date = originalFormat.parse(sourceDate);
            return targetFormat.format(date);
        } catch (ParseException ex) {
            ex.printStackTrace();
        }
        return null;

    }


    public static String cleanPhonenumber(String phonenumber) {
        return phonenumber.substring(phonenumber.length() - 10);
    }

    public static String getRandomNumberInts(int length) {

        SecureRandom randomGenerator = new SecureRandom();
        String randNum = "";

        for (int idx = 1; idx <= length; ++idx) {
            int randomInt = randomGenerator.nextInt(10);
            randNum += Integer.toString(randomInt);
        }
        return randNum;

    }

    public static String getServiceCode(String serviceName, Long count) {

        int len = (String.valueOf(count)).length();
        String serviceCode = "";
        switch (len) {
            case 1:
                serviceCode = serviceName + "00000" + count;
                break;
            case 2:
                serviceCode = serviceName + "0000" + count;
                break;
            case 3:
                serviceCode = serviceName + "000" + count;
                break;
            case 4:
                serviceCode = serviceName + "00" + count;
                break;
            case 5:
                serviceCode = serviceName + "0" + count;
                break;
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
                serviceCode = serviceName + String.valueOf(count);
                break;
            default:
                break;
        }
        return serviceCode;

    }

    public static String getCodeGenerate(int length) {
        String CHARACTERS = "023456789ABCDEFGHJKLMNPQRSTUVWXYZabcdefghjklmnpqrstuvwxyz";
        final SecureRandom RANDOM = new SecureRandom();

        StringBuilder sb = new StringBuilder(length);
        for (int i = 0; i < length; i++) {
            sb.append(CHARACTERS.charAt(RANDOM.nextInt(CHARACTERS.length())));
        }
        return sb.toString();
    }


    public static String getDateAsString(String pattern) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(pattern);
        return simpleDateFormat.format(new Date());
    }

    public static double round(double number, int decimalPlaces) {
        BigDecimal bd = new BigDecimal(number);
        bd = bd.setScale(decimalPlaces, RoundingMode.FLOOR);
        return bd.doubleValue();
    }

    public static long diffOfDates(String date1, String date2) throws Exception {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        Calendar calendar1 = Calendar.getInstance();
        calendar1.setTime(sdf.parse(date1));

        Calendar calendar2 = Calendar.getInstance();
        calendar2.setTime(sdf.parse(date2));

        long milliseconds1 = calendar1.getTimeInMillis();
        long milliseconds2 = calendar2.getTimeInMillis();

        return (milliseconds2 - milliseconds1) / (1000 * 60 * 60 * 24);

    }

    public static String getObjectToJson(String data) {
        return data.replace("{", "{\"").replace("}", "\"}").replace(",", "\",\"").replace("=", "\":\"");
    }

    public static String generateId() {
        return UUID.randomUUID().toString().replace("-", "").substring(0, 15);
    }
}
