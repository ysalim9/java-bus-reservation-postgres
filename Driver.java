package com.busreservation;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table (name = "driver")
public class Driver {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int driver_id ;
    @Column(name = "first_name",nullable = false , length = 50 )
    private  String first_name ;
    @Column(name = "last_name",nullable = false , length = 50 )
    private String last_name ;
    @Column(name = "license_number",nullable = false , length = 50 )
    private String license_number ;

    public void setDriver_id(int driver_id) {
        this.driver_id = driver_id;
    }

    public void setFirst_name(String first_name) {
        this.first_name = first_name;
    }

    public void setLast_name(String last_name) {
        this.last_name = last_name;
    }

    public void setLicense_number(String license_number) {
        this.license_number = license_number;
    }

    public int getDriver_id() {
        return driver_id;
    }

    public String getFirst_name() {
        return first_name;
    }

    public String getLast_name() {
        return last_name;
    }

    public String getLicense_number() {
        return license_number;
    }
    @OneToMany(mappedBy = "driver", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<DriverPhone> phones = new ArrayList<>();

    public void setPhones(List<DriverPhone> phones) {
        this.phones = phones;
    }

    public List<DriverPhone> getPhones() {
        return phones;
    }
}
