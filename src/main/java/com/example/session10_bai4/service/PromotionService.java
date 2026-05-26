package com.example.session10_bai4.service;

import com.example.session10_bai4.dto.*;
import com.example.session10_bai4.entity.*;
import com.example.session10_bai4.exception.BusinessException;
import com.example.session10_bai4.repository.*;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class PromotionService {

    private final PromotionRepository promotionRepository;
    private final OrderRepository orderRepository;

    public Promotion createPromo(
            PromotionRequest request
    ) {

        Promotion promotion = new Promotion();

        promotion.setCode(request.getCode());
        promotion.setDiscountPercent(
                request.getDiscountPercent()
        );
        promotion.setIsActive(request.getIsActive());

        log.info(
                "Tạo promotion {}",
                request.getCode()
        );

        return promotionRepository.save(promotion);
    }

    public Order applyPromo(
            ApplyPromoRequest request
    ) {

        // TEST WARN

        if (request.getPromoCode()
                .equals("EXPIRED")) {

            throw new BusinessException(
                    "Mã giảm giá đã hết hạn"
            );
        }

        // TEST ERROR

        if (request.getPromoCode()
                .equals("CRASH")) {

            throw new NullPointerException(
                    "Lỗi hệ thống giả lập"
            );
        }

        Promotion promotion = promotionRepository
                .findByCode(request.getPromoCode())
                .orElseThrow(() ->
                        new BusinessException(
                                "Mã không tồn tại"
                        )
                );

        if (!promotion.getIsActive()) {

            throw new BusinessException(
                    "Mã đã bị vô hiệu hóa"
            );
        }

        Order order = orderRepository
                .findById(request.getOrderId())
                .orElseThrow(() ->
                        new BusinessException(
                                "Không tìm thấy order"
                        )
                );

        double discount =
                order.getTotalAmount()
                        * promotion.getDiscountPercent()
                        / 100;

        order.setDiscountAmount(discount);

        order.setFinalAmount(
                order.getTotalAmount() - discount
        );

        log.info(
                "Apply promo {} thành công",
                request.getPromoCode()
        );

        return orderRepository.save(order);
    }
}