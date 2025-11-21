package com.dojo.app.controllers;

import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.dojo.app.entities.Customer;
import com.dojo.app.services.CustomerService;

@RestController
@RequestMapping("customer")
public class CustomerController {
	private Logger logger = LoggerFactory.getLogger(CustomerController.class);
	private CustomerService service;

	public CustomerController(CustomerService service) {
		this.service = service;
	}

	@GetMapping("all")
	public ResponseEntity<List<Customer>> findAll() {
		logger.info("Clientes : "+service.findAll().toString());
		return ResponseEntity.ok(service.findAll());
	}

	@GetMapping("/{id}")
	public ResponseEntity<?> findById(@PathVariable Long id) {
		Optional<Customer> optionalCustomer =service.findById(id);
		if(optionalCustomer.isPresent()) {
			logger.info("Cliente : "+optionalCustomer.get());
			return ResponseEntity.ok(optionalCustomer.get());
		}
			logger.info("Cliente con id: "+id+" no encontrado!");
		return ResponseEntity.status(HttpStatus.NOT_FOUND)
				.body(Collections.singletonMap("Customer","No encontrado"));
	}

	@PostMapping
	public ResponseEntity<Customer> save(@RequestBody Customer customer) {
		return ResponseEntity.ok(service.save(customer));
	}

}
