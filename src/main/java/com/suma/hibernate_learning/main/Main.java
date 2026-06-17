package com.suma.hibernate_learning.main;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.suma.hibernate_learning.model.Customer;
import com.suma.hibernate_learning.model.Customer_Details;
import com.suma.hibernate_learning.model.Orders;
import com.suma.hibernate_learning.model.Reviews;


public class Main {

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		SessionFactory sessionFactory = null;
		Session session = null;
		
		try {
			sessionFactory  = new Configuration().configure()
					.addAnnotatedClass(Customer.class)
					.addAnnotatedClass(Customer_Details.class)
					.addAnnotatedClass(Orders.class)
					.addAnnotatedClass(Reviews.class)
					.buildSessionFactory();
			
			session = sessionFactory.openSession();
//Transaction Begin
			Transaction transaction = session.beginTransaction();
			
			// CRUD (Insertion)
			
//			Customer c=new Customer(4, "Sahana");
//		     Customer_Details cd=new Customer_Details(504, "Sahana@gmail.com", 153258245)	;		
//			   c.setCustomer_details(cd);
//		   
//			 Orders o1=new Orders(607, "Waffle", 250);
//			 Orders o2=new Orders(608, "Chicken toast", 500);
//			 Orders o3=new Orders(609, "Curd Rice", 150);
//			 
//			
//			 o1.setCustomer(c);
//			 o2.setCustomer(c);
//			 o3.setCustomer(c);
//            
//             session.persist(o1);
//             session.persist(o2);
//             session.persist(o3);
//		    
//              
//			
//		Reviews r	=new Reviews(704,"Very Nice");
//		Reviews r2=new Reviews(705,"Not Bad");
//	     r.setOrders(session.get(Orders.class,601 ));
//	     r2.setOrders(session.get(Orders.class,601 ));
//	     
//	     session.persist(r);
//	     session.persist(r2);
			
			
//	Orders r3=session.get(Orders.class,601);
//List<Reviews>	li=r3.getReviews();
//for (Reviews reviews : li) {
//	System.out.println(reviews);
//}
			
		Reviews r=	session.get(Reviews.class,701);
		r.getOrders().setItem("Coffe");
	
		
			// Statement
			System.out.println("StudentAdded");
//Transaction End
			transaction.commit();
			
		} catch (Exception e) {
			e.printStackTrace();
		} 
		finally {

		    if(session != null) {
		        session.close();
		    }

		    if(sessionFactory != null) {
		        sessionFactory.close();
		    }
		}
		
	}
}