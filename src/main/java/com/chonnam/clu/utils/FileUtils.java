package com.chonnam.clu.utils;

import java.io.File;
import java.net.MalformedURLException;
import java.net.URLEncoder;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;

import com.chonnam.clu.utils.exception.FileDownloadException;

public class FileUtils {

	public static String fileEncodingByrowser(String fileName, String browser) {
		
		try {
			if (browser.indexOf("MSIE") > -1) {
				fileName = URLEncoder.encode(fileName, "UTF-8").replaceAll("\\+", "%20");
			} else if (browser.indexOf("Trident") > -1) {       // IE11
				fileName = URLEncoder.encode(fileName, "UTF-8").replaceAll("\\+", "%20");
			} else if (browser.indexOf("Firefox") > -1) {
				fileName = "\"" + new String(fileName.getBytes("UTF-8"), "8859_1") + "\"";
			} else if (browser.indexOf("Opera") > -1) {
				fileName = "\"" + new String(fileName.getBytes("UTF-8"), "8859_1") + "\"";
			} else if (browser.indexOf("Chrome") > -1) {
				StringBuffer sb = new StringBuffer();
				for (int i = 0; i < fileName.length(); i++) {
					char c = fileName.charAt(i);
					if (c > '~') {
						sb.append(URLEncoder.encode("" + c, "UTF-8"));
					} else {
						sb.append(c);
					}
				}
				fileName = sb.toString();
			} else if (browser.indexOf("Safari") > -1){
				fileName = "\"" + new String(fileName.getBytes("UTF-8"), "8859_1")+ "\"";
			} else {
				fileName = "\"" + new String(fileName.getBytes("UTF-8"), "8859_1")+ "\"";
			}
			
		} catch (Exception e) {
			System.out.println("fileEncodingByrowser error : " + e.getMessage());
		}
		
		return fileName;
    }	
	
	public static Resource loadFileasResource(String fileInfo){

		Resource resource = null;
		Path path = Paths.get(fileInfo);//.toAbsolutePath().normalize();
		try {
			resource = new UrlResource(path.toUri());
			if(resource.exists())
				return resource;
			else
				throw new FileDownloadException(path+"파일을 찾을 수 없습니다.");
		}catch (MalformedURLException e){
			e.printStackTrace();
		}
		return resource;
	}
	
    
    //해당 경로 생성
	public static  void makeDirectory(String path) {
        File f = new File(path);
        if (!f.exists()) {
            f.mkdirs();
        }
    }

	public static String checkPath(String temporaryDirectory) {

		Date date = new Date();
		SimpleDateFormat format = new SimpleDateFormat("yyyy/MM");
		String path = temporaryDirectory + "/" + format.format(date);
		File f = new File(path);
		if(!f.exists()) {
			f.mkdirs();
		}
		return path;

	}

}
