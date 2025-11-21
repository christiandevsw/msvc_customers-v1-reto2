package com.dojo.app.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.dojo.app.entities.Customer;

public interface CustomerRepository extends JpaRepository<Customer, Long>{

}
