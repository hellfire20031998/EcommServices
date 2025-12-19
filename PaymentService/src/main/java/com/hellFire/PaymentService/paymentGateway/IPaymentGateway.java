package com.hellFire.PaymentService.paymentGateway;

public interface IPaymentGateway {
    String generatePaymentLink();

    IPaymentGateway getPaymentGateway(PaymentGateway paymentGateway);
}
