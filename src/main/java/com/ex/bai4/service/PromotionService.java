package com.ex.bai4.service;

import com.ex.bai4.model.dto.ApplyPromoRequest;
import com.ex.bai4.model.dto.PromotionRequest;
import com.ex.bai4.model.entity.Order;
import com.ex.bai4.model.entity.Promotion;

public interface PromotionService {

    Promotion createPromotion(PromotionRequest request);

    Order applyPromotion(ApplyPromoRequest request);
}
