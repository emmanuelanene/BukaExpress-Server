package com.emmanuelanene.BukaExpress.payment.services;

import com.emmanuelanene.BukaExpress.payment.dtos.PaymentDTO;
import com.emmanuelanene.BukaExpress.response.Response;

import java.util.List;

public interface PaymentService {

    Response<?> initializePayment(PaymentDTO paymentDTO);
    void updatePaymentForOrder(PaymentDTO paymentDTO);
    Response<List<PaymentDTO>> getAllPayments();
    Response<PaymentDTO> getPaymentById(Long paymentId);

}
