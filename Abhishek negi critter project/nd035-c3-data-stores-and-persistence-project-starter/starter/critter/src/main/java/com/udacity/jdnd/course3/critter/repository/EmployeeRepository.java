package com.udacity.jdnd.course3.critter.repository;
import com.udacity.jdnd.course3.critter.model.*;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.time.DayOfWeek;

import java.time.*;


public interface EmployeeRepository extends JpaRepository<Employee,Long> {
    List<Employee> findByDaysAvailable(DayOfWeek day);
}
