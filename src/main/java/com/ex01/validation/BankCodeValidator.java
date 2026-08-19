package com.ex01.validation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import java.util.Set;

public class BankCodeValidator implements ConstraintValidator<SupportedBankCode, String> {
    
    // Danh sách các mã ngân hàng được hệ thống RikkeiPay hỗ trợ
    private static final Set<String> SUPPORTED_BANKS = Set.of(
        "VCB",  // Vietcombank
        "TCB",  // Techcombank
        "MB",   // MBBank
        "BIDV", // BIDV
        "CTG",  // VietinBank
        "ACB"   // ACB
    );

    @Override
    public boolean isValid(String value, ConstraintValidatorContext context) {
        if (value == null || value.trim().isEmpty()) {
            // Để @NotBlank xử lý việc rỗng/null, tránh trùng lặp thông báo lỗi
            return true;
        }
        return SUPPORTED_BANKS.contains(value.trim().toUpperCase());
    }
}
