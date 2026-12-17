package com.shubham.razorpay.vault.controller;

import com.shubham.razorpay.merchant.security.MerchantContext;
import com.shubham.razorpay.vault.dto.request.TokenizeRequest;
import com.shubham.razorpay.vault.dto.response.TokenizeResponse;
import com.shubham.razorpay.vault.service.VaultService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
@RequiredArgsConstructor
@RequestMapping("/v1/vault")

public class VaultController {

    private final MerchantContext merchantContext;

    private final VaultService vaultService;


    @PostMapping("/tokenize")
    public ResponseEntity<TokenizeResponse> tokenize(@Valid @RequestBody TokenizeRequest request){
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(vaultService.tokenize(request,merchantContext.getMerchantId()));

    }
}
