package com.suma.hibernate_learning.main;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.suma.hibernate_learning.model.Student;

public class Program6 {
	public static void main(String[] args) {
		SessionFactory sessionFactory = null;
		Session session = null;

		try {
			sessionFactory = new Configuration().configure().addAnnotatedClass(Student.class).buildSessionFactory();

			session = sessionFactory.openSession();
//Transaction Begin
			Transaction transaction = session.beginTransaction();

			// CRUD
             Student s= session.find(Student.class,6);
             session.remove(s);
			// Statement
             System.out.println("Removed SucessFully");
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
