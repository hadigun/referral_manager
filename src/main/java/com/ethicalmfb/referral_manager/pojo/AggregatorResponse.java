package com.ethicalmfb.referral_manager.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import java.util.Date;

@Data
@NoArgsConstructor
@AllArgsConstructor

public class AggregatorResponse {

   // @NotNull
    private int id;

    @NotEmpty
    private String reason;

    @NotEmpty
    private String status;

    @NotEmpty
    private String processedBy;

}
