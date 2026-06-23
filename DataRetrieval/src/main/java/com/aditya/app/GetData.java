package com.aditya.app;

import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import com.aditya.model.Student;

public class GetData {

	public static void main(String[] args)
	{
		Configuration config = null;
		SessionFactory sessionFactory = null;
		Session session = null;
		
		config = new Configuration();
		config.configure();
		config.addAnnotatedClass(Student.class);
		
		sessionFactory = config.buildSessionFactory();
		
		try 
		{
			session = sessionFactory.openSession();
			Student s = session.find(Student.class, 1);
			System.out.println(s);
		} 
		catch (HibernateException e) 
		{
			e.printStackTrace();
		}
		catch (Exception e) 
		{
			e.printStackTrace();
		}
		finally
		{
			session.close();
			sessionFactory.close();
		}
	}

}
