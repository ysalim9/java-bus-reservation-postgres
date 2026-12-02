package com.busreservation;

import jakarta.persistence.*;
@Entity
@Table(name = "passenger_phone")
public class PassengerPhone {
    public PassengerPhone() {
    }
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int Id ;
    @Column(name = "passenger_phone",nullable = false,length = 50)
    private String Passenger_phone ;


    public void setId(int id) {
        Id = id;
    }

    public int getId() {
        return Id;
    }

    public void setPassenger_phone(String passenger_phone) {
        Passenger_phone = passenger_phone;
    }

    public String getPassenger_phone() {
        return Passenger_phone;
    }

    @ManyToOne
    @JoinColumn(name = "passenger_id", nullable = false)
    private Passenger passenger;

    public void setPassenger(Passenger passenger) {
        this.passenger = passenger;
    }

    public Passenger getPassenger() {
        return passenger;
    }
}
