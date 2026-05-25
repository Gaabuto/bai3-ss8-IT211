package spring_boot.session08bai3.service.impl;

import org.springframework.stereotype.Service;
import spring_boot.session08bai3.annotation.RequireManagerApproval;
import spring_boot.session08bai3.annotation.RequireOtp;
import spring_boot.session08bai3.model.entity.Transaction;
import spring_boot.session08bai3.repository.TransactionRepository;
import spring_boot.session08bai3.service.PaymentService;

@Service
public class PaymentServiceImpl implements PaymentService {
    private final TransactionRepository repository;

    public PaymentServiceImpl(TransactionRepository repository) {
        this.repository = repository;
    }

    @Override
    public void processDomesticPayment(
            Double amount,
            String currency
    ) {
        Transaction transaction = new Transaction();
        transaction.setAmount(amount);
        transaction.setCurrency(currency);
        transaction.setType("DOMESTIC");
        repository.save(transaction);
    }

    @Override
    @RequireOtp
    public void processInternationalPayment(
            Double amount,
            String currency
    ) {
        Transaction transaction = new Transaction();
        transaction.setAmount(amount);
        transaction.setCurrency(currency);
        transaction.setType("INTERNATIONAL");
        repository.save(transaction);
    }

    @Override
    @RequireManagerApproval
    public void processRefund(
            String transactionCode,
            Double amount
    ) {
        Transaction transaction = new Transaction();
        transaction.setTransactionCode(transactionCode);
        transaction.setAmount(amount);
        transaction.setType("REFUND");
        repository.save(transaction);
    }
}
