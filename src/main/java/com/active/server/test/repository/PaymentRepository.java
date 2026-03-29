package com.active.server.test.repository;

import com.active.server.test.entity.Payment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.nio.file.LinkOption;

public interface PaymentRepository extends JpaRepository<Payment, Long> {


}
