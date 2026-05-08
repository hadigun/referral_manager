package com.ethicalmfb.referral_manager.config;

import com.auth0.jwt.JWT;
import com.auth0.jwt.JWTVerifier;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.exceptions.JWTCreationException;
import com.auth0.jwt.exceptions.JWTVerificationException;
import com.auth0.jwt.interfaces.DecodedJWT;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.servlet.http.HttpServletRequest;
import java.util.Calendar;
import java.util.Date;

@Component
public class JwtAdmin {

    private static final Logger LOG = LoggerFactory.getLogger(JwtAdmin.class.getName());

    @Value("${kwt.admin}")
    private String sigKey;


    @Value("${kwt.admin.issuer}")
    private String issuer;

    public String createShortLiveToken(String email, Long userId, int validityInMinutes, Long groupId) {
        Calendar cal = Calendar.getInstance();
        cal.add(Calendar.MINUTE, validityInMinutes);
        Date expiryDate = cal.getTime();
        // TblBusinesses tokenEntity = new TblBusinesses();
        try {
            Algorithm algorithm = Algorithm.HMAC256(sigKey);
            String token = JWT.create()
                    .withIssuer(issuer)
                    .withExpiresAt(expiryDate)
                    .withIssuedAt(Calendar.getInstance().getTime())
                    .withNotBefore(Calendar.getInstance().getTime())
                    .withClaim("group", groupId)
                    .withClaim("email", email)
                    .withClaim("userId", userId)
                    .withClaim("type", "sl")
                    .withJWTId(email)
                    .sign(algorithm);
            return token;
        } catch (JWTCreationException | IllegalArgumentException exception) {
            LOG.info(exception.getMessage());
            System.out.println(exception.getMessage());
        }
        //Invalid Signing configuration / Couldn't convert Claims.
        return null;
    }


    public DecodedJWT validateToken(String token) {
        try {
            Algorithm algorithm = Algorithm.HMAC256(sigKey);
            JWTVerifier verifier = JWT.require(algorithm)
                    .withIssuer(issuer)
                    .build(); //Reusable verifier instance
            DecodedJWT jwt = verifier.verify(token);
            return jwt;
        } catch (JWTVerificationException | IllegalArgumentException exception) {
            LOG.info(exception.getMessage());
        }
        //Invalid signature/claims
        return null;
    }

    public String getUserId(String token) {
        try {
            Algorithm algorithm = Algorithm.HMAC256(sigKey);
            JWTVerifier verifier = JWT.require(algorithm)
                    .withIssuer(issuer)
                    .build(); //Reusable verifier instance
            DecodedJWT jwt = verifier.verify(token);
            // return jwt.getClaim("userId").asString();
            return jwt.getId();
        } catch (Exception exception) {
            //UTF-8 encoding not supported
            LOG.info(exception.getMessage());
        }
        //Invalid signature/claims
        return null;
    }

    public String getUserGroup(String token) {
        try {
            Algorithm algorithm = Algorithm.HMAC256(sigKey);
            JWTVerifier verifier = JWT.require(algorithm)
                    .withIssuer(issuer)
                    .build(); //Reusable verifier instance
            DecodedJWT jwt = verifier.verify(token);
            return jwt.getClaim("group").asString();
            //return jwt.;
        } catch (Exception exception) {
            //UTF-8 encoding not supported
            LOG.info(exception.getMessage());
        }
        //Invalid signature/claims
        return null;
    }


    public boolean isJwtExpired(String token) {
        try {
            Algorithm algorithm = Algorithm.HMAC256(sigKey); // Use the same secret used for JWT signing
            JWTVerifier verifier = JWT.require(algorithm).build();
            DecodedJWT jwt = verifier.verify(token);

            // Check if the token has expired
            return jwt.getExpiresAt().before(new Date());
        } catch (JWTVerificationException e) {
            // Token verification failed (e.g., invalid signature, malformed token)
            return true; // You can handle this case according to your needs
        }
    }

    public String getClaim(String token, String claim) {
        try {
            Algorithm algorithm = Algorithm.HMAC256(sigKey);
            JWTVerifier verifier = JWT.require(algorithm)
                    .withIssuer(issuer)
                    .build(); //Reusable verifier instance
            DecodedJWT jwt = verifier.verify(token);
            return jwt.getClaim(claim).asString();
        } catch (JWTVerificationException | IllegalArgumentException exception) {
            //UTF-8 encoding not supported
            LOG.info(exception.getMessage());
        }
        //Invalid signature/claims
        return null;
    }

    public String getHeader(HttpServletRequest request) throws Exception {
        String authHeader = null;

        if (request.getHeader("Authorization") != null) {
            authHeader = request.getHeader("Authorization");
        }

        return  authHeader;
    }
    public boolean isTokenValid(HttpServletRequest request) {
        boolean response = false;
        try {
            String hd = getHeader(request);

            if (hd != null) {
                response = isJwtExpired(hd);
            }

        } catch (Exception e) {
            response = true;
        }
        return response;
    }


}
