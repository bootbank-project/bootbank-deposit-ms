package com.bootbank.deposit.service;

import com.bootbank.deposit.dto.DepositDto;
import com.bootbank.deposit.dto.DepositResponseDto;

import java.util.List;

public interface DepositService {
    DepositResponseDto getDepositsByCif(String cif);

}
