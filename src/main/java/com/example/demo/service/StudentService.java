package com.example.demo.service;

import java.io.IOException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.model.Student;
import com.example.demo.repository.StudentRepository;

@Service
public class StudentService {

	@Autowired
	private StudentRepository repository;

	public String createStudent(Student student) throws IOException {
		return repository.addStudentData(student);
	}

	public List<Student> getAllStudentData() {
		return repository.getAllStudents();
	}

	public String updateByRoll(Student student) {
		return repository.updateDataByRoll(student);
	}

	public String deleteStudentByRoll(String roll) {
		return repository.deleteStudentByRollno(roll);
	}

	public Student getStudentByRollNo(String rollno) {
		return repository.getStudentByRollNO(rollno);
	}
}
