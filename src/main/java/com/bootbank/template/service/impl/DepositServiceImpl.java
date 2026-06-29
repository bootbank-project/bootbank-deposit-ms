package com.bootbank.template.service.impl;

import com.bootbank.template.dto.DepositResponseDto;
import com.bootbank.template.entity.DepositEntity;
import com.bootbank.template.exception.BadRequestException;
import com.bootbank.template.exception.DepositNotFoundException;
import com.bootbank.template.mapper.DepositMapper;
import com.bootbank.template.repository.DepositRepository;
import com.bootbank.template.service.DepositService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DepositServiceImpl implements DepositService {

    private final DepositRepository depositRepository;
    private final DepositMapper depositMapper;

    @Override
    public List<DepositResponseDto> getDepositsByCif(String cif) {
        if (cif == null || cif.isBlank()) {
            throw new BadRequestException("CIF must not be empty");
        }

        List<DepositEntity> deposits = depositRepository.findByCif(cif);

        if (deposits.isEmpty()) {
            throw new DepositNotFoundException("No deposits found for cif: " + cif);
        }

        return deposits.stream()
                .map(depositMapper::toDto)
                .toList();
    }

    @Override
    public DepositResponseDto getDepositById(Long id) {
        if (id == null || id <= 0) {
            throw new BadRequestException("Deposit id must be greater than zero");
        }

        DepositEntity deposit = depositRepository.findById(id)
                .orElseThrow(() -> new DepositNotFoundException("Deposit not found with id: " + id));

        return depositMapper.toDto(deposit);
    }
}