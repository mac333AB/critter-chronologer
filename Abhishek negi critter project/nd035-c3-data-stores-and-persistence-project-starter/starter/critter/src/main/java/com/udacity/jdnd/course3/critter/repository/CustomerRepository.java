package com.udacity.jdnd.course3.critter.repository;
import com.udacity.jdnd.course3.critter.model.*;
import org.springframework.data.jpa.repository.*;

public interface CustomerRepository extends  JpaRepository<Customer,Long>{

    
} 
