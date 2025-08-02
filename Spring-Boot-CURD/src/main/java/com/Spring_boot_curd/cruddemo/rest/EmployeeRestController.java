package com.Spring_boot_curd.cruddemo.rest;

import com.Spring_boot_curd.cruddemo.Entity.Employee;

import com.Spring_boot_curd .cruddemo.service.EmployeeService;
import com.Spring_boot_curd.cruddemo.service.EmployeeServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class EmployeeRestController {
    private EmployeeService employeeService;
    //quick and dirctly inject to the dao(use rest controllers)
    @Autowired
    private EmployeeRestController(EmployeeService theEmployeeService){
         employeeService=theEmployeeService;
    }


    //expose  "/Employees" and  return a list of employees
    @GetMapping("/employees")
    public List<Employee> findAll(){
        return employeeService.findAll();
    }
    //get employee data
    @GetMapping("/employees/{employeeId}")
    public Employee getEmployee(@PathVariable int employeeId){
        Employee theEmployee=employeeService.findById(employeeId);
        if(theEmployee==null){
            throw new RuntimeException("Employee is not found"+employeeId);
        }
        return theEmployee;
    }
    @PostMapping("/employees")
    public Employee addEmployee(@RequestBody Employee theEmployee){
        //also just in case  they  pass an id  in json .. set id to 0
        //this is to  force a save of  new item insted of  update
        theEmployee.setId(0);
        Employee dbEmployee=employeeService.save(theEmployee);
        return  dbEmployee;
    }
    // add  maping for put/employees - update existing employee
    @PutMapping("/employees")
    public Employee updateEmployee(@RequestBody Employee theEmployee){
        Employee dbEmployee=employeeService.save(theEmployee);
        return dbEmployee;
    }
    @DeleteMapping("/employees/{employeeId}")
    public int deleteEmployee(@PathVariable int employeeId){
        Employee tempEmployee=employeeService.findById(employeeId);
        // thorw exception  if null
        if(tempEmployee==null){
            throw new RuntimeException("employee not found"+employeeId);
        }
        employeeService.deleteById(employeeId);
        return employeeId;
    }

}
