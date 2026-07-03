package com.bootbank.template.controller;


import com.bootbank.template.dto.DepositDashboardSummaryResponse;
import com.bootbank.template.exception.ErrorResponse;
import com.bootbank.template.service.DepositDashboardService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/deposits")
@Tag(name = "Deposits", description = "Müştəri depozit hesabları üzrə əməliyyatlar")
public class DepositDashboardController {

    private final DepositDashboardService depositDashboardService;

    public DepositDashboardController(DepositDashboardService depositDashboardService) {
        this.depositDashboardService = depositDashboardService;
    }

    @Operation(
            summary = "Depozit Dashboard Məlumatları",
            description = "Müştərinin CIF-i əsasında aktiv depozitlər üzrə ümumiləşdirilmiş "
                    + "statistik məlumatları (toplam məbləğ, aktiv say, orta faiz, qazanılmış gəlir) qaytarır."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "OK",
                    content = @Content(schema = @Schema(implementation = DepositDashboardSummaryResponse.class))),
            @ApiResponse(responseCode = "400", description = "cif parametri göndərilmədikdə və ya boş olduqda",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))),
            @ApiResponse(responseCode = "404", description = "CIF koduna sahib müştəri sistemdə mövcud olmadıqda",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))),
            @ApiResponse(responseCode = "500", description = "Server tərəfində gözlənilməz xəta",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    })
    @GetMapping("/dashboard/summary")
    public ResponseEntity<DepositDashboardSummaryResponse> getDashboardSummary(
            @Parameter(description = "Müştərinin bank sistemindəki unikal profili", example = "C123456", required = true)
            @RequestParam("cif") String cif) {

        DepositDashboardSummaryResponse response = depositDashboardService.getSummary(cif);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }
}
