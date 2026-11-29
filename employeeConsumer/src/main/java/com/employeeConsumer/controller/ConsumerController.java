package com.employeeConsumer.controller;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import com.employeeConsumer.dto.Employee;

@RestController
@CrossOrigin("*")
@RequestMapping("v1/consumer1")
public class ConsumerController {
	
	@GetMapping
	public List<Employee> findAll1(){
		RestTemplate rt=new RestTemplate();
		
	List<Employee> ee=	rt.getForObject("http://localhost:12000/employeemanagement/v1/employees", List.class);
	return ee;
	}
	
	@GetMapping("/{id}")
	public Employee findById1(@PathVariable String id){
		RestTemplate rt=new RestTemplate();
		
	Employee ee=	rt.getForObject("http://localhost:12000/employeemanagement/v1/employees/"+id, Employee.class);
	return ee;
	}
	
	@PostMapping
	public String createPost1(@RequestBody Employee ee) {
		RestTemplate restTemplate = new RestTemplate();
		String response = restTemplate.postForObject("http://localhost:12000/employeemanagement/v1/employees", ee, String.class);
		return response;
	}

	@PutMapping("/{id}")
	public String updatePost1(@RequestBody Employee ee, @PathVariable String id) {

		RestTemplate restTemplate = new RestTemplate();
		restTemplate.put("http://localhost:12000/employeemanagement/v1/employees" + id, ee);
		return "record updated";
	}

	@DeleteMapping("/{id}")
	public String deletePost1(@PathVariable String id) {
		
		RestTemplate restTemplate = new RestTemplate();
		restTemplate.delete("http://localhost:12000/employeemanagement/v1/employees" + id);

		return "deleted";
	}

}
