package com.example.ra.Model.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name="order_service")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class OrderService {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "service_id")
    private Service service;

    private String customerName;
    private String phoneNumber;
    private String petName;

    private LocalDateTime time;

    @Enumerated(EnumType.STRING)
    private OrderStatus status;

    private Double totalPrice;

}
