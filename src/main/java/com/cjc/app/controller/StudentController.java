package com.cjc.app.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.cjc.app.model.Student;
import com.cjc.app.model.Students;
import com.cjc.app.service.StudentService;

@RestController
@RequestMapping(value = "/api")
public class StudentController {
    
	@Autowired
	private StudentService studserv;
	
	@PostMapping(value = "/addStudent", produces = {"application/json" , "application/xml"} , consumes = {"application/json" , "application/xml"})
	public Student addStudent(@RequestBody Student stu)
	{
		System.out.println("In Controller Layer :"+stu);
		
		Student dbstudent = studserv.saveStudent(stu);
		
		return dbstudent;
	}
	
	@GetMapping(value = "/getStudent/{rollno}" , produces = {"application/json" , "application/xml"})
	public Student getStudent(@PathVariable("rollno") int rollno)
	{
		System.out.println("fetching data for Student Rollno : " + rollno);
		
		Student student = studserv.getStudent(rollno);
		
		return student;
	}
	
	@GetMapping(value = "/getStudents")
	public List<Student> getAllStudents()
	{
		List<Student> list = studserv.getStudents();
		
		return list;
	}
	
	@GetMapping(value = "/getStudents-xml", consumes = {"application/xml"} , produces = {"application/xml"})
	public Students getStudents()
	{
		List<Student> list = studserv.getStudentsXml();
		
		Students students = new Students();
		students.setStulist(list);
		
		return students;
	}
	
	@DeleteMapping(value = "/deleteStudent/{rollno}")
	public String deleteStudent(@PathVariable ("rollno") int rollno)
	{
	     String msg = studserv.deleteStudent(rollno);
	     
	     return msg;
	}
	
	@PutMapping(value = "/updateStudent/{rollno}")
	public Student updateStudent(@PathVariable ("rollno") int rollno, @RequestBody Student student)
	{
		Student updatedStudent = studserv.updateStudent(rollno , student);
		
		return updatedStudent; 
	}
	
	@PatchMapping(value = "/editStudent/{rollno}")
	public Student editStudent(@PathVariable ("rollno") int rollno, @RequestBody Student student)
	{
		 Student editedStu = studserv.editStudent(rollno , student);
		 
		 return editedStu;
	}
}
