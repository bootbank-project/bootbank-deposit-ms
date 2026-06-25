package com.bootbank.deposit.controller;

import com.bootbank.deposit.dto.DepositDto;
import com.bootbank.deposit.service.DepositService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/deposits")
@Validated
public class DepositController {
    private final DepositService depositService;

    @Operation(
            summary = "Get deposists by customer cif",
            description = "Returns all deposits for the given customer CIF."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Deposits retrieved successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid CIF"),
            @ApiResponse(responseCode = "404", description = "No deposits found")
    })
    @GetMapping
    public List<DepositDto> getDepositsBycif(
            @RequestParam
            @NotBlank(message = "CIF must not be blank")
            @Pattern(regexp = "^C\\d{6}$", message = "Invalid CIF format")
            String cif)

    {
        return depositService.getDepositsByCIF(cif);
    }
}
