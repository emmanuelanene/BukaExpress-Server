package com.emmanuelanene.BukaExpress.payment.repository;

import com.emmanuelanene.BukaExpress.payment.entity.Payment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PaymentRepository extends JpaRepository<Payment, Long> {
}
