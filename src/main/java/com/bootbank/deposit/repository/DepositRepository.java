package com.bootbank.deposit.repository;

import com.bootbank.deposit.entity.DepositEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface DepositRepository extends JpaRepository<DepositEntity,Long> {
    List<DepositEntity> findByCif(String cif);
    boolean existsByCif(String cif);

}
