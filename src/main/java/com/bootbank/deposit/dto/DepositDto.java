package com.bootbank.deposit.dto;

import com.bootbank.deposit.enums.Currency;
import com.bootbank.deposit.enums.DepositStatus;
import com.bootbank.deposit.enums.DepositType;
import com.bootbank.deposit.enums.PaymentMethod;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class DepositDto {
    private Long id;
    private String name;
    private BigDecimal amount;
    private BigDecimal rate;
    private Currency currency;
    private LocalDate startDate;
    private LocalDate endDate;
    private DepositStatus status;
    private DepositType type;
    private BigDecimal earned;
    private PaymentMethod paymentMethod;
}
