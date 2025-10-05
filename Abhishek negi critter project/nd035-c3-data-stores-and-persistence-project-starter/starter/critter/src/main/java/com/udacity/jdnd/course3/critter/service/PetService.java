package com.udacity.jdnd.course3.critter.service;

import java.util.ArrayList;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.udacity.jdnd.course3.critter.repository.CustomerRepository;
import com.udacity.jdnd.course3.critter.repository.PetRepository;

import jakarta.transaction.Transactional;
import com.udacity.jdnd.course3.critter.model.*;
import java.util.*;

@Service
@Transactional
public class PetService {
    @Autowired
    PetRepository petRepo;
    @Autowired
    CustomerRepository customerRepo;

    public Pet savePet(Pet pet,Long customerId){
        Customer customer= customerRepo.getOne(customerId);
        List<Pet> pets=new ArrayList<>();

        pet.setCustomer(customer);
        Pet savedPet= petRepo.saveAndFlush(pet);
        pets.add(pet);
        customer.setPets(pets);
        return savedPet;

    }

    public List<Pet> getPetsByOwner(Long id){
        return customerRepo.getOne(id).getPets();

    }

    public List<Pet> getAllPets(){
        return petRepo.findAll();
    }
    public Pet getPetById(Long id){
        return petRepo.getOne(id);
    }
    
    
}
