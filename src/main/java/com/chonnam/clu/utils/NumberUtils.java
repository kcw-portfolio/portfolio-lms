package com.chonnam.clu.utils;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

public class NumberUtils {

	public static boolean isNumeric(String input) {
	    try {
	        Double.parseDouble(input);
	        return true;
	    }
	    catch (NumberFormatException e) {
	        return false;
	    }
	}
}
