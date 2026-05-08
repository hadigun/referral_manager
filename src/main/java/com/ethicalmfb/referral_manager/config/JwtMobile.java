package com.ethicalmfb.referral_manager.config;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Service;

import javax.servlet.http.HttpServletRequest;
import java.util.Date;

@Service
public class JwtMobile {

    private final Environment environment;

    public JwtMobile(Environment environment) {
        this.environment = environment;
    }

    public Claims validateTokenMobile(HttpServletRequest request) throws Exception {
        String authHeader = request.getHeader("Authorization");

        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            throw new Exception("Missing or invalid Authorization header");
        }

        String token = authHeader.substring(7);

        try {
            return Jwts.parserBuilder()
                    .setSigningKey(environment.getProperty("kwt.mobile"))
                    .build()
                    .parseClaimsJws(token)
                    .getBody();
            // } catch (SignatureException e) {
            //   throw new Exception("Invalid token signature");
        } catch (Exception e) {
            throw new Exception("Token Expired");
        }
    }

 public Claims validateTokenAdmin(HttpServletRequest request) throws Exception {
        String authHeader = request.getHeader("Authorization");
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            throw new Exception("Missing or invalid Authorization header");
        }
        String token = authHeader.substring(7);
        try {
            return Jwts.parserBuilder()
                    .setSigningKey(environment.getProperty("kwt.admin"))
                    .build()
                    .parseClaimsJws(token)
                    .getBody();
            // } catch (SignatureException e) {
            //   throw new Exception("Invalid token signature");
        } catch (Exception e) {
            System.out.println(e.getMessage());
            throw new Exception("Token Expired");
        }
    }


    public String getEmailFromToken(Claims claims) {
        return claims.getSubject();
    }

    public Date getIssuedDateFromToken(Claims claims) {
        return claims.getIssuedAt();
    }

    public Date getExpiryDateFromToken(Claims claims) {

        return claims.getExpiration();
    }

    public boolean isTokenExpired(Claims claims) {
        Date expiryDate = getExpiryDateFromToken(claims);
        return expiryDate.before(new Date());
    }

    public void validateTokenWithExpiration(HttpServletRequest request) throws Exception {
        Claims claims = validateTokenMobile(request);

        if (isTokenExpired(claims)) {
            throw new Exception("Token has expired");
        }

        String email = getEmailFromToken(claims);
        Date issuedDate = getIssuedDateFromToken(claims);
        Date expiryDate = getExpiryDateFromToken(claims);
        boolean isTokenExpired = isTokenExpired(claims);
        System.out.println("Token is valid. Email: " + email);
        System.out.println("Issued At: " + issuedDate);
        System.out.println("Expires At: " + expiryDate);
        System.out.println("isTokenExpired : " + isTokenExpired);

    }

    public boolean isTokenValid(HttpServletRequest request) {
        boolean response = false;
        try {

                response = isTokenExpired(validateTokenMobile(request));

        } catch (Exception e) {
            response = true;
        }
        return response;
    }
}