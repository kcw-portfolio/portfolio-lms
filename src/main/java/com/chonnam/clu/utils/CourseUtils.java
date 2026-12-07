package com.chonnam.clu.utils;

import java.util.ArrayList;
import java.util.List;


public class CourseUtils {
	
	//지원과정(트랙) - 반환 (type : 0-seq, 1-code , 2-name 
    public static String makeCourseString(String oriStr, int inType, int outType) {
    	
    	String rtncourseSeq=null;
    	String rtncourseCode=null;
    	String rtncourseName=null;
    	
    	List<String> courseSeq = null;
    	List<String> courseCode = null;
    	List<String> courseName = null;
    	
    	String rtnString ="";
    	try {
    		
    		String[] courseArray = oriStr.split(",");
    		courseSeq = new ArrayList<String>();
    		courseCode = new ArrayList<String>();
    		courseName = new ArrayList<String>();
    		
    		for (int i = 0; i < courseArray.length; i++) {
    			
				switch (courseArray[i]) {
				case "1":
					courseSeq.add("1");
					courseCode.add("I");
					courseName.add("ICT");
					break;
				case "2":
					courseSeq.add("2");
					courseCode.add("E");
					courseName.add("에너지");
					break;
				case "3":
					courseSeq.add("3");
					courseCode.add("A");
					courseName.add("농생명");
					break;
				case "4":
					courseSeq.add("4");
					courseCode.add("C");
					courseName.add("도시재생");
					break;
				case "5":
					courseSeq.add("5");
					courseCode.add("W");
					courseName.add("공통");
					break;
				case "I":
					courseSeq.add("1");
					courseCode.add("I");
					courseName.add("ICT");
					break;
				case "E":
					courseSeq.add("2");
					courseCode.add("E");
					courseName.add("에너지");
					break;
				case "A":
					courseSeq.add("3");
					courseCode.add("A");
					courseName.add("농생명");
					break;
				case "C":
					courseSeq.add("4");
					courseCode.add("C");
					courseName.add("도시재생");
					break;
				case "W":
					courseSeq.add("5");
					courseCode.add("W");
					courseName.add("공통");
					break;
				case "ICT":
					courseSeq.add("1");
					courseCode.add("I");
					courseName.add("ICT");
					break;
				case "에너지":
					courseSeq.add("2");
					courseCode.add("E");
					courseName.add("에너지");
					break;
				case "농생명":
					courseSeq.add("3");
					courseCode.add("A");
					courseName.add("농생명");
					break;
				case "도시재생":
					courseSeq.add("4");
					courseCode.add("C");
					courseName.add("도시재생");
					break;
				case "공통":
					courseSeq.add("5");
					courseCode.add("W");
					courseName.add("공통");
					break;
				default:
					courseSeq.add("1");
					courseCode.add("I");
					courseName.add("ICT");
					break;
				}
    			
			}
    		rtncourseSeq = String.join("," , courseSeq);
    		rtncourseCode = String.join("," , courseCode);
    		rtncourseName = String.join("," , courseName);
    		
    		switch (outType) {
			case 0:
				rtnString = rtncourseSeq;
				break;
				
			case 1:
				rtnString = rtncourseCode;		
				break;
							
			case 2:
				rtnString = rtncourseName;
				break;

			default:
				rtnString = rtncourseSeq;
				break;
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
    	
    	return rtnString;
    }

}
