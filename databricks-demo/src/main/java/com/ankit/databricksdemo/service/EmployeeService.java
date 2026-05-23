package com.ankit.databricksdemo.service;

import com.ankit.databricksdemo.entity.Employee;
import com.ankit.databricksdemo.repository.EmployeeRepository;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class EmployeeService {

    private static final Logger log = LoggerFactory.getLogger(EmployeeService.class);

    @Autowired
    private EmployeeRepository repository;

    public Employee saveEmployee(Employee employee) {

        log.debug("Inside saveEmployee method");

        try {
            Employee savedEmployee = repository.save(employee);

            log.info("Employee saved successfully with id: {}", savedEmployee.getId());

            return savedEmployee;

        } catch (Exception e) {
            log.error("Error occurred while saving employee", e);
            throw e;
        }
    }
    
    public List<Employee> getAllEmployees() {

        log.debug("Fetching all employees from database");

        List<Employee> employees = repository.findAll();

        log.info("Total employees fetched: {}", employees.size());

        return employees;
    }
}