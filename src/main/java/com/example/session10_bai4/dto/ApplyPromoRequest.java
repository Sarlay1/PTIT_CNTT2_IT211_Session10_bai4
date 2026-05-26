package com.example.session10_bai4.dto;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class ApplyPromoRequest {

    @NotNull
    private Long orderId;

    @NotBlank
    private String promoCode;
}