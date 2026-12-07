package com.chonnam.clu.program.models;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Data
public class ProgramCount {
	private Long advanceApply=0L;		//사전접수       	[pragramStatus : 0 (seq :  87)] 건수
	private Long deadline=0L;			//마감             	[pragramStatus : 1 (seq :  88)] 건수
	private Long apply=0L;				//개설신청       	[pragramStatus : 2 (seq :  89)] 건수
	private Long approveOk=0L;			//승인             	[pragramStatus : 3 (seq :  90)] 건수
	private Long approveNokay=0L;		//미승인         	[pragramStatus : 4 (seq :  91)] 건수
	private Long receiptOk=0L;			//접수             	[pragramStatus : 5 (seq :  92)] 건수
	private Long receiptNokay=0L;		//반려             	[pragramStatus : 6 (seq :  93)] 건수
	private Long cancelApply=0L;		//취소 신청      	[pragramStatus : 7 (seq :  95)] 건수
	private Long cancelApproveOk=0L;	//취소신청 승인	[pragramStatus : 8 (seq :  96)] 건수
	private Long cancelApproveNokay=0L;	//취소신청 미승인	[pragramStatus : 9 (seq :  97)] 건수
	private Long cancelReceiptOk=0L;	//취소신청 접수   [pragramStatus : 10(seq :  98)] 건수
	private Long cancelReceiptNokay=0L;	//취소신청 반려   [pragramStatus : 11(seq :  99)] 건수
	private Long processing=0L;			//진행중          	[pragramStatus : 12(seq : 100)] 건수
	private Long terminate=0L;			//종료            	[pragramStatus : 14(seq : 102)] 건수
}
