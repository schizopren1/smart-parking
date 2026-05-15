package com.parking.smart_parking.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class ParkingTransaction {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String userName;
    private String spotNumber;
    private Double amount;
    private LocalDateTime timestamp;

    public ParkingTransaction() {}

    public ParkingTransaction(String userName, String spotNumber, Double amount) {
        this.userName = userName;
        this.spotNumber = spotNumber;
        this.amount = amount;
        this.timestamp = LocalDateTime.now();
    }

    // Геттери та сеттери
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getUserName() { return userName; }
    public void setUserName(String userName) { this.userName = userName; }

    public String getSpotNumber() { return spotNumber; }
    public void setSpotNumber(String spotNumber) { this.spotNumber = spotNumber; }

    public Double getAmount() { return amount; }
    public void setAmount(Double amount) { this.amount = amount; }

    public LocalDateTime getTimestamp() { return timestamp; }
    public void setTimestamp(LocalDateTime timestamp) { this.timestamp = timestamp; }
}