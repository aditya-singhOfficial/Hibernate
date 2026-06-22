package com.aditya.app;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.aditya.model.Student;

public class LaunchFirstApp {

	public static void main(String[] args) 
	{
		//Step1- Configure Object
		Configuration config = new Configuration();
		
		//Step2- Configure hibernate.cfg.xml file to Configuration Object
		config.configure();
		
		//Step3- Create SessionFactory Object
		SessionFactory sessionFactory = config.buildSessionFactory();
		
		//Step4- Get the session Object from Session Factory
		Session session = sessionFactory.openSession();
		
		//Step5- Begin the Transaction within session
		Transaction transaction = session.beginTransaction();
		
		Student student = new Student();
		
		student.setSid(2);
		student.setsName("Satyam");
		student.setsCity("Bhopal");
		
		//Step6- Perform Operation
		session.persist(student);
		
		//Step7- Performing Transaction Operations
		transaction.commit();
		
		//Step8- Close the session
		session.close();
		sessionFactory.close();
	}

}
