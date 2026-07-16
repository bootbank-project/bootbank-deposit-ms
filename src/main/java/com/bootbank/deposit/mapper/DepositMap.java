package com.bootbank.deposit.mapper;

import com.bootbank.deposit.dto.DepositDto;
import com.bootbank.deposit.entity.DepositEntity;
import org.springframework.stereotype.Component;

@Component
public class DepositMap {
    public DepositDto toMap(DepositEntity entity){
        return DepositDto.builder()
                .id(entity.getId())
                .name(entity.getName())
                .amount(entity.getAmount())
                .rate(entity.getRate())
                .currency(entity.getCurrency())
                .startDate(entity.getStartDate())
                .endDate(entity.getEndDate())
                .status(entity.getStatus())
                .type(entity.getType())
                .earned(entity.getEarned())
                .paymentMethod(entity.getPaymentMethod())
                .build();
    }
}
