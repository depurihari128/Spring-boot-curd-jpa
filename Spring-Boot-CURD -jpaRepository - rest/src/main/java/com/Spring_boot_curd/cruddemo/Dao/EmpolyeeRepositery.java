package com.Spring_boot_curd.cruddemo.Dao;

import com.Spring_boot_curd.cruddemo.Entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

import java.util.Optional;

//Entity type ,primary key typeof emplyee
// no need for implementationclass
//@RepositoryRestResource(path = "members")
public interface EmpolyeeRepositery extends JpaRepository<Employee,Integer> {
    //no need to write any code here lol use findAll(),findById(),save(),deleteById(),other exc
}
