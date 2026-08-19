package com.ex01;

import com.ex01.dto.TransferRequest;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validator;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import java.math.BigDecimal;
import java.util.Set;

@SpringBootApplication
public class Ex01Application {

    public static void main(String[] args) {
        SpringApplication.run(Ex01Application.class, args);
    }

    @Bean
    public CommandLineRunner demo(Validator validator) {
        return args -> {
            System.out.println("\n==================================================");
            System.out.println("   BẮT ĐẦU CHƯƠNG TRÌNH KHỞI CHẠY DEMO VALIDATION");
            System.out.println("==================================================");

            // 1. Tạo một yêu cầu chuyển khoản KHÔNG hợp lệ
            // - senderAccountId bị trống
            // - receiverAccountNumber bị trống
            // - bankCode không có trong danh sách hỗ trợ (ví dụ: XYZ)
            // - amount nhỏ hơn hoặc bằng 10,000 VND (ví dụ: 5,000 VND)
            // - description bị trống
            TransferRequest invalidRequest = new TransferRequest(
                "", // senderAccountId trống
                "", // receiverAccountNumber trống
                "XYZ", // bankCode không được hỗ trợ
                new BigDecimal("5000"), // amount <= 10000 VND
                "" // description trống
            );

            System.out.println("1. Mô phỏng gửi yêu cầu KHÔNG hợp lệ:");
            System.out.println("   Sender Account ID: \"" + invalidRequest.senderAccountId() + "\"");
            System.out.println("   Receiver Account:  \"" + invalidRequest.receiverAccountNumber() + "\"");
            System.out.println("   Bank Code:        \"" + invalidRequest.bankCode() + "\"");
            System.out.println("   Amount:           " + invalidRequest.amount() + " VND");
            System.out.println("   Description:      \"" + invalidRequest.description() + "\"");

            // Thực hiện validate
            Set<ConstraintViolation<TransferRequest>> violations = validator.validate(invalidRequest);

            if (!violations.isEmpty()) {
                System.out.println("\n[KẾT QUẢ VALIDATION] Yêu cầu chuyển khoản bị TỪ CHỐI vì các lỗi sau:");
                for (ConstraintViolation<TransferRequest> violation : violations) {
                    System.out.println("   -> Lỗi tại '" + violation.getPropertyPath() + "': " + violation.getMessage());
                }
            } else {
                System.out.println("\n[KẾT QUẢ VALIDATION] Yêu cầu chuyển khoản HỢP LỆ!");
            }

            System.out.println("\n--------------------------------------------------");

            // 2. Tạo một yêu cầu chuyển khoản HỢP LỆ để đối chiếu
            TransferRequest validRequest = new TransferRequest(
                "ACC-SENDER-123",
                "1903456789012",
                "TCB", // Techcombank được hỗ trợ
                new BigDecimal("250000"), // 250,000 VND > 10,000 VND
                "Chuyen tien mung sinh nhat RikkeiPay"
            );

            System.out.println("2. Mô phỏng gửi yêu cầu HỢP LỆ:");
            System.out.println("   Sender Account ID: \"" + validRequest.senderAccountId() + "\"");
            System.out.println("   Receiver Account:  \"" + validRequest.receiverAccountNumber() + "\"");
            System.out.println("   Bank Code:        \"" + validRequest.bankCode() + "\"");
            System.out.println("   Amount:           " + validRequest.amount() + " VND");
            System.out.println("   Description:      \"" + validRequest.description() + "\"");

            Set<ConstraintViolation<TransferRequest>> validViolations = validator.validate(validRequest);

            if (!validViolations.isEmpty()) {
                System.out.println("\n[KẾT QUẢ VALIDATION] Yêu cầu chuyển khoản bị TỪ CHỐI vì các lỗi sau:");
                for (ConstraintViolation<TransferRequest> violation : validViolations) {
                    System.out.println("   -> Lỗi tại '" + violation.getPropertyPath() + "': " + violation.getMessage());
                }
            } else {
                System.out.println("\n[KẾT QUẢ VALIDATION] Yêu cầu chuyển khoản HỢP LỆ! Sẵn sàng gửi tới Core Banking.");
            }

            System.out.println("==================================================\n");
        };
    }
}
