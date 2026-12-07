package com.chonnam.clu.utils;

import java.util.regex.Pattern;

public class RegexUitls {

	/**
	 * Comment : 배열에서 정상적인 이메일 인지 검증.
	 */
	public static boolean isEmail(String email) {
		if (email == null)
			return false;
		boolean b = Pattern.matches("[\\w\\~\\-\\.]+@[\\w\\~\\-]+(\\.[\\w\\~\\-]+)+", email.trim());
		return b;
	}
}
