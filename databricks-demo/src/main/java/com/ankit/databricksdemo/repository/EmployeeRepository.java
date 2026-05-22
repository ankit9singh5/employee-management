package com.ankit.databricksdemo.repository;

import com.ankit.databricksdemo.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {
}
