package com.dojo.app.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.dojo.app.entities.Customer;
import com.dojo.app.repository.CustomerRepository;

@Service
public class CustomerServiceImpl implements CustomerService{
	private CustomerRepository repository;
	public CustomerServiceImpl(CustomerRepository repository) {
		this.repository = repository;
	}

	@Override
	public List<Customer> findAll() {
		return repository.findAll();
	}

	@Override
	public Optional<Customer> findById(Long id) {
		return repository.findById(id);
	}

	@Override
	public Customer save(Customer customer) {
		return repository.save(customer);
	}

}
