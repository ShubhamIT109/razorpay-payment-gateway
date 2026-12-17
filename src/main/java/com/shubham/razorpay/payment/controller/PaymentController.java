package com.shubham.razorpay.payment.controller;

import com.shubham.razorpay.merchant.security.MerchantContext;
import com.shubham.razorpay.payment.dto.request.PaymentInitRequest;
import com.shubham.razorpay.payment.dto.response.PaymentResponse;
import com.shubham.razorpay.payment.service.PaymentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RequestMapping("v1/payments")
@RestController
@RequiredArgsConstructor
public class PaymentController {
    private final MerchantContext merchantContext;

    private final PaymentService paymentService;

    @PostMapping
    public ResponseEntity<PaymentResponse> initiate(@Valid @RequestBody PaymentInitRequest request){
        UUID merchantId = merchantContext.getMerchantId();
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(paymentService.intiate(merchantId,request));
    }

    @PostMapping("/{paymentId}/capture")
    public ResponseEntity<PaymentResponse> capture(@PathVariable UUID paymentId){
        UUID merchantId = merchantContext.getMerchantId();
        return ResponseEntity.ok(paymentService.capture(merchantId,paymentId));
    }
}
