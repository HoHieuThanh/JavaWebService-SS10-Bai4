package com.ex.bai4.service.impl;

import com.ex.bai4.exception.BusinessException;
import com.ex.bai4.model.dto.ApplyPromoRequest;
import com.ex.bai4.model.dto.PromotionRequest;
import com.ex.bai4.model.entity.Order;
import com.ex.bai4.model.entity.Promotion;
import com.ex.bai4.repository.OrderRepository;
import com.ex.bai4.repository.PromotionRepository;
import com.ex.bai4.service.PromotionService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class PromotionServiceImpl implements PromotionService {

    private final PromotionRepository promotionRepository;
    private final OrderRepository orderRepository;

    @Override
    public Promotion createPromotion(PromotionRequest request) {

        Promotion promotion = Promotion.builder()
                .code(request.getCode())
                .discountPercent(request.getDiscountPercent())
                .isActive(request.getIsActive())
                .build();

        log.info("Tạo promotion: {}", request.getCode());

        return promotionRepository.save(promotion);
    }

    @Override
    public Order applyPromotion(ApplyPromoRequest request) {

        if ("EXPIRED".equals(request.getPromoCode())) {
            throw new BusinessException("Mã giảm giá đã hết hạn");
        }

        if ("CRASH".equals(request.getPromoCode())) {
            throw new NullPointerException("Giả lập lỗi hệ thống");
        }

        Promotion promotion = promotionRepository.findByCode(request.getPromoCode())
                .orElseThrow(() ->
                        new BusinessException("Mã giảm giá không tồn tại"));

        if (!promotion.getIsActive()) {
            throw new BusinessException("Mã giảm giá đã bị vô hiệu hóa");
        }

        Order order = orderRepository.findById(request.getOrderId())
                .orElseThrow(() ->
                        new BusinessException("Không tìm thấy đơn hàng"));

        double discountAmount =
                order.getTotalAmount() * promotion.getDiscountPercent() / 100;

        order.setDiscountAmount(discountAmount);
        order.setFinalAmount(order.getTotalAmount() - discountAmount);

        log.info("Áp dụng promotion {} cho order {} thành công",
                promotion.getCode(),
                order.getId());

        return orderRepository.save(order);
    }
}
