package com.shubham.razorpay.vault.service;

import com.shubham.razorpay.common.entity.Money;
import com.shubham.razorpay.payment.processor.dto.PaymentProcessorResponse;
import com.shubham.razorpay.vault.dto.request.TokenizeRequest;
import com.shubham.razorpay.vault.dto.response.TokenizeResponse;

import java.util.Map;
import java.util.UUID;

public interface VaultService {

    TokenizeResponse tokenize(TokenizeRequest request, UUID merchantId);

    PaymentProcessorResponse charge(UUID paymentId,String token, Money amount, Map<String, Object> methodDetails);
}
