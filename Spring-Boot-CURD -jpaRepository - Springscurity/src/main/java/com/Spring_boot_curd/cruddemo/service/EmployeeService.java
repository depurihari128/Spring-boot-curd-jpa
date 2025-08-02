package com.Spring_boot_curd.cruddemo.service;

import com.Spring_boot_curd.cruddemo.Entity.Employee;

import java.util.List;

public interface EmployeeService {
    List<Employee> findAll();
    Employee findById(int theId);

    Employee save(Employee theEmployee);
    void deleteById(int theId);
}
