package com.example.demo.repository;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.jspecify.annotations.Nullable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.namedparam.BeanPropertySqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.GetMapping;

import com.example.demo.model.Student;

@Repository
public class StudentRepository {

	@Autowired
	NamedParameterJdbcTemplate jdbcTemplate;

	public String addStudentData(Student student) throws IOException {
		String SQL = "insert into student_data values(:studentRollNo,:studentName,:studentAddress,:marks,:photo,:branch)";
		Map<String, Object> map = new HashMap<>();
		map.put("studentRollNo", student.getStudentRollNo());
		map.put("studentName", student.getStudentName());
		map.put("studentAddress", student.getStudentAddress());
		map.put("marks", student.getMarks());
		map.put("branch", student.getBranch());
		map.put("photo", student.getPhoto() != null ? readImageBytes(student.getPhoto()) : null);
		int update = jdbcTemplate.update(SQL, map);
		if (update > 0) {
			return "inserted successfully";
		}
		return "Inserting Failed";
	}

	public List<Student> getAllStudents() {
		String SQL = "SELECT * FROM student_data";
		return jdbcTemplate.query(SQL, new BeanPropertyRowMapper(Student.class));
	}

	public Student getStudentByRollNO(String studentRollNo) {
		String SQL = "SELECT * FROM student_data where studentRollNo=:studentRollNo";
		Map<String, Object> maps = new HashMap<>();
		maps.put("studentRollNo", studentRollNo);
		return jdbcTemplate.queryForObject(SQL, maps, new BeanPropertyRowMapper<>(Student.class));

	}

	public String updateDataByRoll(Student student) {
		String check = "Select COUNT(*) from student_data where studentRollNo=:studentRollNo";
		Map<String, Object> select = new HashMap<>();
		select.put("studentRollNo", student.getStudentRollNo());

		Integer count = jdbcTemplate.queryForObject(check, select, Integer.class);
		if (count == null || count == 0) {
			return "Student not Found for rollNo: " + student.getStudentRollNo();
		}
		String updateSQL = "update student_data set studentName=:studentName," + "studentAddress=:studentAddress,"
				+ " marks=:marks," + "branch=:branch," + "photo=:photo" + " where studentRollNo=:studentRollNo";
		Map<String, Object> map = new HashMap<>();
		map.put("studentRollNo", student.getStudentRollNo());
		map.put("studentName", student.getStudentName());
		map.put("studentAddress", student.getStudentAddress());
		map.put("marks", student.getMarks());
		map.put("branch", student.getBranch());
		map.put("photo", student.getPhoto() != null ? readImageBytes(student.getPhoto()) : null);
		int update = jdbcTemplate.update(updateSQL, map);
		return update > 0 ? "Student Updated Successfully " : "Updated failed";
	}

	public String deleteStudentByRollno(String roll) {
		String SQL = "delete from student_data where studentRollNo=:studentRollNo";
		Map<String, Object> maps = new HashMap<>();
		maps.put("studentRollNo", roll);
		int delete = jdbcTemplate.update(SQL, maps);
		if (delete > 0) {
			return "deleted Successfully :" + roll;
		} else {
			return "Delete Failed" + roll;
		}
	}

	private byte[] readImageBytes(String path) {
		try {
			return Files.readAllBytes(Paths.get(path)); // Java NIO, secure for Java 21
		} catch (Exception e) {
			throw new RuntimeException("Failed to read image: " + path, e);
		}
	}
}
