package com.cjc.app.serviceimpl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.cjc.app.model.Student;
import com.cjc.app.repository.StudentRepository;
import com.cjc.app.service.StudentService;

@Service
public class StudentServiceImpl implements StudentService {
     
	@Autowired
	private StudentRepository studrepo;

	@Override
	public Student saveStudent(Student student) {
		
		System.out.println("In Service Layer :"+student);
		
		Student dbstud = studrepo.save(student);
		
		return dbstud;
	}

	@Override
	public Student getStudent(int rollno) {
		
		if(studrepo.existsById(rollno))
		{
			Student student = studrepo.findById(rollno).get();
			
			return student;
		}
		
		return null;
	}

	@Override
	public List<Student> getStudents() {
		
		List<Student> list = studrepo.findAll();
		
		return list;
	}

	@Override
	public List<Student> getStudentsXml() {
		
		List<Student> list = studrepo.findAll();
		
		return list;
	}

	@Override
	public String deleteStudent(int rollno) {
		
		String msg = "";
		
		if(studrepo.existsById(rollno))
		{
			 studrepo.deleteById(rollno);
			 
			 msg = "Students Record Deleted Successfully For Given Rollno :"+rollno;
			 
			 return msg;
		}		
		msg = "Not Found Student For Given Rollno :"+rollno;
		
		return msg;
	}

	@Override
	public Student updateStudent(int rollno, Student student) {
		
		if(studrepo.existsById(rollno))
		{
		   Student dbstu = studrepo.findById(rollno).get();
		   
		   dbstu.setName(student.getName());
		   dbstu.setGrade(student.getGrade());
		   dbstu.setMarks(student.getMarks());
		   
		   Student savedStu = studrepo.save(dbstu);
		   
		   return savedStu;		   			 
		}
		return null;
	}

	@Override
	public Student editStudent(int rollno, Student student) {
		
		if(studrepo.existsById(rollno))
		{
			 Student dbstu = studrepo.findById(rollno).get();
			 
			 if(student.getName() != null)
			 {
				 dbstu.setName(student.getName());
			 }
			 
			 if(student.getGrade() != null)
			 {
				 dbstu.setGrade(student.getGrade());
			 }
			 
			 if(student.getMarks() != null)
			 {
				 dbstu.setMarks(student.getMarks());
			 }
			 
			 Student savedStu = studrepo.save(dbstu);
			 	
			 return savedStu;
		}
		
		return null;
	}	
}
