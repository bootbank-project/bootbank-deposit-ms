package com.bootbank.deposit.mapper;

import com.bootbank.deposit.dto.CreateDepositRequestDto;
import com.bootbank.deposit.dto.DepositDto;
import com.bootbank.deposit.entity.DepositEntity;
import com.bootbank.deposit.enums.DepositStatus;
import com.bootbank.deposit.enums.DepositType;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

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

    public DepositEntity toEntity(CreateDepositRequestDto requestDto){
        LocalDate currentDate = LocalDate.now();

        return DepositEntity.builder()
                .cif(requestDto.getCif())
                .type(requestDto.getType())
                .currency(requestDto.getCurrency())
                .amount(requestDto.getAmount())
                .rate(requestDto.getRate())
                .paymentMethod(requestDto.getPaymentMethod())
                .status(DepositStatus.ACTIVE)
                .earned(BigDecimal.ZERO)
                .startDate(currentDate)
                .endDate(currentDate.plusMonths(requestDto.getDurationInMonths()))
                .createdAt(LocalDateTime.now())
                .name(getDepositNameByType(requestDto.getType()))
                .build();
    }

    private String getDepositNameByType(DepositType type) {
        if (type == null) {
            return "Naməlum Depozit";
        }
        return switch (type) {
            case TERM -> "Müddətli Depozit";
            case DEMAND -> "Tələbli Depozit";
            case SAVINGS -> "Yığım Depoziti";
            case CERTIFICATE -> "Depozit sertifikatı";
        };
    }


}
