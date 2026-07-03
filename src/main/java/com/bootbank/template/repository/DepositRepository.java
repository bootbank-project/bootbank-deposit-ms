package com.bootbank.template.repository;

import com.bootbank.template.dto.DepositDashboardAggregate;
import com.bootbank.template.entity.DepositEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;


import java.util.List;

public interface DepositRepository extends JpaRepository<DepositEntity, Long> {

    List<DepositEntity> findByCif(String cif);

    @Query("""
            SELECT
                COALESCE(SUM(d.amount), 0)   AS totalAmount,
                COUNT(d)                     AS activeCount,
                COALESCE(AVG(d.rate), 0)     AS averageRate,
                COALESCE(SUM(d.earned), 0)   AS totalEarned
            FROM Deposit d
            WHERE d.cif = :cif
              AND d.status = 'active'
            """)
    DepositDashboardAggregate aggregateActiveByCif(@Param("cif") String cif);

    /**
     * Picks a representative currency for the summary card. In practice a
     * customer's active deposits are expected to share one primary currency;
     * if several exist, the first one found is used and the caller falls
     * back to a default when none exist at all.
     */
    @Query("""
            SELECT d.currency
            FROM Deposit d
            WHERE d.cif = :cif
              AND d.status = 'active'
            ORDER BY d.id ASC
            LIMIT 1
            """)
    List<String> findActiveCurrencySample(@Param("cif") String cif);
}