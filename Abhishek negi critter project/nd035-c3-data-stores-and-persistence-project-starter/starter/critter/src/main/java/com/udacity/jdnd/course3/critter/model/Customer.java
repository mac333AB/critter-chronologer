package com.udacity.jdnd.course3.critter.model;

import org.hibernate.annotations.Nationalized;
import java.util.*;
import jakarta.persistence.*;

@Entity
public class Customer {
    @Id
    @GeneratedValue
    private Long id;
    @Nationalized
    private String name;
    private String phonenumber;
    private String notes;
    @OneToMany(mappedBy = "customer", cascade=CascadeType.ALL)
    private List <Pet>pets;




    
    public Customer(Long id,String name, String phonenumber, String notes,) {
       this.id=id;
        this.name = name;
        this.phonenumber = phonenumber;
        this.notes = notes;
    }
    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getPhonenumber() {
        return phonenumber;
    }
    public void setPhonenumber(String phonenumber) {
        this.phonenumber = phonenumber;
    }
    public String getNotes() {
        return notes;
    }
    public void setNotes(String notes) {
        this.notes = notes;
    }
    public List<Pet> getPets() {
        return pets;
    }
    public void setPets(List<Pet> pets) {
        this.pets = pets;
    }

    

    
}
