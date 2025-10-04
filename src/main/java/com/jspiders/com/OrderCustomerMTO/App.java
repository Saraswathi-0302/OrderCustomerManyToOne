package com.jspiders.com.OrderCustomerMTO;

import com.jspiders.com.OrderCustomerMTO.dao.Orderdao;

//import com.jspiders.com.OrderCustomerMTO.dao.Customerdao;

//import jakarta.persistence.Persistence;

//import jakarta.persistence.Persistence;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        //System.out.println( "Hello World!" );
    	//Persistence.createEntityManagerFactory("development");
    	
        //Customerdao.insertCustomer(101, "Saraswathi", "saras23@gmaail.com", "6345679870", "Sara@12");
    	Orderdao.insertOrder(1,"ORD101","Wireless Mouse",899.00,101);

    	 Orderdao.insertOrder(2,"ORD102","Bluetooth Speaker",1999.00,101);
    	 Orderdao.insertOrder(3,"ORD103","Smart Watch",4000.00,101);
    	
    }
}
