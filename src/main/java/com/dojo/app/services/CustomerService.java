package com.dojo.app.services;

import java.util.List;
import java.util.Optional;

import com.dojo.app.entities.Customer;

public interface CustomerService {
	
	List<Customer> findAll();
	Optional<Customer> findById(Long id);
	Customer save(Customer customer);
}
