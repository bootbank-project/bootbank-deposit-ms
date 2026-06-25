package com.bootbank.deposit.service;

import com.bootbank.deposit.dto.DepositDto;
import com.bootbank.deposit.entity.DepositEntity;
import com.bootbank.deposit.exception.DepositNotFoundException;
import com.bootbank.deposit.mapper.DepositMap;
import com.bootbank.deposit.repository.DepositRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DepositServiceImpl implements DepositService{
    private final DepositRepository depositRepository;
    private final DepositMap depositMap;


    @Override
    public List<DepositDto> getDepositsByCIF(String cif) {

        List<DepositEntity> deposits = depositRepository.findByCif(cif);
        if (deposits.isEmpty()) {
            throw new DepositNotFoundException("No deposits for CIF: " + cif);
        }
        return deposits.stream()
                .map(depositMap::toMap)
                .toList();
    }
}
