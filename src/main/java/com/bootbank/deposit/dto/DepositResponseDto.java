package com.bootbank.deposit.dto;

import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class DepositResponseDto {
    private List<DepositDto> deposits;
    private Long count;
}
