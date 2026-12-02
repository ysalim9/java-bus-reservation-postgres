package com.busreservation;
import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.*;

@Entity
@Table(name = "passenger")
public class Passenger {

    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private int pass_id ;
    @Column(name = "first_name",nullable = false,length = 50)
    private String first_name  ;
    @Column(name = "last_name",nullable = false,length = 50)
    private String last_name ;
    @Column(name = "DOB",nullable = false)
    private LocalDate DOB  ;

    public void setPass_id(int pass_id) {
        this.pass_id = pass_id;
    }

    public void setFirst_name(String first_name) {
        this.first_name = first_name;
    }

    public void setLast_name(String last_name) {
        this.last_name = last_name;
    }

    public void setDOB(LocalDate DOB) {
        this.DOB = DOB;
    }

    public int getPass_id() {
        return pass_id;
    }

    public String getFirst_name() {
        return first_name;
    }
    public String getLast_name() {
        return last_name;
    }

    public LocalDate getDOB() {
        return DOB;
    }
        @OneToMany(mappedBy = "passenger", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<PassengerPhone> phones = new ArrayList<>();

    public void setPhones(List<PassengerPhone> phones) {
        this.phones = phones;
    }

    public List<PassengerPhone> getPhones() {
        return phones;
    }
}

