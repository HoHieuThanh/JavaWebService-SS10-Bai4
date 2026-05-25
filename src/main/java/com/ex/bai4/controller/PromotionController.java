package com.ex.bai4.controller;


import com.ex.bai4.model.dto.ApplyPromoRequest;
import com.ex.bai4.model.dto.PromotionRequest;
import com.ex.bai4.service.PromotionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/promo")
@RequiredArgsConstructor
public class PromotionController {

    private final PromotionService promotionService;

    @PostMapping
    public Object createPromotion(
            @Valid @RequestBody PromotionRequest request) {

        return promotionService.createPromotion(request);
    }

    @PostMapping("/apply")
    public Object applyPromotion(
            @Valid @RequestBody ApplyPromoRequest request) {

        return promotionService.applyPromotion(request);
    }
}
