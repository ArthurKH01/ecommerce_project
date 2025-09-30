package com.example.demo.dto;

import lombok.Data;

import java.util.HashMap;
import java.util.Map;

@Data
public class StripeChargeDto {
    private String stripeToken;
    private String username;
    private Double amount;
    private String currency = "RUB";
    private String description;
    private boolean success;
    private String message;
    private String chargeId;
    private Long orderId;
    Map<String, Object> additionalInfo = new HashMap<>();
}
