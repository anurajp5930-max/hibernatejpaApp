package com.luminar;

import java.util.List;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class TeacherApp {

	public static void main(String[] args) {
		//Create  EntityMnaagerFactory
		EntityManagerFactory emf = 
				Persistence.createEntityManagerFactory("jpademo");
		//Create EntityManager
		EntityManager em = emf.createEntityManager();
		
//		//Begin Transaction
//		em.getTransaction().begin();
		
		//Create Teacher Object
//		Teacher teacher = new Teacher();
//		teacher.setId(3);
//		teacher.setName("Albin");
//		teacher.setSalary(23.5f);
//		
//		//save object
//		em.persist(teacher);
//		//commit Transaction
//		em.getTransaction().commit();
//		//close resource
//		em.clear();
//		emf.close();
//		
//		System.out.println("Teacher saved successfully");
		
		//read
		List<Teacher> teachers = em.createQuery(
			    "SELECT t FROM Teacher t", Teacher.class
			).getResultList();

			for (Teacher t : teachers) {
			    System.out.println(t.getId());
			    System.out.println(t.getName());
			    System.out.println(t.getSalary());
			}
			
		//Update

			EntityTransaction tx = em.getTransaction();

			tx.begin();

			Teacher t = em.find(Teacher.class, 1);

			if (t != null) {
			    t.setName("Anuraj");
			    t.setSalary(30000);

			    tx.commit();
			    System.out.println("Teacher updated");
			} else {
			    tx.rollback();
			    System.out.println("Teacher not found");
			}

		
		//Delete
			
			

			tx.begin();

			 t = em.find(Teacher.class, 1);

			if (t != null) {
			    em.remove(t);
			    tx.commit();
			    System.out.println("Teacher deleted");
			} else {
			    tx.rollback();
			    System.out.println("Teacher not found");
			}

			em.close();

	}

}
