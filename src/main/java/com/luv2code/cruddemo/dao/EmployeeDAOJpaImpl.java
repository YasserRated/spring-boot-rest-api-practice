package com.luv2code.cruddemo.dao;

import com.luv2code.cruddemo.entity.Employee;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;
@Repository
public class EmployeeDAOJpaImpl implements EmployeeDAO{

    // define the field for the entity manager
    private EntityManager entityManager;

    // set up constructor injection
    @Autowired
    public EmployeeDAOJpaImpl(EntityManager entityManager) {
        this.entityManager = entityManager;
    }

    @Override
    public List<Employee> findAll() {
        // create a query
        TypedQuery<Employee> theQuery = entityManager.createQuery("from Employee", Employee.class);
        // excute query and get result list
        List<Employee> employees = theQuery.getResultList();
        // return the results
        return employees;
    }

    @Override
    public Employee findById(int theId) {
        // getting the employee
        Employee employee = entityManager.find(Employee.class, theId);

        // returning the employee
        return employee;
    }

    @Override
    public Employee save(Employee employee) {
        // save the employee
        Employee dbEmployee = entityManager.merge(employee);
        // returning the employee
        return dbEmployee;

    }

    @Override
    public void deleteById(int theId) {
        // finding the employee by id
        Employee employee = entityManager.find(Employee.class, theId);
        // deleting the employee
        entityManager.remove(employee);

    }
}
