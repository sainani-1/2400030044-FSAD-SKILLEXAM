package com.klef.fsad.exam.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.LocalDate;

@Entity
@Table(name="transport")
public class Transport 
{
    @Id
    private int transportId;   // Manual ID (NOT auto generated)

    private String name;
    private LocalDate date;
    private String status;
    private String type;
    private String route;

    // Constructors
    public Transport() {}

    public Transport(int transportId, String name, LocalDate date, String status, String type, String route) 
    {
        this.transportId = transportId;
        this.name = name;
        this.date = date;
        this.status = status;
        this.type = type;
        this.route = route;
    }

    // Getters and Setters
    public int getTransportId() {
        return transportId;
    }

    public void setTransportId(int transportId) {
        this.transportId = transportId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getRoute() {
        return route;
    }

    public void setRoute(String route) {
        this.route = route;
    }
}