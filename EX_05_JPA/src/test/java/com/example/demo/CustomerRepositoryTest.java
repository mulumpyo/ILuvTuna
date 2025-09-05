package com.example.demo;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.example.demo.domain.Customer;
import com.example.demo.repository.CustomerRepository;

@SpringBootTest
public class CustomerRepositoryTest {

	@Autowired
	CustomerRepository cr;
	
//	@Test
	public void list() {
		List<Customer> list = cr.findAll();
		list.forEach(System.out::println);
	}
	
//	@Test
	public void get() {
		Customer customer = cr.findById(1L).get();
		System.out.println(customer);
	}
	
//	@Test
	public void delete() {
		
		Customer customer = cr.findById(1L).get();
		cr.delete(customer);
	}
	
//	@Test
	public void insert() {
		Customer customer = new Customer("kim", "010-2222-3333");
		cr.save(customer);
		cr.findAll().forEach(System.out::println);
	}
	
//	@Test
	public void update() {
		Customer customer = cr.findById(1L).get();
		customer.setName("김대환");
		cr.save(customer);
		customer = cr.findById(1L).get();
		System.out.println(customer);
	}
	
//	@Test
	public void search() {
		cr
		.findByNameLike("%a%")
		.forEach(System.out::println);
	}
	
	@Test
	public void findPhone() {
		cr
		.findByPhone("1")
		.forEach(System.out::println);
	}
	
}
