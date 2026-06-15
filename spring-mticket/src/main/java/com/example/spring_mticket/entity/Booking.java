package com.example.spring_mticket.entity;

import java.time.LocalDateTime;

@Entity
@Table(name = "bookings")
public class Booking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long bookingId;

    private String movieName;

    private String theaterName;

    private String seats;

    private Double amount;

    private LocalDateTime bookingTime;
}
