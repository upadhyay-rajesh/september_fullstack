package com.employeemanagement.controller;



import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;


import com.employeemanagement.entity.Employee;
import com.employeemanagement.service.EmployeeServiceInterface;

@RestController
@CrossOrigin("*")
@RequestMapping("v1/employees")
public class EmployeeController {
	
	@Autowired
	private EmployeeServiceInterface employeeService;

	@GetMapping
    public ResponseEntity<List<Employee>> findAll() {

        List<Employee> employees = employeeService.getAllEmployee();

        return ResponseEntity.ok(employees);
    }

    // GET EMPLOYEE BY ID
    @GetMapping("/{id}")
    public ResponseEntity<Employee> findById(
            @PathVariable int id) {

        Employee employee = employeeService.getEmployeeById(id);

        return ResponseEntity.ok(employee);
    }

    // CREATE EMPLOYEE
    @PostMapping
    public ResponseEntity<Employee> createPost(
            @RequestBody Employee employee) {

        Employee savedEmployee = employeeService.createEmployeeService(employee);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(savedEmployee);
    }

    // UPDATE EMPLOYEE
    @PutMapping("/{id}")
    public ResponseEntity<Employee> updatePost(
            @RequestBody Employee employee,
            @PathVariable Long id) {

        Employee updatedEmployee =
                employeeService.editEmployeeService(employee);

        return ResponseEntity.ok(updatedEmployee);
    }

    // DELETE EMPLOYEE
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deletePost(
            @PathVariable int id) {

        employeeService.deleteEmployeeService(id);

        return ResponseEntity.ok(
                "Employee deleted successfully"
        );
    }
}




