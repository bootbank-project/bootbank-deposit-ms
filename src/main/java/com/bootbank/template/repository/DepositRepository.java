package com.bootbank.template.repository;

import com.bootbank.template.entity.DepositEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface DepositRepository extends JpaRepository<DepositEntity, Long> {

    List<DepositEntity> findByCif(String cif);
}