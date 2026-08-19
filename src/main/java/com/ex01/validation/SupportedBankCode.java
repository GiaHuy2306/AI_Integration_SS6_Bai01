package com.ex01.validation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import java.lang.annotation.*;

@Documented
@Constraint(validatedBy = BankCodeValidator.class)
@Target({ ElementType.FIELD, ElementType.PARAMETER })
@Retention(RetentionPolicy.RUNTIME)
public @interface SupportedBankCode {
    String message() default "Mã ngân hàng không hợp lệ hoặc không được hỗ trợ bởi hệ thống.";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}
