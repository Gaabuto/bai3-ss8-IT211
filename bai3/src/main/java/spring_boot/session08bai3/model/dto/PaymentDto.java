package spring_boot.session08bai3.model.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PaymentDto {
    @NotNull(message = "Không được để trống")
    private Double amount;

    @NotBlank(message = "Không được để trống")
    private String currency;
}
