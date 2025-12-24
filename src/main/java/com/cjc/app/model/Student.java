package com.cjc.app.model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.xml.bind.annotation.XmlRootElement;
import org.hibernate.annotations.DynamicUpdate;

@XmlRootElement
@Entity
@DynamicUpdate
@Table(name = "STUDENT_DTLS")
public class Student {
    
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "STUDENT_ROLLNO")
	private Integer rollno;
	
	@Column(name = "STUDENT_NAME")
	private String name;
	
	@Column(name = "STUDENT_GRADE")
	private String grade;
	
	@Column(name = "STUDENT_MARKS")
	private Float marks;
	
	public Student() {
		// TODO Auto-generated constructor stub
	}

	public Student(Integer rollno, String name, String grade, Float marks) {
		super();
		this.rollno = rollno;
		this.name = name;
		this.grade = grade;
		this.marks = marks;
	}

	public Integer getRollno() {
		return rollno;
	}

	public void setRollno(Integer rollno) {
		this.rollno = rollno;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getGrade() {
		return grade;
	}

	public void setGrade(String grade) {
		this.grade = grade;
	}

	public Float getMarks() {
		return marks;
	}

	public void setMarks(Float marks) {
		this.marks = marks;
	}

	@Override
	public String toString() {
		return "Student [rollno=" + rollno + ", name=" + name + ", grade=" + grade + ", marks=" + marks + "]";
	}
}
