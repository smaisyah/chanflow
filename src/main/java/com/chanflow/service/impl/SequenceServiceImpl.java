package com.chanflow.service.impl;

import com.chanflow.model.entity.Account;
import com.chanflow.repository.AccountRepository;
import com.chanflow.service.SequenceService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class SequenceServiceImpl implements SequenceService {
    private final AccountRepository accountRepository;
    @Override
    public String generateAccountNumber() {
        Optional<Account> lastAccount =
                accountRepository.findTopByOrderByIdDesc();

        if (lastAccount.isEmpty()) {
            return "CH100000001";
        }

        String lastNumber = lastAccount.get().getAccountNumber().substring(2);

        long next = Long.parseLong(lastNumber) + 1;

        return "CH" + String.format("%09d", next);
    }

    @Override
    public String generateReferenceNumber() {
        String date = LocalDateTime.now()
                .format(DateTimeFormatter.ofPattern("yyyyMMddHHmmss"));

        String random = UUID.randomUUID()
                .toString()
                .replace("-", "")
                .substring(0, 6)
                .toUpperCase();

        return "TRX" + date + random;
    }
}
