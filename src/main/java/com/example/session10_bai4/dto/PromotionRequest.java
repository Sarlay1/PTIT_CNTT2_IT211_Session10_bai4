package com.example.session10_bai4.dto;


import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class PromotionRequest {

    @NotBlank
    private String code;

    @Min(1)
    @Max(100)
    private Integer discountPercent;

    private Boolean isActive;
}