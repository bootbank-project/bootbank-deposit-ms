package com.bootbank.deposit.service;

import com.bootbank.deposit.dto.CreateDepositRequestDto;
import com.bootbank.deposit.dto.DepositDto;
import com.bootbank.deposit.dto.DepositResponseDto;
import com.bootbank.deposit.dto.DepositDashboardSummaryDto;

public interface DepositService {

    DepositResponseDto getDepositsByCif(String cif);

    DepositDto getDepositById(Long id);

    DepositDto createDeposit(CreateDepositRequestDto requestDto);

    DepositDashboardSummaryDto getDashboardSummary(String cif);

}