package com.application.controller;

import com.application.model.Employee;
import com.application.service.EmployeeService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping(value = "/api/employee")
public class EmployeeController {

    @Autowired
    private EmployeeService employeeService;

    private static final Logger log = LoggerFactory.getLogger(EmployeeController.class);

    @PostMapping(value = "/saveemployee")
    public ResponseEntity<Map<String,Object>> createEmployee(@RequestBody Employee employee) {
        log.info("Employee controller starting");
        Employee savedEmployee = employeeService.createEmployee(employee);

        log.debug("Employee created successfully id {}", savedEmployee.getEmployee_id());
      //  return ResponseEntity.status(HttpStatus.CREATED).body(savedEmployee);

        HashMap<String, Object> response = new HashMap<>();
        response.put("status",HttpStatus.CREATED.value());
        response.put("message", "Employee Created Successfully");
        response.put("data", savedEmployee);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
}
