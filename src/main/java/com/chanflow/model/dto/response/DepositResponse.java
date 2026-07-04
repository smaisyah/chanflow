package com.chanflow.model.dto.response;

import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;

@Data
@Builder
public class DepositResponse {
    private String accountNumber;

    private BigDecimal depositAmount;

    private BigDecimal currentBalance;
}
