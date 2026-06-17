package com.suma.hibernate_learning.main;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

import com.suma.hibernate_learning.model.Student;

@SuppressWarnings("unused")
public class Program2 {

	public static void main(String[] args) {
		SessionFactory sessionFactory = null;
		Session session = null;

		try {
			sessionFactory = new Configuration().configure().addAnnotatedClass(Student.class).buildSessionFactory();

			session = sessionFactory.openSession();
//Transaction Begin
			Transaction transaction = session.beginTransaction();

			// CRUD (Select single Record)
			Student student = session.find(Student.class, 2);
			System.out.println(student);

			// Statement
			System.out.println("Record Fetched SucessFully");
			// Transaction End
			transaction.commit();

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			session.close();
			sessionFactory.close();

		}
	}
}