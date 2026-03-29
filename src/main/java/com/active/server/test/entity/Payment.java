package com.active.server.test.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.sql.Timestamp;

@Table(name = "payment")
@Entity
@Data
public class Payment {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "payment_date")
    private Timestamp paymentDate;

    @Column(name = "double")
    private Double amount;


}
