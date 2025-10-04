package com.jspiders.com.OrderCustomerMTO.dao;

import java.time.LocalDateTime;

import com.jspiders.com.OrderCustomerMTO.dto.Customer;
import com.jspiders.com.OrderCustomerMTO.dto.Order;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class Orderdao 
{
   public static void insertOrder(int ordernumber,String orderid,String productname,double price,int customerid)
   {
      EntityManagerFactory factory=Persistence.createEntityManagerFactory("development");
      System.out.println("JPA Step 1 Completed");
      EntityManager manager=factory.createEntityManager();
      System.out.println("JPA Step 2 Completed");
      EntityTransaction transaction=manager.getTransaction();
      System.out.println("JPA Step 3 Completed");
      
      
      Customer customer=manager.find(Customer.class,customerid);
      Order order=new Order();
      
      order.setOrdernumber(ordernumber);
      order.setOrderid(orderid);
      order.setProductname(productname);
      order.setPrice(price);
      order.setLocalDateTime(LocalDateTime.now());
      order.setCustomer(customer);
      
      
      
      transaction.begin();
      manager.persist(customer);
      transaction.commit();
      System.out.println("Order Details Inserted Sucessfully");
   }
}
