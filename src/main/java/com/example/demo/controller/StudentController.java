package com.example.demo.controller;

import java.io.IOException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.model.Student;
import com.example.demo.service.StudentService;

@RestController
@RequestMapping("/students")
public class StudentController {
	@Autowired
	private StudentService service;

	@PostMapping("/save")
	public String addStudent(@RequestBody Student student) throws IOException {
		return service.createStudent(student);
	}

	@GetMapping("/{rollno}")
	public Student getStudentByRollNo(@PathVariable String rollno) {
		return service.getStudentByRollNo(rollno);
	}

	@GetMapping
	public List<Student> getAllStudentDetails() {
		return service.getAllStudentData();
	}

	@PutMapping("/updatebyroll/{roll}")
	public String updateByRoll(@RequestBody Student student, @PathVariable String roll) {
		student.setStudentRollNo(roll);
		return service.updateByRoll(student);
	}

	@DeleteMapping("/deleteByRoll/{roll}")
	public String deleteByRoll(@PathVariable String roll) {
		return service.deleteStudentByRoll(roll);
	}
}