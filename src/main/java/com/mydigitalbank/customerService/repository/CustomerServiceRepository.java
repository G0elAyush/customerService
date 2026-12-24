package com.mydigitalbank.customerService.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mydigitalbank.customerService.entity.Customer;

public interface CustomerServiceRepository extends JpaRepository<Customer, Integer> {
	
	

}
