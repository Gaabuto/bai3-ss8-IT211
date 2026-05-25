package spring_boot.session08bai3.model.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RefundDto {
    @Pattern(regexp = "^TXN[0-9]+$",
            message = "Invalid transaction code")
    private String transactionCode;

    @NotNull
    private Double amount;
}
