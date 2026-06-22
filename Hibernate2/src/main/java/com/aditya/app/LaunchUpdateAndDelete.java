package com.aditya.app;

import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.aditya.model.Student;

public class LaunchUpdateAndDelete 
{

	public static void main(String[] args) 
	{
		Configuration config = null;
		SessionFactory sessionFactory = null;
		Session session = null;
		Transaction transaction = null;
		boolean flag = false;
		
		config = new Configuration();
		config.configure();
		config.addAnnotatedClass(Student.class);
		
		sessionFactory = config.buildSessionFactory();
		
		session = sessionFactory.openSession();
		
		Student student = new Student();
		student.setSid(1);
		student.setName("Satyam");
		student.setCity("Begusarai");
		student.setAge(22);
		
		try 
		{
			transaction = session.beginTransaction();
//			session.merge(student);
			session.remove(student);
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
