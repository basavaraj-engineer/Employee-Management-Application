package com.application.service;

import com.application.model.Employee;
import com.application.repository.EmployeeRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class EmployeeService {
    @Autowired
    private EmployeeRepository employeeRepository;

    private static final Logger log = LoggerFactory.getLogger(EmployeeService.class);

    public Employee createEmployee(Employee employee) {
     log.info("Creating the Employee Object");
     Employee savedEmployee = employeeRepository.save(employee);
     log.info("Employee Created successfully with ID: {}", savedEmployee.getEmployee_id());
     return savedEmployee;
    }
}
