package com.example.demo.service.impl;

import com.example.demo.dto.StripeChargeDto;
import com.example.demo.dto.StripeTokenDto;
import com.stripe.Stripe;
import com.stripe.exception.StripeException;
import com.stripe.model.Charge;
import com.stripe.model.Token;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class StripePaymentService {
    @Value("${stripe.secret-key}")
    private String stripeApiKey;

    @PostConstruct
    public void init() {
        Stripe.apiKey = stripeApiKey;
    }

    public StripeTokenDto createCardToken(StripeTokenDto model) {
        try {
            if (model.getCardNumber() == null || model.getCardNumber().trim().isEmpty()) {
                model.setSuccess(false);
                model.setMessage("Card number is required");
                return model;
            }
            String cleanCardNumber = model.getCardNumber().replaceAll("\\s+", "");

            Map<String, Object> card = new HashMap<>();
            card.put("number", model.getCardNumber());
            card.put("exp_month", Integer.parseInt(model.getExpMonth()));
            card.put("exp_year", Integer.parseInt(model.getExpYear()));
            card.put("cvc", model.getCvc());
            card.put("name", model.getUserName());

            Map<String, Object> params = new HashMap<>();
            params.put("card", card);

            Token token = Token.create(params);

            if (token != null && token.getId() != null) {
                model.setSuccess(true);
                model.setToken(token.getId());
                model.setMessage("Token created successfully");
            }
            return model;
        } catch (NumberFormatException e) {
            model.setSuccess(false);
            model.setMessage("Invalid expiration date format");
            return model;
        } catch (StripeException e) {
            model.setSuccess(false);
            model.setMessage("Token creation failed: " + e.getMessage());
            return model;
        }

    }

    public StripeChargeDto charge(StripeChargeDto chargeRequest) {
        try {
            chargeRequest.setSuccess(false);

            if (chargeRequest.getStripeToken() == null) {
                chargeRequest.setMessage("Stripe token is required");
                return chargeRequest;
            }

            if (chargeRequest.getAmount() == null || chargeRequest.getAmount() <= 0) {
                chargeRequest.setMessage("Invalid amount");
                return chargeRequest;
            }

            Map<String, Object> chargeParams = new HashMap<>();
            chargeParams.put("amount", (long) (chargeRequest.getAmount() * 100));
            chargeParams.put("currency", chargeRequest.getCurrency() != null ? chargeRequest.getCurrency() : "RUB");
            chargeParams.put("description", chargeRequest.getDescription() != null ?
                    chargeRequest.getDescription() : "Payment for " + chargeRequest.getUsername());
            chargeParams.put("source", chargeRequest.getStripeToken());
            Map<String, Object> metaData = new HashMap<>();
            metaData.put("id", chargeRequest.getChargeId());
            metaData.putAll(chargeRequest.getAdditionalInfo());
            chargeParams.put("metadata", metaData);
            Charge charge = Charge.create(chargeParams);
            chargeRequest.setMessage(charge.getOutcome().getSellerMessage());

            if (charge.getPaid()) {
                chargeRequest.setChargeId(charge.getId());
                chargeRequest.setSuccess(true);
            }
            return chargeRequest;
        } catch (StripeException e) {
            throw new RuntimeException(e.getMessage());
        }

    }
}
