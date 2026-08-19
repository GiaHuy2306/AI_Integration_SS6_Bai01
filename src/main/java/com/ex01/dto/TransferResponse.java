package com.ex01.dto;

/**
 * Record đại diện cho kết quả giao dịch chuyển khoản trả về từ Core Banking.
 */
public record TransferResponse(
    String transactionId,
    String status, // SUCCESS hoặc FAILED
    String message
) {}
