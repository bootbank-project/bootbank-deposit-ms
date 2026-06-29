package com.bootbank.template.mapper;

import com.bootbank.template.dto.DepositResponseDto;
import com.bootbank.template.entity.DepositEntity;
import org.springframework.stereotype.Component;

@Component
public class DepositMapper {

    public DepositResponseDto toDto(DepositEntity entity) {
        return DepositResponseDto.builder()
                .id(entity.getId())
                .cif(entity.getCif())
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