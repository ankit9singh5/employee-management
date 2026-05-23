package com.ankit.databricksdemo.controller;

import com.ankit.databricksdemo.entity.Employee;
import com.ankit.databricksdemo.service.EmployeeService;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/employees")
public class EmployeeController {
	
	private static final Logger log = LoggerFactory.getLogger(EmployeeController.class);

    @Autowired
    private EmployeeService service;

    @PostMapping
    public Employee createEmployee(@RequestBody Employee employee) {
    	log.info("Received request to create employee: {}", employee);
    	Employee savedEmployee = service.saveEmployee(employee);
    	log.info("Employee created successfully with id: {}", savedEmployee.getId());
        return savedEmployee;
    }
    
    @GetMapping
    public List<Employee> getAllEmployees() {
    	log.info("Received request to fetch all employees");

        List<Employee> employees = service.getAllEmployees();

        log.info("Fetched {} employees from database", employees.size());

        return employees;
    }
}