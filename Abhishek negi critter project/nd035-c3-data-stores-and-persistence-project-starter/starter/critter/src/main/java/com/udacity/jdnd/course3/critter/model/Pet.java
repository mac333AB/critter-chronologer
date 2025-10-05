package com.udacity.jdnd.course3.critter.model;

import org.hibernate.annotations.Nationalized;
import java.time.*;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import com.udacity.jdnd.course3.critter.pet.*;
@Entity
public class Pet {
    @Id
    @GeneratedValue
    private Long Id;
    @Nationalized
    private String name;
    private LocalDate birthdate;
    private String notes;
    private PetType type;

    @ManyToOne
    private Customer customer;

    

    public Pet( String name, LocalDate birthdate, String notes, PetType type) {
       
        this.name = name;
        this.birthdate = birthdate;
        this.notes = notes;
        this.type = type;
    }

    public Long getId() {
        return Id;
    }

    public void setId(Long id) {
        Id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public LocalDate getBirthdate() {
        return birthdate;
    }

    public void setBirthdate(LocalDate birthdate) {
        this.birthdate = birthdate;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public PetType getType() {
        return type;
    }

    public void setType(PetType type) {
        this.type = type;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    


}
