package com.suma.hibernate_learning.main;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.suma.hibernate_learning.model.Student;

public class Program5 {
	
	public static void main(String [] args) {
		SessionFactory sessionFactory = null;
		Session session = null;
		
		try {
			sessionFactory = new Configuration().configure().addAnnotatedClass(Student.class).buildSessionFactory();
			
			session = sessionFactory.openSession();
//Transaction Begin
			Transaction transaction = session.beginTransaction();
			
			// CRUD
			Student student = new Student(3, "suma");
			session.merge(student);
			
			// Statement
			System.out.println("ProcessCompleted");
//Transaction End
			transaction.commit();
			
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			session.close();
			sessionFactory.close();
			
		}
		
	}

}
