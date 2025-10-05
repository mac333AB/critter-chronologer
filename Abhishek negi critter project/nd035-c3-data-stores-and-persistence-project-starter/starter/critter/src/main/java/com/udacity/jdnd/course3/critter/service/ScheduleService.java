package com.udacity.jdnd.course3.critter.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.udacity.jdnd.course3.critter.model.Schedule;
import com.udacity.jdnd.course3.critter.repository.EmployeeRepository;
import com.udacity.jdnd.course3.critter.repository.PetRepository;
import com.udacity.jdnd.course3.critter.repository.*;
import com.udacity.jdnd.course3.critter.model.*;
import jakarta.transaction.Transactional;
import java.util.*;
@Service
@Transactional
public class ScheduleService {
  @Autowired
    ScheduleRepository scheduleRepo;
@Autowired
PetRepository petRepo;
@Autowired
EmployeeRepository empRepo;
@Autowired
CustomerRepository customerRepo;

    public Schedule saveSchedule(Schedule schedule, List<Long>empId,List<Long> petIds){
        Set<Pet>pets=(Set)petRepo.findAllById(petIds);
        Set<Employee> emp= (Set)empRepo.findAllById(empId);
        schedule.setPets(pets);
        schedule.setEmployees(emp);

        return scheduleRepo.saveAndFlush(schedule);
    }

    public List<Schedule> allSchedules(){
        return scheduleRepo.findAll();
    }

    public List<Schedule> getScheduleOfCustomer(Long id){
        Customer cust=customerRepo.getOne(id);
        List<Schedule> schedules= scheduleRepo.findByPetsIn(cust.getPets());
        return schedules;



    }

    public List<Schedule> getScheduleOfEmployee(Long id){
        Employee emp= empRepo.getOne(id);
        List<Schedule> schedules= scheduleRepo.findByEmployee(emp);
        return schedules;

    }

    public List<Schedule> getScheduleOfPet(Long id){
        Pet pet= petRepo.getOne(id);
        List<Schedule> schedules= scheduleRepo.findByPet(pet);
        return schedules;


    }
}
    