package com.shubham.razorpay.merchant.service;

import com.shubham.razorpay.merchant.dto.request.LoginRequest;
import com.shubham.razorpay.merchant.dto.request.MerchantSignupRequest;
import com.shubham.razorpay.merchant.dto.response.LoginResponse;
import com.shubham.razorpay.merchant.dto.response.MerchantResponse;
import jakarta.validation.Valid;

public interface AuthService {
     MerchantResponse signup(MerchantSignupRequest request);

    LoginResponse login(LoginRequest request);
}
