package com.Kodnest.seventhHibernate;

import java.util.ArrayList;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
    	Department department = new Department("IT", "5th Floor");
    	
    	Employee employee1 = new Employee("Chinmay", "99999", department);
    	Employee employee2 = new Employee("Parineeth", "89999", department);
    	Employee employee3 = new Employee("Araghya", "79999", department);
    	Employee employee4 = new Employee("Kumar", "69999", department);
    	
    	List<Employee> empList = new  ArrayList<>();
    	empList.add(employee1);
    	empList.add(employee2);
    	empList.add(employee3);
    	empList.add(employee4);
    	
    	department.setEmployees(empList);

    	
    	//Step1: Load the configuration
     	//Step2: Create SessionFactory
     	SessionFactory factory = new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();
     	
     	//Step3: Open Session
     	Session session = factory.openSession();
     	
     	//Step4: Begin Transaction
     	Transaction transaction = session.beginTransaction();
     	
     	//Step5: persist operation
     	session.persist(department);

     	//Step6: Commit Transaction  
     	transaction.commit();
     	
     	//Step7: Close Session and SessionFactory
     	session.close();
     	
     	factory.close();
    }
}
