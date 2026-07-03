package com.bootbank.template.dto;

import java.math.BigDecimal;

public interface DepositDashboardAggregate {

    BigDecimal getTotalAmount();

    Long getActiveCount();

    BigDecimal getAverageRate();

    BigDecimal getTotalEarned();
}
