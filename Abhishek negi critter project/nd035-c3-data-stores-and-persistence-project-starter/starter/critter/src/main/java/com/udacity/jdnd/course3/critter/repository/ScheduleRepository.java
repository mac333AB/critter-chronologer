package com.udacity.jdnd.course3.critter.repository;
import com.udacity.jdnd.course3.critter.model.*;
import org.springframework.data.jpa.repository.*;
import java.util.*;

public interface ScheduleRepository extends JpaRepository<Schedule, Long> {
    List<Schedule> findByPet(Pet pet);
    List<Schedule> findByEmployee( Employee employee);
    List<Schedule> findByPetsIn(List<Pet> pet);
}
