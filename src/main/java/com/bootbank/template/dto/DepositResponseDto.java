package com.bootbank.template.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DepositResponseDto {

    private Long id;
    private String cif;
    private String name;
    private BigDecimal amount;
    private BigDecimal rate;
    private String currency;
    private LocalDate startDate;
    private LocalDate endDate;
    private String status;
    private String type;
    private BigDecimal earned;
    private String paymentMethod;
}