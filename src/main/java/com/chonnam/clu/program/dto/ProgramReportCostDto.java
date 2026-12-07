package com.chonnam.clu.program.dto;

import com.chonnam.clu.program.models.ProgramReport;
import com.chonnam.clu.program.models.ProgramReportCost;
import com.chonnam.clu.utils.UpdateUtil;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;


@Getter
public class ProgramReportCostDto {


	private static UpdateUtil updateUtil = new UpdateUtil();

	public static UpdateUtil getProgramReportCostUtils(){
			return updateUtil;
	}


	@Getter
	@NoArgsConstructor(access = AccessLevel.PROTECTED)
	public static class Req{

		private ProgramReport programReport;
		private String name;
		private String nameEn;
		private Double quantity;
		private Double unitPrice;
		private Integer count;
		private Double amount;
		private String output;
		private Long budgetSeq;
		private Date startDate;
		private Date endDate;
		private Integer classification;
		

		@Builder
		public Req(String name,String nameEn,Double quantity,Double unitPrice,Integer count,Double amount,String output,ProgramReport programReport,Long budgetSeq,Date startDate,Date endDate,Integer classification){
			this.name =name;
			this.nameEn = nameEn;
			this.quantity = quantity;
			this.unitPrice = unitPrice;
			this.count = count;
			this.amount = amount;
			this.output = output;
			this.budgetSeq = budgetSeq;
			this.startDate = startDate;
			this.endDate = endDate;
			this.classification = classification;
		}


		public ProgramReportCost toEntity(){
			return ProgramReportCost.builder()
					.name(name)
					.nameEn(nameEn)
					.quantity(quantity)
					.unitPrice(unitPrice)
					.count(count)
					.amount(amount)
					.output(output)
					.programReport(programReport)
					.budgetSeq(budgetSeq)
					.startDate(startDate)
					.endDate(endDate)
					.classification(classification)
					.build();
		}

		public void copyEntity(ProgramReportCost programReportCost){
			UpdateUtil updateUtil = ProgramReportCostDto.getProgramReportCostUtils();
			updateUtil.copyNonNullProperties(this,programReportCost);
		}
	}

	@Getter
	@NoArgsConstructor(access = AccessLevel.PROTECTED)
	public static class Res{


	}

}
