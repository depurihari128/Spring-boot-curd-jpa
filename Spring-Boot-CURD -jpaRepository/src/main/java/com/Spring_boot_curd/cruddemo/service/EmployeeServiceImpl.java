package com.Spring_boot_curd.cruddemo.service;

import com.Spring_boot_curd.cruddemo.Dao.EmpolyeeRepositery;
import com.Spring_boot_curd.cruddemo.Entity.Employee;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;
import java.util.Optional;

@Service
public class EmployeeServiceImpl implements EmployeeService {
private EmpolyeeRepositery empolyeeRepositery;
@Autowired
public EmployeeServiceImpl(EmpolyeeRepositery theEmpolyeeRepositery){
   empolyeeRepositery=theEmpolyeeRepositery;
}
    @Override
    public List<Employee> findAll() {
        return empolyeeRepositery.findAll();
    }

    @Override
    public Employee findById(int theId) {
        Optional<Employee> Result=empolyeeRepositery.findById(theId);
        Employee theEmployee=null;
        if(Result.isPresent()){
            theEmployee=Result.get();
        }else{
            throw new RuntimeException("we did not find the id"+theId);
        }
        return theEmployee;
    }
   // remove @Transactional since JpaRepositry provides the  functionality
    @Override
    public Employee save(Employee theEmployee) {
        return empolyeeRepositery.save(theEmployee);
    }
    @Transactional
    @Override
    public void deleteById(int theId) {
    empolyeeRepositery.deleteById(theId);
    }
}
