package com.klef.service;

import java.util.List;

import com.klef.model.Student;

public interface StudentService 
{
 public String addStudent(Student s);
 public List<Student> viewAllStudents();
	
}
