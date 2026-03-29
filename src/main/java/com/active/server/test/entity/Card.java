package com.active.server.test.entity;


import jakarta.persistence.*;
import lombok.Data;
import org.springframework.boot.autoconfigure.web.WebProperties;

import java.sql.Timestamp;


@Entity
@Table(name = "card")
@Data
public class Card {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "card_number")
    private String cardNumber;

    @Column(name = "card_issue_date")
    private Timestamp cardIssueDate;

    @Column(name = "card_issue_place")
    private String cardIssuePlace;

}
