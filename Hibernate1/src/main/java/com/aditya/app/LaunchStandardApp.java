package com.aditya.app;

import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.aditya.model.Student;

public class LaunchStandardApp {

	public static void main(String[] args) {
		Configuration config = null;
		SessionFactory sessionFactory = null;
		Session session = null;
		Transaction transaction = null;
		boolean flag = false;
		
		config = new Configuration();
		config.configure();
		
		sessionFactory = config.buildSessionFactory();
		
		session = sessionFactory.openSession();
		
		Student stuent = new Student();
		stuent.setSid(3);
		stuent.setsCity("Patna");
		stuent.setsName("Aryan");
		
		try 
		{
			transaction = session.beginTransaction(); 
			session.persist(stuent);
			flag = true;
		} 
		catch(HibernateException e)
		{
			e.printStackTrace();
		}
		catch (Exception e) 
		{
			e.printStackTrace();
		}
		finally
		{
			if(flag)
			{
				transaction.commit();
			}
			else
			{
				transaction.rollback();
			}
			session.close();
			sessionFactory.close();
		}

	}

}
