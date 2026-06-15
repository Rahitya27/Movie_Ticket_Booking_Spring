package com.example.spring_mticket.entity;

import org.springframework.boot.autoconfigure.domain.EntityScan;

@EntityScan
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @Column(unique = true)
    private String email;

    private String password;

    // getters and setters
}
