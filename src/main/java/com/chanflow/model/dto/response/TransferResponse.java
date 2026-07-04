package com.chanflow.model.dto.response;

import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Builder
public class TransferResponse {
    private String referenceNumber;

    private String senderName;

    private String senderAccount;

    private String reciverName;

    private String reciverAccount;

    private BigDecimal amount;

    private BigDecimal senderBalanceAfter;

    private BigDecimal receiverBalanceAfter;

    private String description;

    private LocalDateTime transactionDate;
}
