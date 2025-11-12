package com;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;
import javax.persistence.PersistenceException;
import javax.persistence.TypedQuery;


import antlr.collections.List;

public class EmployeeDAO {
	
		EntityManagerFactory emf=Persistence.createEntityManagerFactory("postgres");
		EntityManager em=emf.createEntityManager();
		EntityTransaction et=em.getTransaction();
	     
		//This method is for  save new employee data 
	     public void save(Employee e)
	     {
	    	 try {
	    		et.begin();
	    		em.persist(e);
	    		et.commit();
				
	    		
			} catch (PersistenceException pe) {
				// TODO: handle exception
				if(et!=null && et.isActive() )et.rollback();
				throw pe;
			}
	    	 finally {
				em.close();
			}
	     }
	     
	     //this method is for find  the data by id  from the employee database 
	     public Employee findById(int id)
	     {
	    	 try {
	    		 return em.find(Employee.class,id);
				
			} finally {
				em.close();
			}
			
	     }
	     public Employee findByNmae(String name )
	     {
	    	 try {
	    		 return em.find(Employee.class,name);
				
			} finally {
				em.close();
			}
			
	     }
	     public Employee findByEmail(String email)
	     {
	    	 try {
	    		 return em.find(Employee.class,email);
				
			} finally {
				em.close();
			}
			
	     }
	     
	     
	    //get all employee
	     public List findAll()
	     {
	    	 try {
	    		 TypedQuery<Employee> query=em.createNamedQuery("Select e from employee_info",Employee.class);
	    		 return (List) query.getResultList();
				
			} finally {
				em.close();
			}
	    	 
	     }
	     // To update Employee data 
	     public void update(Employee e)
	     {
	    	 try {
	    		 et.begin();
	    		 em.merge(e);
	    		 et.commit();
				
			} catch (PersistenceException e2) {
				// TODO: handle exception
				if(et!=null && et.isActive()) et.rollback();
				throw e2;
				
			}
	    	 finally {
				em.close();
			}
	     }
	     // to delete employee by ID
	     
	     public Boolean deleteById(int id)
	     {
	    	 try {
	    		 Employee emp=em.find(Employee.class, id);
	    		 if(emp!=null)
	    		 {
	    			 em.remove(emp);
	    			 et.commit();
	    			 return true;
	    		 }
	    		 else {
					et.rollback();
					return false;
				}
				
			} catch (Exception e) {
				// TODO: handle exception
				if(et!=null&& et.isActive()) et.rollback();
				throw e;
			}
	    	 finally {
				em.close();
			}
	     }
	
		
	

}
