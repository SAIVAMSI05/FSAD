package com.klef.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.klef.model.Student;
import com.klef.repository.StudentRepository;
@Service
public class StudentServiceImpl implements StudentService
{
	@Autowired
private StudentRepository  repository;
	@Override
	public String addStudent(Student s) {
		repository.save(s);
		return "Student Added Successfully";
	}

	@Override
	public List<Student> viewAllStudents()
	{
		return repository.findAll();
	}

}
