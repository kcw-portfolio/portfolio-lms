package com.chonnam.clu.utils;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

public class DateUtils {

	public static SimpleDateFormat formatter = new SimpleDateFormat("yyyy.MM.dd");

	public static boolean dateCheck(String date, String format) {
        SimpleDateFormat dateFormatParser = new SimpleDateFormat(format, Locale.KOREA);
        dateFormatParser.setLenient(false);
        try {
            dateFormatParser.parse(date);
            return true;
        } catch (Exception Ex) {
            return false;
        }
    }	
	
	//타임존이 Asia/Seoul 아닌 GMT 시간 처리를 위해 -9시간 전으로 반환(gub : 마지막 일자 포함 여부(0:미포함, 1: 포함) -> 포함시 처리는 23.:59:59 형태로 저장한다.)
	public static Date convertGMTTime(Date date, Integer gub) {
		Date rtnDate = null;
		Calendar c = null;
        try {
			c = Calendar.getInstance();
			c.setTime(date);
			c.add(Calendar.HOUR, -9);		//-9시간 처리
			if(gub==1) {
				c.add(Calendar.HOUR, 23);		//+23시간 처리
				c.add(Calendar.MINUTE, 59);		//+59분 처리
				c.add(Calendar.SECOND, 59);		//+59초 처리
			}
			rtnDate = c.getTime();	
        } catch (Exception e) {
        	e.printStackTrace();
            System.out.println("convertGMTTime error : " + e.getMessage());
        }        
        return rtnDate;
    }	
	
	//타임존이 Asia/Seoul 아닌 GMT 시간 처리를 위해 -9시간 전으로 반환
	public static Date convertAsiaSeoulTime(Date date) {
		Date rtnDate = null;
		Calendar c = null;
        try {
			c = Calendar.getInstance();
			c.setTime(date);
			c.add(Calendar.HOUR, 9);		//-9시간 처리
			rtnDate = c.getTime();	
        } catch (Exception e) {
        	e.printStackTrace();
            System.out.println("convertAsiaSeoulTime error : " + e.getMessage());
        }        
        return rtnDate;
    }

    public static String convertToDateStr(Date date){
		return formatter.format(date);
	}

	public static String getTimestampToDate(Date date){
//		long timestamp = Long.parseLong(timestampStr);
//		Date date = new java.util.Date(timestamp*1000L);
		SimpleDateFormat sdf = new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
		sdf.setTimeZone(java.util.TimeZone.getTimeZone("GMT+9"));
		String formattedDate = sdf.format(date);
		return formattedDate;
	}
}
