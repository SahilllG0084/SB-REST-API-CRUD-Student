package com.cjc.app.service;

import java.util.List;
import com.cjc.app.model.Student;

public interface StudentService {

	Student saveStudent(Student student);

	Student getStudent(int rollno);

	List<Student> getStudents();

	List<Student> getStudentsXml();

	String deleteStudent(int rollno);

	Student updateStudent(int rollno, Student student);

	Student editStudent(int rollno, Student student);
}
