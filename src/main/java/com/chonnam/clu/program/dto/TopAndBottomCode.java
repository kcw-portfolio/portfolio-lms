package com.chonnam.clu.program.dto;

import java.util.Date;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class TopAndBottomCode {
	String topAndBottomId;
	String topAndBottomName;
	Long bottomSeq;
	String bottomId;
	String bottomName;
	Long topSeq;
	String topId;
	String topName;
}