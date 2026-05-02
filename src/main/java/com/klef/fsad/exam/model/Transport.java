package com.klef.fsad.exam.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "transport")
public class Transport {

    @Id
    private int transportId;   // Manual ID

    private String name;
    private String date;
    private String status;

   
    public int getTransportId() { return transportId; }
    public String getName() { return name; }
    public String getDate() { return date; }
    public String getStatus() { return status; }


    public void setTransportId(int transportId) { this.transportId = transportId; }
    public void setName(String name) { this.name = name; }
    public void setDate(String date) { this.date = date; }
    public void setStatus(String status) { this.status = status; }
}