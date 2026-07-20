package com.bootbank.deposit.dto;

import com.bootbank.deposit.enums.Currency;
import com.bootbank.deposit.enums.DepositType;
import com.bootbank.deposit.enums.PaymentMethod;
import jakarta.validation.constraints.*;
import lombok.*;

import java.math.BigDecimal;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class CreateDepositRequestDto {

    @NotBlank(message = "CIF kodu boş ola bilməz")
    @Pattern(regexp = "^C\\d{6}$", message = "CIF kodu 'C' hərfi ilə başlamalı və ardınca tam olaraq 6 rəqəm gəlməlidir")
    private String cif;

    @NotNull(message = "Depozitin növü mütləq qeyd olunmalıdır")
    private DepositType type;

    @NotNull(message = "Valyuta mütləq qeyd olunmalıdır")
    private Currency currency;

    @NotNull(message = "Məbləğ boş ola bilməz")
    @Positive(message = "Məbləğ mütləq sıfırdan böyük olmalıdır")
    private BigDecimal amount;

    @NotNull(message = "Müddət boş ola bilməz")
    @Min(value = 1, message = "Müddət ən azı 1 ay olmalıdır")
    private Integer durationInMonths;

    @NotNull(message = "Faiz dərəcəsi boş ola bilməz")
    @Positive(message = "Faiz dərəcəsi mütləq sıfırdan böyük olmalıdır")
    private BigDecimal rate;

    @NotNull(message = "Ödəniş metodu mütləq qeyd olunmalıdır")
    private PaymentMethod paymentMethod;






}
