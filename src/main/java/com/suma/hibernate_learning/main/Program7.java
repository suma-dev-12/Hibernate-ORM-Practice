package com.suma.hibernate_learning.main;

import java.util.ArrayList;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.suma.hibernate_learning.model.Employee;
import com.suma.hibernate_learning.model.Projects;

public class Program7 {

	public static void main(String[] args) {

		SessionFactory sessionFactory = null;
		Session session = null;

		try {
			sessionFactory = new Configuration().configure().addAnnotatedClass(Employee.class)
					.addAnnotatedClass(Projects.class).buildSessionFactory();

			session = sessionFactory.openSession();
			
            //Transaction Begin
			
			Transaction transaction = session.beginTransaction();

			// CRUD
			Employee Alex = new Employee(1, "Alex", "Alex@gmail.com");
			Employee BoB = new Employee(2, "Bob", "Bob@gmail.com");
			Employee Charli = new Employee(3, "Charli", "Charli@gmail.com");

			Projects chatgpt = new Projects(101, "Chatgpt");
			Projects claud = new Projects(102, "Claud");

			ArrayList<Employee> Chatgptproject = new ArrayList<>();
			ArrayList<Employee> Claudproject = new ArrayList<>();
			Chatgptproject.add(Alex);
			Chatgptproject.add(Charli);
			Chatgptproject.add(BoB);
			Claudproject.add(Alex);
			Claudproject.add(BoB);

			chatgpt.setEmployee(Chatgptproject);
			claud.setEmployee(Claudproject);

			session.persist(chatgpt);
			session.persist(claud);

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
}
