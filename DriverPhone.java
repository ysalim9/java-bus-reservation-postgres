package com.busreservation;

import jakarta.persistence.*;

@Entity
@Table(name = "driver_phone" )
public class DriverPhone {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int ID ;
    @Column(name = "driver_phone",nullable = false,length = 20)
    private String driver_phone ;
    @ManyToOne
    @JoinColumn(name = "driver_id", nullable = false)
    private Driver driver;

    public void setID(int ID) {
        this.ID = ID;
    }

    public void setDriver_phone(String driver_phone) {
        this.driver_phone = driver_phone;
    }

    public void setDrive(Driver driver) {
        this.driver = driver;
    }

    public int getID() {
        return ID;
    }

    public String getDriver_phone() {
        return driver_phone;
    }

    public Driver getDriver() {
        return driver;
    }
}
