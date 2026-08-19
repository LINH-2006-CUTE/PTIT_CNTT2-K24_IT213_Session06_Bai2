package service;
import dto.TransferRequest;
import dto.TransferResponse;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.UUID;

@Service
public class BankingService {

    private static final BigDecimal MOCK_ACCOUNT_BALANCE = new BigDecimal("5000000.00");

    public TransferResponse executeTransfer(TransferRequest request) {
        String transactionId = UUID.randomUUID().toString().substring(0, 8).toUpperCase();

        if (request.amount().compareTo(MOCK_ACCOUNT_BALANCE) > 0) {
            return new TransferResponse(
                    transactionId,
                    "FAILED",
                    "Giao dich that bai: So du tai khoan nguon khong du de thuc hien giao dich"
            );
        }

        return new TransferResponse(
                transactionId,
                "SUCCESS",
                "Chuyen khoan thanh cong " + request.amount() + " VND den tai khoan " + request.receiverAccountNumber() + " tai ngan hang " + request.bankCode()
        );
    }
}