package com.bootbank.template.service;

import com.bootbank.template.dto.DepositResponseDto;

import java.util.List;

public interface DepositService {

    List<DepositResponseDto> getDepositsByCif(String cif);

    DepositResponseDto getDepositById(Long id);
}