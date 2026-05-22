package com.ankit.databricksdemo.controller;

import com.ankit.databricksdemo.entity.Employee;
import com.ankit.databricksdemo.service.EmployeeService;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/employees")
public class EmployeeController {

    @Autowired
    private EmployeeService service;

    @PostMapping
    public Employee createEmployee(@RequestBody Employee employee) {
        return service.saveEmployee(employee);
    }
    
    @GetMapping
    public List<Employee> getAllEmployees() {
        return service.getAllEmployees();
    }
}