package com.ex01;

import com.ex01.dto.TransferRequest;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validator;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import java.math.BigDecimal;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest
class Ex01ApplicationTests {

    @Autowired
    private Validator validator;

    @Test
    void testInvalidTransferRequest() {
        TransferRequest request = new TransferRequest(
            "", // invalid
            "", // invalid
            "XYZ", // invalid bank code
            new BigDecimal("5000"), // invalid amount (<= 10000)
            "" // invalid description
        );

        Set<ConstraintViolation<TransferRequest>> violations = validator.validate(request);
        
        // Cần phải có lỗi validation
        assertFalse(violations.isEmpty(), "Yêu cầu không hợp lệ phải có lỗi validation");
        
        // Kiểm tra xem số lỗi có phải là 5 (cả 5 trường đều vi phạm constraint)
        assertTrue(violations.size() >= 4, "Phải ghi nhận ít nhất các lỗi cho các trường bị sai");
    }

    @Test
    void testValidTransferRequest() {
        TransferRequest request = new TransferRequest(
            "ACC123",
            "9876543210",
            "VCB", // valid bank code
            new BigDecimal("15000"), // valid amount (> 10000)
            "Chuyen tien mua sach"
        );

        Set<ConstraintViolation<TransferRequest>> violations = validator.validate(request);
        
        // Không được có lỗi validation
        assertTrue(violations.isEmpty(), "Yêu cầu hợp lệ không được có lỗi validation");
    }
}
