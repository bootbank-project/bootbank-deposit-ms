package com.bootbank.template.controller;

import com.bootbank.template.dto.DepositResponseDto;
import com.bootbank.template.service.DepositService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@Tag(name = "Deposits", description = "Deposit management APIs")
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/deposits")
public class DepositController {

    private final DepositService depositService;

    @Operation(summary = "Get deposits by CIF", description = "Returns all deposits for the given customer CIF")
    @GetMapping
    public ResponseEntity<List<DepositResponseDto>> getDepositsByCif(@RequestParam String cif) {
        return ResponseEntity.ok(depositService.getDepositsByCif(cif));
    }

    @Operation(summary = "Get deposit by ID", description = "Returns deposit details by deposit ID")
    @GetMapping("/{id}")
    public ResponseEntity<DepositResponseDto> getDepositById(@PathVariable Long id) {
        return ResponseEntity.ok(depositService.getDepositById(id));
    }
}