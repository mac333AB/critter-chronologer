package com.udacity.jdnd.course3.critter.service;

import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.*;
import jakarta.transaction.Transactional;
import com.udacity.jdnd.course3.critter.model.*;
import com.udacity.jdnd.course3.critter.repository.*;
import com.udacity.jdnd.course3.critter.user.EmployeeSkill;
import java.time.*;
import java.util.*;
import java.util.stream.Collectors;

@Service
@Transactional
public class EmployeeService {
@Autowired
EmployeeRepository empRepo;
 

public Employee saveEmployee(Employee emp){
    return empRepo.saveAndFlush(emp);
}

public List<Employee> getAllEmployees(){
    return empRepo.findAll();
}

public List<Employee> findEmployeeByServiceAndTime(Set<EmployeeSkill>services, LocalDate date){
    List<Employee>  availableEmployees= empRepo.findByDaysAvailable(date.getDayOfWeek()).stream().filter(employee->employee.getSkills().containsAll(services)).collect(Collectors.toList()) ;

    return availableEmployees;

}

public void changeEmployeeAvialability(Set<DayOfWeek> days,Long empId){
    Employee emp= empRepo.getOne(empId);
    emp.setDaysAvailable(days);
    empRepo.saveAndFlush(emp);
}

    
}
