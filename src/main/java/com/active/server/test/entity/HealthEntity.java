package com.active.server.test.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.sql.Timestamp;

@Entity
@Table(name = "health")
@Data
public class HealthEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "cpu_range")
    private String cpuRange;

    @Column(name = "cpu_current_time")
    private Timestamp cpuCurrentTime;

    @Column(name = "place")
    private String place;


}
