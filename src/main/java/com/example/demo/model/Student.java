package com.example.demo.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Student {
	private String studentRollNo;
	private String studentName;
	private String studentAddress;
	private String branch;
	private int marks;
	private String photo;

}
