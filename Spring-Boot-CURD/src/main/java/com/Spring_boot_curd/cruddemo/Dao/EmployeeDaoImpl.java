package com.Spring_boot_curd.cruddemo.Dao;
import com.Spring_boot_curd.cruddemo.Entity.Employee;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import java.util.List;
@Repository
public class EmployeeDaoImpl implements EmployeeDao{
    //defind the field manager
    private EntityManager entityManager;
    //set up constructor injection
    //the EntityManager auto matically inject here and atuomatically create spring boot
    @Autowired
    public  EmployeeDaoImpl(EntityManager theEntityManager){

        entityManager=theEntityManager;
    }
    @Override
    public List<Employee> findAll() {
        //create a query
        TypedQuery<Employee> theQuery= entityManager.createQuery("from Employee", Employee.class);
        //excuit the query
        List<Employee> employees=theQuery.getResultList();
        //return result
        return employees;

    }

    @Override
    public Employee findById(int theId) {
        // get employee
        Employee theEmployee=entityManager.find(Employee.class,theId);
        //return employee
        return theEmployee;
    }
// @Transactional annontation handled by service layer.

    @Override
    public Employee save(Employee theEmployee) {
        //seve employee
        Employee dbEmployee=entityManager.merge(theEmployee);
// if id==0 then insert/save else update
        return dbEmployee;
        // return dbEmployee it has updated id from databases(in the case of insert)
        // @Transactional annontation handled by service layer.
    }
// @Transactional annontation handled by service layer.

    @Override
    public void deleteById(int theId) {
        //find the employee id
        Employee theEmployee=entityManager.find(Employee.class,theId);
        //remove  employee
        entityManager.remove(theEmployee);
    }
}
