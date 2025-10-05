package com.udacity.jdnd.course3.critter.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.udacity.jdnd.course3.critter.model.Customer;
import com.udacity.jdnd.course3.critter.repository.CustomerRepository;
import com.udacity.jdnd.course3.critter.repository.PetRepository;
import com.udacity.jdnd.course3.critter.model.*;

import jakarta.transaction.Transactional;

@Service
@Transactional
public class CustomerService {
    @Autowired
    CustomerRepository customerRepo;
    @Autowired
    PetRepository petRepo;

    public Customer saveCustomer(Customer customer,List<Long>petIds){
        List<Pet> pets=new ArrayList<>();
        if(petIds!=null && !petIds.isEmpty())
            pets=petRepo.findAllById(petIds);

        customer.setPets(pets);
        return customerRepo.saveAndFlush(customer);
    }

    public Customer getCustomerByPetId(Long id){
        return petRepo.getOne(id).getCustomer();
    }

    public List<Customer> getAllCustomer(){
        return customerRepo.findAll();

    }
}
