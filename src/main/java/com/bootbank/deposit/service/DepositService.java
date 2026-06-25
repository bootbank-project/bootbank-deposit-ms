package com.bootbank.deposit.service;

import com.bootbank.deposit.dto.DepositDto;

import java.util.List;

public interface DepositService {
    List<DepositDto> getDepositsByCIF(String cif);

}
