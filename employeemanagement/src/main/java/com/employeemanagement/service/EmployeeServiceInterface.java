package com.employeemanagement.service;

import java.util.List;

import com.employeemanagement.entity.Employee;

public interface EmployeeServiceInterface {

	List<Employee> getAllEmployee();

	Employee createEmployeeService(Employee ee);

	String deleteEmployeeService(int id);

	Employee editEmployeeService(Employee ee);

	Employee getEmployeeById(int id);

}
