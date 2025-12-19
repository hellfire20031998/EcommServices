package com.hellFire.PaymentService.services;


import com.hellFire.PaymentService.paymentGateway.IPaymentGateway;
import org.springframework.stereotype.Service;

@Service
public class PaymentService implements IPaymentService {

    private IPaymentGateway paymentGateway;

    public String generatePaymentLink(Long orderId) {
        return paymentGateway.generatePaymentLink();
    }
}
