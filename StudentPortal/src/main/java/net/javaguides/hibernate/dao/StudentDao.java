package net.javaguides.hibernate.dao;

import java.util.List;
import org.hibernate.Session;
import org.hibernate.Transaction;


import net.javaguides.hibernate.model.StudentEntity;
import net.javaguides.hibernate.util.HibernateUtil;

public class StudentDao {
	
	public void saveStudent(StudentEntity student) {
		Transaction transaction=null;
		
		try(Session session=HibernateUtil.getSessionFactory().openSession()){
			
			transaction=session.beginTransaction();
			
			session.save(student);
			transaction.commit();
			
		}catch(Exception e) {
			if(transaction!=null) {
				transaction.rollback();
				
			}}
		}
		public void UpdateStudent(StudentEntity student) {
			Transaction transaction=null;
			
			try(Session session=HibernateUtil.getSessionFactory().openSession()){
				
				transaction=session.beginTransaction();
				session.saveOrUpdate(student);
				transaction.commit();
				
			}catch(Exception e) {
				if(transaction!=null) {
					transaction.rollback();
				}
				}
			}
			public StudentEntity getStudentById(int id) {
				Transaction transaction=null;
				StudentEntity student=null;
				
				try(Session session=HibernateUtil.getSessionFactory().openSession()){
					
					transaction=session.beginTransaction();
					student=session.get(StudentEntity.class,id);
					transaction.commit();
					
				}catch(Exception e) {
					if(transaction!=null) {
						transaction.rollback();
						
					}
				}return student;
							
			
				
		
		
		
		
	}
			@SuppressWarnings("unchecked")
			public  List<StudentEntity> getAllStudents() {
				Transaction transaction=null;
					List<StudentEntity> students=null;
					
				
				
				
				try(Session session=HibernateUtil.getSessionFactory().openSession()){
					
					transaction=session.beginTransaction();
					students=session.createQuery("from StudentEntity").list();
				
					transaction.commit();
					
				}catch(Exception e) {
					if(transaction!=null) {
						transaction.rollback();
						
					}
				} return students;
							
			
				
		
		
		
		
	}
			
			public void deleteStudent(int id) {
				Transaction transaction=null;
				StudentEntity student=null;
				
				try(Session session=HibernateUtil.getSessionFactory().openSession()){
					
					transaction=session.beginTransaction();
					student=session.get(StudentEntity.class,id);
					
					session.delete(student);
					transaction.commit();
					
				}catch(Exception e) {
					if(transaction!=null) {
						transaction.rollback();
						
					}}}}
				
	
	
	

			
