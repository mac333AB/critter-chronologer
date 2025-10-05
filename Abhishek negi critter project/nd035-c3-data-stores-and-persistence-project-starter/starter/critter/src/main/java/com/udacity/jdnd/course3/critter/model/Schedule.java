package com.udacity.jdnd.course3.critter.model;

import java.time.LocalDate;

import org.hibernate.annotations.ManyToAny;

import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;

import com.udacity.jdnd.course3.critter.user.*;
import java.util.*;

@Entity
public class Schedule {
@Id
@GeneratedValue
private Long id;

private LocalDate date;

@ManyToMany(targetEntity = Employee.class)
private Set<Employee> employees;

@ManyToMany(targetEntity=Pet.class)
private Set<Pet> pets;

@ElementCollection(targetClass=EmployeeSkill.class)
@Enumerated(EnumType.STRING)
private Set<EmployeeSkill> activities;




public Schedule(LocalDate date,  Set<EmployeeSkill> activities) {
    this.date = date;
    
    this.activities = activities;
}

public Long getId() {
    return id;
}

public void setId(Long id) {
    this.id = id;
}

public LocalDate getDate() {
    return date;
}

public void setDate(LocalDate date) {
    this.date = date;
}

public Set<Employee> getEmployees() {
    return employees;
}

public void setEmployees(Set<Employee> employees) {
    this.employees = employees;
}

public Set<Pet> getPets() {
    return pets;
}

public void setPets(Set<Pet> pets) {
    this.pets = pets;
}

public Set<EmployeeSkill> getActivities() {
    return activities;
}

public void setActivities(Set<EmployeeSkill> activities) {
    this.activities = activities;
};


    
}
