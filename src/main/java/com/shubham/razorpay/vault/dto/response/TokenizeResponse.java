package com.shubham.razorpay.vault.dto.response;

import com.shubham.razorpay.common.enums.CardBrand;

public record TokenizeResponse (
    String token,
    String lastFour,
    CardBrand brand,
    Integer expiryMonth,
    Integer expiryYear
    ){}

