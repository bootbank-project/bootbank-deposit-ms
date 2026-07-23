package com.bootbank.deposit.dto;
import java.math.BigDecimal;

public interface DepositDashboardAggregateDto {
    BigDecimal getTotalAmount();

    Long getActiveCount();

    BigDecimal getAverageRate();

    BigDecimal getTotalEarned();
}
