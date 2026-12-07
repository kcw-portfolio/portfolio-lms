package com.chonnam.clu.utils;

import org.mindrot.jbcrypt.BCrypt;

import com.chonnam.clu.program.models.Staff;
import com.chonnam.clu.program.models.Student;

public class BCryptHelper {
	
	private String encrtpy(String password){
		return BCrypt.hashpw(password, BCrypt.gensalt());
	}
	
	public Student SetStudentPW(Student student) {
		BCryptHelper bCryptHelper = new BCryptHelper();
    	String cryptPW = bCryptHelper.encrtpy(student.getPassword());		
    	student.setPassword(cryptPW);		
		return student;
	}
	
	public Staff SetStaffPW(Staff staff) {
		BCryptHelper bCryptHelper = new BCryptHelper();
    	String cryptPW = bCryptHelper.encrtpy(staff.getPassword());		
    	staff.setPassword(cryptPW);		
		return staff;
	}
	
	public boolean isMatch(String password, String hashed) {
		return BCrypt.checkpw(password, hashed);
	}

	public String encrypt(String password){
		return BCrypt.hashpw(password,BCrypt.gensalt());
	}
}
