package com.ex.bai4.model.dto;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class ApplyPromoRequest {

    @NotNull(message = "orderId không được null")
    private Long orderId;

    @NotBlank(message = "promoCode không được để trống")
    private String promoCode;
}