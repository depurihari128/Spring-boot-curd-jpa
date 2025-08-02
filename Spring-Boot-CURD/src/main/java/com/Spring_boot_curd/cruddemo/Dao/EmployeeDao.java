package com.Spring_boot_curd.cruddemo.Dao;

import com.Spring_boot_curd.cruddemo.Entity.Employee;


import java.util.List;

public interface EmployeeDao {
    List<Employee> findAll();

    Employee findById(int theId);

    Employee save(Employee theEmployee);
     void deleteById(int theId);

}
