package com.klef.fsad.exam.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.klef.fsad.exam.model.Payment;
import com.klef.fsad.exam.repository.PaymentRepository;

@Service
public class PaymentService {

    @Autowired
    private PaymentRepository paymentRepository;

    // Insert
    public Payment addPayment(Payment payment) {
        if (payment.getPaymentId() == null) {
            throw new RuntimeException("Payment ID must not be null");
        }
        return paymentRepository.save(payment);
    }

    // View all
    public List<Payment> getAllPayments() {
        return paymentRepository.findAll();
    }

    // View by ID (important for exam)
    public Payment getPaymentById(Long id) {
        return paymentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Payment not found"));
    }
}