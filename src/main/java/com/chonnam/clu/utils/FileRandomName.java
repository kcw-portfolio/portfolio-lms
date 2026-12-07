package com.chonnam.clu.utils;

import java.util.UUID;

public class FileRandomName {
	
	public static String getRandomString(){ return UUID.randomUUID().toString().replaceAll("-", ""); };

}
