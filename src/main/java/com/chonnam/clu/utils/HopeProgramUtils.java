package com.chonnam.clu.utils;

import java.util.List;

import com.chonnam.clu.program.models.ProgramApplyHopeProgram;
import com.chonnam.clu.program.models.StudentHopeProgram;

public class HopeProgramUtils {	
	
	//학생 참여 희망 프로그램(or 프로그램 신청 학생 참여 희망프로그램)선택 여부 값을 프로그램 목록 리스트 (프로그램(하))에 반환
	//인수(gub) student : 학생 참여 희망 프록그램, programapply : 프로그램 신청 학생 참여 희망프로그램
	public static <T> String makeHopeProgramList(String gub, List<T> hopePrograms) {
	    
		String listString = "";

    	for (int i = 0; i < hopePrograms.size(); i++) {
    		if("programapply".equals(gub)) {
    			ProgramApplyHopeProgram programApplyHopeProgram = (ProgramApplyHopeProgram) hopePrograms.get(i);
    			if(programApplyHopeProgram.getValue() == 1) {    				
    				listString += (programApplyHopeProgram.getProgramApplyHopeProgram().getName() + ",");		
    			}
    		} else {    			
    			StudentHopeProgram studentHopeProgram = (StudentHopeProgram) hopePrograms.get(i);
    			if(studentHopeProgram.getValue() == 1) {    				
    				listString += (studentHopeProgram.getHopeProgram().getName() + ",");			
    			}
    			
    		}
		}
    	//끝의 , 제거
    	if(listString.length() > 0) {    		
    		listString = listString.substring(0,listString.length()-1);
    	}
    	//System.out.println("listString : " + listString); 	
    	
    	return listString;
    }
}
