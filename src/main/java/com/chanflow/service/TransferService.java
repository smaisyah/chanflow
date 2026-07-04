package com.chanflow.service;

import com.chanflow.common.ApiResponse;
import com.chanflow.model.dto.request.TransferRequest;
import com.chanflow.model.dto.response.TransferResponse;

public interface TransferService {
    ApiResponse<TransferResponse> transfer(String username,TransferRequest request);
}
