package com;
import java.beans.PersistenceDelegate;
import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class MainClass {
	public static void main(String[] args) {
		EntityManagerFactory emf=Persistence.createEntityManagerFactory("postgres");
		EntityManager em=emf.createEntityManager();
		EntityTransaction et=em.getTransaction();
		
		try {
			Employee e=new Employee();
		     e.setId(101);
		     e.setName("tanvi");
		     e.setEmail("tanvi@gmail.com");
		     e.setSalary(10000);
		     e.setDepartment("IT");
		    EmployeeDAO e1=new EmployeeDAO();
		    e1.save(e);
		    e1.findAll();
			
		} finally {
			em.close();
			emf.close();
		}
		
		
		

	     
	}

}
