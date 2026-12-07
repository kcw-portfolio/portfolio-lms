package com.chonnam.clu.utils;

import java.util.ArrayList;
import java.util.List;


public class UniversityUtils {
	
	//지원과정(트랙) - 반환 (type : 0-seq, 1-code , 2-name, 3-alias )
    public static String makeUniversityString(String oriStr, int inType, int outType) {
    	
    	String rtnUniversitySeq=null;
    	String rtnUniversityCode=null;
    	String rtnUniversityName=null;
    	String rtnUniversityAlias=null;
    	
    	List<String> universitySeq = null;
    	List<String> universityCode = null;
    	List<String> universityName = null;
    	List<String> universityAlias = null;
    	
    	String rtnString ="";
    	try {
    		
    		String[] universityArray = oriStr.split(",");
    		universitySeq = new ArrayList<String>();
    		universityCode = new ArrayList<String>();
    		universityName = new ArrayList<String>();
    		universityAlias = new ArrayList<String>();
    		
    		for (int i = 0; i < universityArray.length; i++) {
    			
				switch (universityArray[i]) {
				case "1":
					universitySeq.add("1");
					universityCode.add("DS");
					universityName.add("동신대학교");
					universityAlias.add("동신대");
					break;
				case "2":
					universitySeq.add("2");
					universityCode.add("MP");
					universityName.add("목포대학교");
					universityAlias.add("목포대");
					break;
				case "3":
					universitySeq.add("3");
					universityCode.add("SC");
					universityName.add("순천대학교");
					universityAlias.add("순천대");
					break;
				case "4":
					universitySeq.add("4");
					universityCode.add("CN");
					universityName.add("전남대학교");
					universityAlias.add("전남대");
					break;
				case "5":
					universitySeq.add("5");
					universityCode.add("HN");
					universityName.add("호남대학교");
					universityAlias.add("호남대");
					break;
				case "6":
					universitySeq.add("6");
					universityCode.add("CS");
					universityName.add("조선대학교");
					universityAlias.add("조선대");
					break;
				case "7":
					universitySeq.add("7");
					universityCode.add("GJ");
					universityName.add("광주대학교");
					universityAlias.add("광주대");
					break;
				case "DS":
					universitySeq.add("1");
					universityCode.add("DS");
					universityName.add("동신대학교");
					universityAlias.add("동신대");
					break;
				case "MP":
					universitySeq.add("2");
					universityCode.add("MP");
					universityName.add("목포대학교");
					universityAlias.add("목포대");
					break;
				case "SC":
					universitySeq.add("3");
					universityCode.add("SC");
					universityName.add("순천대학교");
					universityAlias.add("순천대");
					break;
				case "CN":
					universitySeq.add("4");
					universityCode.add("CN");
					universityName.add("전남대학교");
					universityAlias.add("전남대");
					break;
				case "HN":
					universitySeq.add("5");
					universityCode.add("HN");
					universityName.add("호남대학교");
					universityAlias.add("호남대");
					break;
				case "CS":
					universitySeq.add("6");
					universityCode.add("CS");
					universityName.add("조선대학교");
					universityAlias.add("조선대");
					break;
				case "GJ":
					universitySeq.add("7");
					universityCode.add("GJ");
					universityName.add("광주대학교");
					universityAlias.add("광주대");
					break;
				case "동신대학교":
					universitySeq.add("1");
					universityCode.add("I");
					universityName.add("ICT");
					universityAlias.add("동신대");
					break;
				case "목포대학교":
					universitySeq.add("2");
					universityCode.add("MP");
					universityName.add("목포대학교");
					universityAlias.add("목포대");
					break;
				case "순천대학교":
					universitySeq.add("3");
					universityCode.add("SC");
					universityName.add("순천대학교");
					universityAlias.add("순천대");
					break;
				case "전남대학교":
					universitySeq.add("4");
					universityCode.add("CN");
					universityName.add("전남대학교");
					universityAlias.add("전남대");
					break;
				case "호남대학교":
					universitySeq.add("5");
					universityCode.add("HN");
					universityName.add("호남대학교");
					universityAlias.add("호남대");
					break;
				case "조선대학교":
					universitySeq.add("6");
					universityCode.add("CS");
					universityName.add("조선대학교");
					universityAlias.add("조선대");
					break;
				case "광주대학교":
					universitySeq.add("7");
					universityCode.add("GJ");
					universityName.add("광주대학교");
					universityAlias.add("광주대");
					break;
				case "동신대":
					universitySeq.add("1");
					universityCode.add("I");
					universityName.add("ICT");
					universityAlias.add("동신대");
					break;
				case "목포대":
					universitySeq.add("2");
					universityCode.add("MP");
					universityName.add("목포대학교");
					universityAlias.add("목포대");
					break;
				case "순천대":
					universitySeq.add("3");
					universityCode.add("SC");
					universityName.add("순천대학교");
					universityAlias.add("순천대");
					break;
				case "전남대":
					universitySeq.add("4");
					universityCode.add("CN");
					universityName.add("전남대학교");
					universityAlias.add("전남대");
					break;
				case "호남대":
					universitySeq.add("5");
					universityCode.add("HN");
					universityName.add("호남대학교");
					universityAlias.add("호남대");
					break;
				case "조선대":
					universitySeq.add("6");
					universityCode.add("CS");
					universityName.add("조선대학교");
					universityAlias.add("조선대");
					break;
				case "광주대":
					universitySeq.add("7");
					universityCode.add("GJ");
					universityName.add("광주대학교");
					universityAlias.add("광주대");
					break;
				default:
					universitySeq.add("1");
					universityCode.add("DS");
					universityName.add("동신대학교");
					universityAlias.add("동신대");
					break;
				}
    			
			}
    		rtnUniversitySeq = String.join("," , universitySeq);
    		rtnUniversityCode = String.join("," , universityCode);
    		rtnUniversityName = String.join("," , universityName);
    		rtnUniversityAlias = String.join("," , universityAlias);
    		
    		switch (outType) {
			case 0:
				rtnString = rtnUniversitySeq;
				break;
				
			case 1:
				rtnString = rtnUniversityCode;		
				break;
							
			case 2:
				rtnString = rtnUniversityName;
				break;
			case 3:
				rtnString = rtnUniversityAlias;
				break;
				
			default:
				rtnString = rtnUniversitySeq;
				break;
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
    	
    	return rtnString;
    }

}
