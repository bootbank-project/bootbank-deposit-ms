package com.bootbank.template.service.impl;

import com.bootbank.template.client.CustomerServiceClient;
import com.bootbank.template.dto.DepositDashboardAggregate;
import com.bootbank.template.dto.DepositDashboardSummaryResponse;
import com.bootbank.template.exception.CustomerNotFoundException;
import com.bootbank.template.exception.InvalidRequestException;
import com.bootbank.template.repository.DepositRepository;
import com.bootbank.template.service.DepositDashboardService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

@Service
public class DepositDashboardServiceImpl implements DepositDashboardService {

    private static final String DEFAULT_CURRENCY = "AZN";

    private final DepositRepository depositRepository;
    private final CustomerServiceClient customerServiceClient;

    public DepositDashboardServiceImpl(DepositRepository depositRepository,
                                       CustomerServiceClient customerServiceClient) {
        this.depositRepository = depositRepository;
        this.customerServiceClient = customerServiceClient;
    }

    @Override
    @Transactional(readOnly = true)
    public DepositDashboardSummaryResponse getSummary(String cif) {
        if (!StringUtils.hasText(cif)) {
            throw new InvalidRequestException("cif parametri sorğuda göndərilməlidir və boş ola bilməz.");
        }

        DepositDashboardAggregate aggregate = depositRepository.aggregateActiveByCif(cif);

        boolean hasActiveDeposits = aggregate != null
                && aggregate.getActiveCount() != null
                && aggregate.getActiveCount() > 0;

        if (!hasActiveDeposits && !customerServiceClient.customerExists(cif)) {
            throw new CustomerNotFoundException(cif);
        }

        if (!hasActiveDeposits) {
            // Customer exists but currently has no active deposits: 200 OK, zeros.
            return DepositDashboardSummaryResponse.builder()
                    .totalAmount(zero())
                    .activeCount(0)
                    .averageRate(zero())
                    .totalEarned(zero())
                    .currency(DEFAULT_CURRENCY)
                    .build();
        }

        List<String> currencySample = depositRepository.findActiveCurrencySample(cif);
        String currency = currencySample.isEmpty() ? DEFAULT_CURRENCY : currencySample.get(0);

        return DepositDashboardSummaryResponse.builder()
                .totalAmount(scale(aggregate.getTotalAmount(), 2))
                .activeCount(aggregate.getActiveCount().intValue())
                .averageRate(scale(aggregate.getAverageRate(), 2))
                .totalEarned(scale(aggregate.getTotalEarned(), 2))
                .currency(currency)
                .build();
    }

    private BigDecimal zero() {
        return BigDecimal.ZERO.setScale(2, RoundingMode.HALF_UP);
    }

    private BigDecimal scale(BigDecimal value, int digits) {
        return (value == null ? BigDecimal.ZERO : value).setScale(digits, RoundingMode.HALF_UP);
    }
}
