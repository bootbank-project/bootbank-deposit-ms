package com.bootbank.deposit.service.impl;

import com.bootbank.deposit.dto.CreateDepositRequestDto;
import com.bootbank.deposit.dto.DepositDto;
import com.bootbank.deposit.dto.DepositResponseDto;
import com.bootbank.deposit.entity.DepositEntity;
import com.bootbank.deposit.exception.RecordNotFoundException;
import com.bootbank.deposit.mapper.DepositMap;
import com.bootbank.deposit.repository.DepositRepository;
import com.bootbank.deposit.service.DepositService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DepositServiceImpl implements DepositService {
    private final DepositRepository depositRepository;
    private final DepositMap depositMap;


    @Override
    public DepositResponseDto getDepositsByCif(String cif) {

        List<DepositEntity> deposits = depositRepository.findByCif(cif);
        if (deposits.isEmpty()) {
            throw new RecordNotFoundException("No deposits for CIF: " + cif);
        }
        List<DepositDto> depositDtos = deposits.stream()
                .map(depositMap::toMap)
                .toList();

        return DepositResponseDto.builder()
                .deposits(depositDtos)
                .count((long) depositDtos.size())
                .build();
    }

    @Override
    public DepositDto createDeposit(CreateDepositRequestDto requestDto) {
        boolean customerExists = depositRepository.existsByCif(requestDto.getCif());
        if (!customerExists) {
            throw new RecordNotFoundException("CIF koduna əsasən müştəri tapılmadı: " + requestDto.getCif());
        }
        DepositEntity depositEntity = depositMap.toEntity(requestDto);
        DepositEntity savedEntity = depositRepository.save(depositEntity);
        return depositMap.toMap(savedEntity);
    }
}
