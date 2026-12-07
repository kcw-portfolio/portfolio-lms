package com.chonnam.clu.program.models;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Data
public class StudentCount {
	private Long member;			//모집정원
	private Long apply;				//신청 정보-프로그램 신청인원(온라인 프로그램 신청인원+프로그램 개설 관리자 일괄 등록 신청 인원)(applyStatus=0 or 1)
	private Long online;			//신청 정보-온라인 프로그램 신청인원(applyStatus=0)
	private Long manager;			//신청 정보-프로그램 개설 관리자 일괄 등록 신청 인원(applyStatus=1)
	private Long kindOnline;		//신청시기 -온라인신청(applyKind=0)
	private Long kindReceipt;		//신청시기 -개설신청(applyKind=1)
	private Long kindChange;		//신청시기 -변경신청(applyKind=2_
	private Long statusApply;		//학적상태-프로그램 신청접수 인원(status =0)
	private Long statusCancel;		//학적상태-프로그램 취소 인원(status =1)
	private Long statusComplete;	//학적상태-프로그램 이수 인원(status =2)
	private Long statusNotComplete;	//학적상태-프로그램 미이수 인원(status =3)
}
