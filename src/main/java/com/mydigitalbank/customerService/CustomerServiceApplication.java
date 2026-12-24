package com.mydigitalbank.customerService;

import java.util.List;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

import com.mydigitalbank.customerService.entity.Customer;
import com.mydigitalbank.customerService.repository.CustomerServiceRepository;

@SpringBootApplication
public class CustomerServiceApplication {
	
	
	private static CustomerServiceRepository repo;

	public CustomerServiceApplication(CustomerServiceRepository rep) {
		super();
		repo = rep;
	}
	
	public static void main(String[] args) {
		SpringApplication.run(CustomerServiceApplication.class, args);
		
		Pageable pageableRef = Pageable.ofSize(5);
		Page<Customer> customerPage = repo.findAll(pageableRef);
		List<Customer> customers = customerPage.getContent();
		customers.forEach(ct -> System.out.println(ct));
		
		//PageRequest pageRequest = PageRequest.of(1, 10, null, args)
	}

}
