package com.employeemanagement.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.employeemanagement.dao.EmployeeDAOInterface;
import com.employeemanagement.entity.Employee;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;

@Service
@Transactional
public class Employeeervice implements EmployeeServiceInterface {
	
	@Autowired
	private EmployeeDAOInterface ed;

	@Override
	@Retry(name = "employeemanagement", fallbackMethod = "fallback")
	@CircuitBreaker(name = "employeemanagement", fallbackMethod = "fallback")
	public List<Employee> getAllEmployee() {
		// TODO Auto-generated method stub
		List<Employee> ll=ed.findAll();
		if(ll.size()>2) {
			throw new RuntimeException();
		}
		return ll;
	}
	
	public List<Employee> fallback(Throwable ex) {
		Employee t1=new Employee();
		t1.setId(100002);
		t1.setName("dummyname");
		t1.setEmail("dummy@gmail.com");
		t1.setSalary(1000.0f);
		t1.setDepartment("dummydepartment");
		
		List<Employee> ll =new ArrayList<Employee>();
		ll.add(t1);
		return ll;
	}

	@Override
	public Employee createEmployeeService(Employee ee) {
		ed.save(ee);
		return ee;
	}

	@Override
	public String deleteEmployeeService(int id) {
		ed.deleteById(id);
		return "employee deleted";
	}

	@Override
	public Employee editEmployeeService(Employee ee) {
		ed.saveAndFlush(ee);
		return ee;
	}

	@Override
	public Employee getEmployeeById(int id) {
		Optional<Employee> e1=  ed.findById(id);
		return e1.get();
	}

}
