package com.bootbank.deposit.repository;

import com.bootbank.deposit.entity.DepositEntity;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.bootbank.deposit.dto.DepositDashboardAggregateDto;
import com.bootbank.deposit.enums.Currency;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface DepositRepository extends JpaRepository<DepositEntity, Long> {

    List<DepositEntity> findByCif(String cif);
    @Query("""
            SELECT
                COALESCE(SUM(d.amount), 0)   AS totalAmount,
                COUNT(d)                     AS activeCount,
                COALESCE(AVG(d.rate), 0)     AS averageRate,
                COALESCE(SUM(d.earned), 0)   AS totalEarned
            FROM DepositEntity d
            WHERE d.cif = :cif
              AND d.status = com.bootbank.deposit.enums.DepositStatus.ACTIVE
            """)
    DepositDashboardAggregateDto aggregateActiveByCif(@Param("cif") String cif);
    @Query("""
            SELECT d.currency
            FROM DepositEntity d
            WHERE d.cif = :cif
              AND d.status = com.bootbank.deposit.enums.DepositStatus.ACTIVE
            ORDER BY d.id ASC
            LIMIT 1
            """)
    List<Currency> findActiveCurrencySample(@Param("cif") String cif);
}