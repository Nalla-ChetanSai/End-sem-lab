package com.klef.fsad.exam.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import java.time.LocalDate;

@Entity
public class Hotel {

    @Id   // Manual ID (NO auto generation)
    private int hotelId;

    private String name;
    private LocalDate date;
    private String status;

    // Constructors
    public Hotel() {}

    public Hotel(int hotelId, String name, LocalDate date, String status) {
        this.hotelId = hotelId;
        this.name = name;
        this.date = date;
        this.status = status;
    }

    // Getters & Setters
    public int getHotelId() { return hotelId; }
    public void setHotelId(int hotelId) { this.hotelId = hotelId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}