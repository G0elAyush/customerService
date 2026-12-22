package com.mydigitalbank.customerService.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "CUSTMER_DATA")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Customer{
	
	@Column(nullable = false, name = "seq")
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "customer_generator")
	@SequenceGenerator(name = "customer_generator", sequenceName = "customer_seq", allocationSize = 1)
	private long id;

	@Column(nullable = false, length = 150)
	private String userName;

	@Column(nullable = false, length = 150)
	private String email;

	@Column(name = "phone_number", length = 10, nullable = false)
    @Size(min = 10, max = 20, message = "Phone number must be between 10 and 20 characters")
    @Pattern(regexp = "^\\\\+[1-9]\\\\d{6,14}$", message = "Invalid phone number format")
    
	private String phone;

	@Column(length = 100, nullable =false)
	private String name;
			
	@Column
	private boolean verified;
	
	@Column
	private boolean enrolled;
	
}
