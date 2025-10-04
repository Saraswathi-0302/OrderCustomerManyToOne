package com.jspiders.com.OrderCustomerMTO.dao;

import com.jspiders.com.OrderCustomerMTO.dto.Customer;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class Customerdao
{
	public static void insertCustomer(int customerid,String customername,String email,String contact,String password)
	{
		EntityManagerFactory factory=Persistence.createEntityManagerFactory("development");
		System.out.println("JPA Step 1 completed!!!");
		EntityManager manager=factory.createEntityManager();
		System.out.println("JPA Step 2 Completed!!!");
		EntityTransaction transaction=manager.getTransaction();
		System.out.println("JPA Step 3 Completed!!!");
		
		Customer customer=new Customer();
		
		customer.setCustomerid(customerid);
		customer.setCustomername(customername);
		customer.setEmail(email);
		customer.setContact(contact);
		customer.setPassword(password);
		
		
		transaction.begin();
		manager.persist(customer);
		transaction.commit();
		System.out.println("Customer Details Inserted Successfully");
	}
	
}
