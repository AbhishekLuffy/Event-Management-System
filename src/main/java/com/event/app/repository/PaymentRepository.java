package com.event.app.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.event.app.entity.Payment;

public interface PaymentRepository extends JpaRepository<Payment, Integer>{

}
