package com.suma.hibernate_learning.main;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.suma.hibernate_learning.model.Student;

public class Program4 {
	public static void main(String[] args) {
          SessionFactory sessionFactory = null;
		Session session = null;
		
		try {
			sessionFactory = new Configuration().configure().addAnnotatedClass(Student.class).buildSessionFactory();
			
			session = sessionFactory.openSession();
//Transaction Begin
			Transaction transaction = session.beginTransaction();
			
			// CRUD(select based on Conditon)
			String query="from Student s where s.name like 's%'";
			List list = session.createQuery(query).list();
			display(list);
			
			// Statement
//Transaction End
			transaction.commit();
			
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			session.close();
			sessionFactory.close();
			
		}
	}

	private static void display(List list) {
		for (Object student : list) {
			System.out.println(student);
			
		}
		
	}
}