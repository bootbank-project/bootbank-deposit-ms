package com.bootbank.deposit.controller;

import com.bootbank.deposit.dto.DepositResponseDto;
import com.bootbank.deposit.service.DepositService;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/deposits")
@Validated
public class DepositController {
    private final DepositService depositService;

    @Operation(description = "Returns all deposits for the given customer CIF")
    @GetMapping
    public ResponseEntity<DepositResponseDto> getDepositsByCif(
            @RequestHeader("cif")
            @NotBlank(message = "CIF must not be blank")
            @Pattern(regexp = "^C\\d{6}$", message = "Invalid CIF format")
            String cif) {
        return ResponseEntity.ok(depositService.getDepositsByCif(cif));
    }
}
