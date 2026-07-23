package com.bootbank.deposit.controller;

import com.bootbank.deposit.dto.CreateDepositRequestDto;
import com.bootbank.deposit.dto.DepositDto;
import com.bootbank.deposit.dto.DepositResponseDto;
import com.bootbank.deposit.service.DepositService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import com.bootbank.deposit.dto.DepositDashboardSummaryDto;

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

    @Operation(description = "Returns aggregated dashboard summary (total amount, "
            + "active count, average rate, total earned) for the customer's active deposits")
    @GetMapping("/dashboard/summary")
    public ResponseEntity<DepositDashboardSummaryDto> getDashboardSummary(
            @RequestParam("cif")
            @NotBlank(message = "CIF boş olmamalıdır.")
            @Pattern(regexp = "^C\\d{6}$", message = "CIF formatı uyğun deyil.")
            String cif) {
        return ResponseEntity.ok(depositService.getDashboardSummary(cif));
    }

    @Operation(description = "Returns deposit details by deposit ID")
    @GetMapping("/{id}")
    public ResponseEntity<DepositDto> getDepositById(@PathVariable Long id) {
        return ResponseEntity.ok(depositService.getDepositById(id));
    }
    @Operation(description = "Yeni depozit açılması")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Yeni resurs uğurla yaradıldı."),
            @ApiResponse(responseCode = "400", description = "Sorğuda validasiya xətası var."),
            @ApiResponse(responseCode = "500", description = "Daxili server xətası.")
    })
    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping
    public DepositDto createDeposit(@Valid @RequestBody CreateDepositRequestDto requestDto) {
        return depositService.createDeposit(requestDto);
    }

}