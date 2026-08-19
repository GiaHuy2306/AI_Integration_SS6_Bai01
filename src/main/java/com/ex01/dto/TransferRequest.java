package com.ex01.dto;

import com.ex01.validation.SupportedBankCode;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;

/**
 * Record đại diện cho yêu cầu chuyển khoản từ phía khách hàng/AI Agent.
 */
public record TransferRequest(
    @NotBlank(message = "ID tài khoản gửi (senderAccountId) không được để trống.")
    String senderAccountId,

    @NotBlank(message = "Số tài khoản nhận (receiverAccountNumber) không được để trống.")
    String receiverAccountNumber,

    @NotBlank(message = "Mã ngân hàng nhận (bankCode) không được để trống.")
    @SupportedBankCode
    String bankCode,

    @NotNull(message = "Số tiền chuyển khoản (amount) không được để trống.")
    @DecimalMin(value = "10000", inclusive = false, message = "Số tiền chuyển khoản phải lớn hơn 10,000 VND.")
    BigDecimal amount,

    @NotBlank(message = "Nội dung chuyển khoản (description) không được để trống.")
    @Size(max = 255, message = "Nội dung chuyển khoản không được vượt quá 255 ký tự.")
    String description
) {}
