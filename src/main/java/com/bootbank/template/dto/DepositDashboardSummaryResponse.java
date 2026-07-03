package com.bootbank.template.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;

import java.math.BigDecimal;

@Getter
@Builder
@AllArgsConstructor
public class DepositDashboardSummaryResponse {

    private BigDecimal totalAmount;
    private Integer activeCount;
    private BigDecimal averageRate;
    private BigDecimal totalEarned;
    private String currency;
}
