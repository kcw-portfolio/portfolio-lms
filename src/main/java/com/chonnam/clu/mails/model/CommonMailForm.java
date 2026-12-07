package com.chonnam.clu.mails.model;

import java.sql.Timestamp;
import java.util.Map;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class CommonMailForm {
	private String users;
	private String subject;
	private String subject_en;
	private String body;
	private String body_en;
}
