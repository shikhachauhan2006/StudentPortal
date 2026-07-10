package net.javaguides.hibernate;

import java.util.List;

import net.javaguides.hibernate.dao.StudentDao;
import net.javaguides.hibernate.model.StudentEntity;

public class Application {
	
	public static void main(String[] args) {
		StudentDao studentdao=new StudentDao();
		StudentEntity student=new StudentEntity("Diya","Thakur","diyathakur@gmail.com");  
	    
		
		studentdao.saveStudent(student);
		
		
		student.setFirstname("Siya");
		studentdao.UpdateStudent(student);
		
		
		
		
		StudentEntity student2=studentdao.getStudentById(student.getId());
		
		
		List<StudentEntity> students=studentdao.getAllStudents();
		students.forEach(student1 -> System.out.println(student1.getId()));
		
		
	     studentdao.deleteStudent(student.getId());
	
		
		
		
		
	}
	

}
