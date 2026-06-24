package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.service.StudentService;

@RestController
public class StudentControlller {

	@Autowired
	@Qualifier("collegeStudentServiceImpl")
	StudentService ss1;

	@Autowired
	@Qualifier("schoolStudentServiceImpl")
	StudentService ss2;

	@Autowired
	@Qualifier("juniorStudentServiceImpl")
	StudentService ss3;

	@GetMapping("fees/{type}")
	String getFees(@PathVariable String type) {

		if (type.equals("school")) {

			return ss1.getFees();

		}

		if (type.equals("college")) {

			return ss2.getFees();

		}

		if (type.equals("junior")) {

			return ss3.getFees();
		}

		return null;

	}

}
