package com.bootbank.deposit.service.impl;

import com.bootbank.deposit.dto.CreateDepositRequestDto;
import com.bootbank.deposit.dto.DepositDto;
import com.bootbank.deposit.dto.DepositResponseDto;
import com.bootbank.deposit.entity.DepositEntity;
import com.bootbank.deposit.exception.RecordNotFoundException;
import com.bootbank.deposit.mapper.DepositMap;
import com.bootbank.deposit.repository.DepositRepository;
import com.bootbank.deposit.service.DepositService;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.bootbank.deposit.client.CustomerServiceClient;
import com.bootbank.deposit.dto.DepositDashboardAggregateDto;
import com.bootbank.deposit.dto.DepositDashboardSummaryDto;
import com.bootbank.deposit.enums.Currency;
import java.math.BigDecimal;
import java.math.RoundingMode;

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
    public DepositDto getDepositById(Long id) {
        DepositEntity deposit = depositRepository.findById(id)
                .orElseThrow(() -> new RecordNotFoundException("Deposit not found with id: " + id));

        return depositMap.toMap(deposit);
    }


    @Override
    public DepositDto createDeposit(CreateDepositRequestDto requestDto) {
        DepositEntity depositEntity = depositMap.toEntity(requestDto);
        DepositEntity savedEntity = depositRepository.save(depositEntity);
        return depositMap.toMap(savedEntity);
    }
    private final CustomerServiceClient customerServiceClient;
    private static final Currency DEFAULT_CURRENCY = Currency.AZN;

    @Override
    public DepositDashboardSummaryDto getDashboardSummary(String cif) {
        DepositDashboardAggregateDto  aggregate = depositRepository.aggregateActiveByCif(cif);

        boolean hasActiveDeposits = aggregate != null
                && aggregate.getActiveCount() != null
                && aggregate.getActiveCount() > 0;

        if (!hasActiveDeposits && !customerServiceClient.customerExists(cif)) {
            throw new RecordNotFoundException("CIF koduna sahib müştəri sistemdə mövcud deyil: " + cif);
        }

        if (!hasActiveDeposits) {
            return DepositDashboardSummaryDto.builder()
                    .totalAmount(zero())
                    .activeCount(0)
                    .averageRate(zero())
                    .totalEarned(zero())
                    .currency(DEFAULT_CURRENCY)
                    .build();
        }

        List<Currency> currencySample = depositRepository.findActiveCurrencySample(cif);
        Currency currency = currencySample.isEmpty() ? DEFAULT_CURRENCY : currencySample.get(0);

        return DepositDashboardSummaryDto.builder()
                .totalAmount(scale(aggregate.getTotalAmount()))
                .activeCount(aggregate.getActiveCount().intValue())
                .averageRate(scale(aggregate.getAverageRate()))
                .totalEarned(scale(aggregate.getTotalEarned()))
                .currency(currency)
                .build();
    }

    private BigDecimal zero() {
        return BigDecimal.ZERO.setScale(2, RoundingMode.HALF_UP);
    }

    private BigDecimal scale(BigDecimal value) {
        return (value == null ? BigDecimal.ZERO : value).setScale(2, RoundingMode.HALF_UP);
    }
}