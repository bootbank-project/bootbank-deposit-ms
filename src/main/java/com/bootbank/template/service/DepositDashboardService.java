package com.bootbank.template.service;

import com.bootbank.template.dto.DepositDashboardSummaryResponse;

public interface DepositDashboardService {

    DepositDashboardSummaryResponse getSummary(String cif);
}
