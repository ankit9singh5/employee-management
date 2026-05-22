package com.ankit.databricksdemo.service;

import com.ankit.databricksdemo.entity.Employee;
import com.ankit.databricksdemo.repository.EmployeeRepository;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class EmployeeService {

    @Autowired
    private EmployeeRepository repository;

    public Employee saveEmployee(Employee employee) {
        return repository.save(employee);
    }
    
    public List<Employee> getAllEmployees() {
        return repository.findAll();
    }
}