package com.chanflow.service.impl;

import com.chanflow.common.ApiResponse;
import com.chanflow.common.ResponseCode;
import com.chanflow.common.ResponseMessage;
import com.chanflow.exception.BusinessException;
import com.chanflow.model.dto.request.TransferRequest;
import com.chanflow.model.dto.response.TransferResponse;
import com.chanflow.model.entity.Account;
import com.chanflow.model.entity.Transaction;
import com.chanflow.model.entity.User;
import com.chanflow.model.enums.TransactionType;
import com.chanflow.repository.AccountRepository;
import com.chanflow.repository.TransactionRepository;
import com.chanflow.repository.UserRepository;
import com.chanflow.service.AccountService;
import com.chanflow.service.SequenceService;
import com.chanflow.service.TransferService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class TransferServiceImpl implements TransferService {
    private final AccountRepository accountRepository;
    private final TransactionRepository transactionRepository;
    private final AccountService accountService;
    private final SequenceService service;
    private final UserRepository userRepository;
    @Override
    @Transactional
    public ApiResponse<TransferResponse> transfer(
            String username,
            TransferRequest request) {

        // Cari user yang login
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new BusinessException(
                        ResponseCode.USER_NOT_FOUND,
                        ResponseMessage.USER_NOT_FOUND));

        // Cari rekening pengirim
        Account senderAccount = accountRepository
                .findByAccountNumber(request.getFromAccount())
                .orElseThrow(() -> new BusinessException(
                        ResponseCode.ACCOUNT_NOT_FOUND,
                        ResponseMessage.ACCOUNT_NOT_FOUND));

        // Validasi rekening milik user login
        if (!senderAccount.getUser().getId().equals(user.getId())) {
            throw new BusinessException(
                    ResponseCode.FAILED,
                    "You are not allowed to use this account");
        }

        // Cari rekening penerima
        Account receiverAccount = accountRepository
                .findByAccountNumber(request.getToAccount())
                .orElseThrow(() -> new BusinessException(
                        ResponseCode.ACCOUNT_NOT_FOUND,
                        ResponseMessage.ACCOUNT_NOT_FOUND));

        // Tidak boleh transfer ke rekening sendiri
        if (senderAccount.getAccountNumber()
                .equals(receiverAccount.getAccountNumber())) {

            throw new BusinessException(
                    ResponseCode.FAILED,
                    "Source and destination account cannot be the same");
        }

        // Saldo tidak cukup
        if (senderAccount.getBalance().compareTo(request.getAmount()) < 0) {
            throw new BusinessException(
                    ResponseCode.INSUFFICIENT_BALANCE,
                    ResponseMessage.INSUFFICIENT_BALANCE);
        }

        // Simpan saldo sebelum transfer
        BigDecimal senderBefore = senderAccount.getBalance();
        BigDecimal receiverBefore = receiverAccount.getBalance();

        // Update saldo
        senderAccount.setBalance(
                senderBefore.subtract(request.getAmount()));

        receiverAccount.setBalance(
                receiverBefore.add(request.getAmount()));

        accountRepository.save(senderAccount);
        accountRepository.save(receiverAccount);

        // Satu reference number untuk satu transaksi transfer
        String referenceNumber = service.generateReferenceNumber();

        // Debit Transaction
        Transaction debit = Transaction.builder()
                .referenceNumber(referenceNumber)
                .account(senderAccount)
                .transactionType(TransactionType.TRANSFER_OUT)
                .amount(request.getAmount())
                .balanceBefore(senderBefore)
                .balanceAfter(senderAccount.getBalance())
                .description("Transfer to " + receiverAccount.getAccountNumber())
                .build();

        transactionRepository.save(debit);

        // Credit Transaction
        Transaction credit = Transaction.builder()
                .referenceNumber(referenceNumber)
                .account(receiverAccount)
                .transactionType(TransactionType.TRANSFER_IN)
                .amount(request.getAmount())
                .balanceBefore(receiverBefore)
                .balanceAfter(receiverAccount.getBalance())
                .description("Transfer from " + senderAccount.getAccountNumber())
                .build();

        transactionRepository.save(credit);

        // Response
        TransferResponse response = TransferResponse.builder()
                .referenceNumber(referenceNumber)
                .senderName(senderAccount.getUser().getFullName())
                .senderAccount(senderAccount.getAccountNumber())
                .reciverName(receiverAccount.getUser().getFullName())
                .reciverAccount(receiverAccount.getAccountNumber())
                .amount(request.getAmount())
                .senderBalanceAfter(senderAccount.getBalance())
                .receiverBalanceAfter(receiverAccount.getBalance())
                .description(debit.getDescription())
                .transactionDate(debit.getTransactionDate())
                .build();

        return ApiResponse.<TransferResponse>builder()
                .error(false)
                .errorNum(ResponseCode.SUCCESS)
                .message(ResponseMessage.TRANSFER_SUCCESS)
                .data(response)
                .build();
    }
}
