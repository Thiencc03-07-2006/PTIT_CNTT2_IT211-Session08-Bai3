package com.btvn.bai3.model.dto;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

@Data
public class RefundRequest {

    @NotBlank(message = "Transaction code cannot be blank")
    @Pattern(regexp = "^TXN\\d+$", message = "Invalid transaction code format. Malicious characters detected!")
    private String transactionCode;

    @Min(value = 1, message = "Amount must be greater than 0")
    private Double amount;

}
