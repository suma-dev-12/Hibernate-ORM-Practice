package com.suma.hibernate_learning.main;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

import com.suma.hibernate_learning.model.Student;

public class Program3 {
	public static void main(String[] args) {
		SessionFactory sessionFactory = null;
		Session session = null;

		try {
			sessionFactory = new Configuration().configure().addAnnotatedClass(Student.class).buildSessionFactory();

			session = sessionFactory.openSession();
//Transaction Begin
			Transaction transaction = session.beginTransaction();

			// CRUD(Fetching All Records)
			      String query="from Student";
			      Query query2 = session.createQuery(query);
			      List list = query2.list();
		          display(list);

			// Statement
			      System.out.println("All Records Feteched SucessFully");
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