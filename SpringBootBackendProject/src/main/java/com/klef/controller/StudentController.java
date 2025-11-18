package com.klef.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.klef.model.Student;
import com.klef.service.StudentService;

@RestController
@RequestMapping("studentapi")
public class StudentController
{
	@Autowired
	private StudentService service;
	
	@GetMapping("/")
	public String studenthome() 
	{
		return "Student Controller Home Page";
	}
	@GetMapping("/viewall")
	public ResponseEntity<?>   viewallstudents()
	{
		List<Student> students = service.viewAllStudents();
		if (students.size()>0) {
			return ResponseEntity.status(200).body(students);
		}
		else {
			return ResponseEntity.status(HttpStatus.NO_CONTENT).body("Student Data Not Found");
			//204 not found  
		}
	}
}
