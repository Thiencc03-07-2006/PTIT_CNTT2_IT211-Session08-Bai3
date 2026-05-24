package com.btvn.bai3.service;
import com.btvn.bai3.annotation.RequireManagerApproval;
import com.btvn.bai3.annotation.RequireOtp;
import com.btvn.bai3.model.dto.RefundRequest;
import org.springframework.stereotype.Service;

@Service
public class PaymentService {

    public String processDomesticPayment(Double amount, String currency) {
        return "Domestic payment of " + amount + " " + currency + " processed successfully.";
    }

    @RequireOtp
    public String processInternationalPayment(Double amount, String currency) {
        return "International payment of " + amount + " " + currency + " processed successfully.";
    }

    @RequireManagerApproval
    public String processRefund(RefundRequest request) {
        return "Refunded " + request.getAmount() + " for transaction " + request.getTransactionCode() + " successfully.";
    }
}