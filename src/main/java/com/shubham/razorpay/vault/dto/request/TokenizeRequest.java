package com.shubham.razorpay.vault.dto.request;

import com.shubham.razorpay.vault.validation.ExpiryYear;
import jakarta.validation.constraints.*;
import org.hibernate.validator.constraints.LuhnCheck;

import java.util.UUID;

public record TokenizeRequest (
    @NotBlank(message = "PAN is required")
    @LuhnCheck(message="Invalid card number")
    @Pattern(regexp = "^[0-9]{13,19}$]",message = "Invalid PAN length")
    String pan,

    @NotBlank(message = "CVV is required")
    @Pattern(regexp = "^[0-9]{3,4}$]",message = "Invalid CVV length")
    String cvv,

    @NotNull(message = "Expiry month is required")
    @Min(value=1,message = "Expiry must be between 1-12")
    @Max(value = 12,message = "Expiry must be between 1-12")
    Integer expiryMonth,

    @NotNull(message = "Expiry Year is required")
    @ExpiryYear
    Integer expiryYear,
    UUID customerID,
    String cardHolderName
){}
