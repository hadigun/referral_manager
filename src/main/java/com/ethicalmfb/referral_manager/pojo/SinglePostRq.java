/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.ethicalmfb.referral_manager.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

/**
 *
 * @author gol
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class SinglePostRq {
    
    private BigDecimal amount;
    private String debitAccountNumber;
    private String creditAccountNumber;
    private String externalRef;
    private String channelId;
    private String senderNarration;
    private String beneficiaryNarration;
    private String narration;
    private String ipAddress;
    private String username;
    private String  valueDate;
    private String productCode;
    private String transType;


    /*
    public SinglePostRq(TransEntry t) {
        this.amount = t.getAmount();
        this.debitAccountNumber = t.getDebitAccountNumber();
        this.creditAccountNumber = t.getCreditAccountNumber();
        this.narration = t.getNarration();
    }*/
    
    
    
    
    
}
