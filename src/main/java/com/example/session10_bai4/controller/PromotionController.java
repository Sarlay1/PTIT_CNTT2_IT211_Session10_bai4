package com.example.session10_bai4.controller;

import com.example.session10_bai4.dto.*;
import com.example.session10_bai4.entity.*;
import com.example.session10_bai4.service.PromotionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/promo")
@RequiredArgsConstructor
public class PromotionController {

    private final PromotionService promotionService;

    @PostMapping
    public Promotion createPromo(
            @Valid
            @RequestBody
            PromotionRequest request
    ) {

        return promotionService.createPromo(
                request
        );
    }

    @PostMapping("/apply")
    public Order applyPromo(
            @Valid
            @RequestBody
            ApplyPromoRequest request
    ) {

        return promotionService.applyPromo(
                request
        );
    }
}