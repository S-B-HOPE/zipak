package com.example.demo.service;

import org.springframework.stereotype.Service;

@Service
public class JuniorStudentServiceImpl implements StudentService {

	@Override
	public String getFees() {
		// TODO Auto-generated method stub
		return "junior college fees is 75k";
	}

}
