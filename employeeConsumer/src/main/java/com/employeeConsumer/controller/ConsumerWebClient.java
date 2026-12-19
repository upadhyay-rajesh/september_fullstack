
package com.employeeConsumer.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.client.ServiceInstance;
import org.springframework.cloud.client.discovery.DiscoveryClient;
import org.springframework.cloud.client.loadbalancer.LoadBalanced;
import org.springframework.context.annotation.Bean;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.reactive.function.client.WebClient;

import com.employeeConsumer.dto.Employee;

@RestController
@CrossOrigin("*")
@RequestMapping("v1/consumer")
public class ConsumerWebClient {
	
    private WebClient webClient;

    private static final String URL =
            "/employeemanagement/v1/employees";
   
     // DiscoveryClient ds;

    // Create WebClient directly in constructor
      
   /* public ConsumerWebClient(@LoadBalanced WebClient.Builder webClientBuilder) {
    		//this.ds=ds;
    	  // List<ServiceInstance> ll =   ds.getInstances("EMPLOYEEMANAGEMENT");
    	  // ServiceInstance ss = ll.get(0);

    	   this.webClient = webClientBuilder
                   .baseUrl("http://EMPLOYEEMANAGEMENT")
                   .build();
    }*/
    public ConsumerWebClient(WebClient.Builder webClientBuilder) {
        this.webClient = webClientBuilder
                .baseUrl("http://EMPLOYEEMANAGEMENT")
                .build();
        
    }
    
    

    // GET ALL EMPLOYEES
    @GetMapping
    public ResponseEntity<List<Employee>> findAll() {

        List<Employee> employees = webClient.get()
                .uri(URL)
                .retrieve()
                .bodyToMono(
                    new ParameterizedTypeReference<List<Employee>>() {}
                )
                .block();

        return ResponseEntity.ok(employees);
    }

    // GET EMPLOYEE BY ID
    @GetMapping("/{id}")
    public ResponseEntity<Employee> findById(
            @PathVariable Long id) {

        Employee employee = webClient.get()
                .uri(URL + "/{id}", id)
                .retrieve()
                .bodyToMono(Employee.class)
                .block();

        return ResponseEntity.ok(employee);
    }

    // CREATE EMPLOYEE
    @PostMapping
    public ResponseEntity<Employee> createPost(
            @RequestBody Employee employee) {

        Employee savedEmployee = webClient.post()
                .uri(URL)
                .contentType(MediaType.APPLICATION_JSON)
                .bodyValue(employee)
                .retrieve()
                .bodyToMono(Employee.class)
                .block();

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(savedEmployee);
    }

    // UPDATE EMPLOYEE
    @PutMapping("/{id}")
    public ResponseEntity<Employee> updatePost(
            @RequestBody Employee employee,
            @PathVariable Long id) {

        Employee updatedEmployee = webClient.put()
                .uri(URL + "/{id}", id)
                .contentType(MediaType.APPLICATION_JSON)
                .bodyValue(employee)
                .retrieve()
                .bodyToMono(Employee.class)
                .block();

        return ResponseEntity.ok(updatedEmployee);
    }

    // DELETE EMPLOYEE
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deletePost(
            @PathVariable Long id) {

        String response = webClient.delete()
                .uri(URL + "/{id}", id)
                .retrieve()
                .bodyToMono(String.class)
                .block();

        return ResponseEntity.ok(response);
    }
}
