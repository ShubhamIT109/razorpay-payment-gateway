package com.shubham.razorpay.vault.validation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.Documented;
import java.lang.annotation.Repeatable;
import java.lang.annotation.Retention;
import java.lang.annotation.Target;

import static java.lang.annotation.ElementType.*;
import static java.lang.annotation.ElementType.CONSTRUCTOR;
import static java.lang.annotation.ElementType.PARAMETER;
import static java.lang.annotation.ElementType.TYPE_USE;
import static java.lang.annotation.RetentionPolicy.RUNTIME;

@Target({ FIELD,PARAMETER })
@Retention(RUNTIME)
@Documented
@Constraint(validatedBy = { })

public @interface ExpiryYear {
    String message() default "{Expiry Year Cannot be in Past}";

    Class<?>[] groups() default { };

    Class<? extends Payload>[] payload() default { };

}
