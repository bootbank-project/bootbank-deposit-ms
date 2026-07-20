package com.bootbank.deposit.repository;

import com.bootbank.deposit.entity.DepositEntity;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DepositRepository extends JpaRepository<DepositEntity, Long> {

    List<DepositEntity> findByCif(String cif);
}