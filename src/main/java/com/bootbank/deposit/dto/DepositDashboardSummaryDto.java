package com.bootbank.deposit.dto;

import com.bootbank.deposit.enums.Currency;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class DepositDashboardSummaryDto {
    private BigDecimal totalAmount;
    private Integer activeCount;
    private BigDecimal averageRate;
    private BigDecimal totalEarned;
    private Currency currency;
}
