package com.example.spring_mticket.entity;

@Entity
@Table(name = "theaters")
public class Theater {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String theaterName;
    private String city;
    private String address;

    // getters and setters
}
