package com.chonnam.clu.program.models;

import com.chonnam.clu.view.model.ViewModel;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonView;
import lombok.*;
import org.hibernate.annotations.Formula;

import javax.persistence.*;
import java.io.Serializable;
import java.util.Date;

/**
 * 프로그램 보고서(중간,최종보고서) 지출내역 모델 클래스.
 */
@Getter
@Entity
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Table(name = "programreportcost")
public class ProgramReportCost extends CustomAuditable<Long> implements Serializable  {

	/** serialVersionUID. */
	private static final long serialVersionUID = 1L;

	/** 프로그램 보고서(중간,최종보고서) 지출내역 seq. */
	@Id
	@SequenceGenerator(name = "programreportcost_seq", sequenceName = "programreportcost_seq", allocationSize = 1)
	@GeneratedValue(strategy = GenerationType.AUTO, generator = "programreportcost_seq")
	@JsonView(value = ViewModel.DefaultView.class)
	private Long seq;

	/** 아이디. */
	@Column(name = "id")
	@JsonView(value = ViewModel.DefaultView.class)
	private String id;

	/** 한글이름. */
	@Column(name = "name")
	@JsonView(value = ViewModel.DefaultView.class)
	private String name;

	/** 영문이름. */
	@Column(name = "name_en")
	@JsonView(value = ViewModel.DefaultView.class)
	private String nameEn;

    /** 수량. */
    @Column(name = "quantity")
	@JsonView(value = ViewModel.DefaultView.class)
    private Double quantity;
    
    /** 단가. */
    @Column(name = "unit_price")
	@JsonView(value = ViewModel.DefaultView.class)
    private Double unitPrice;


	/**시작일. */
	@Column(name = "start_date")
	@JsonView(value = ViewModel.DefaultView.class)
	private Date startDate;

	/** 종료일. */
	@Column(name = "end_date")
	@JsonView(value = ViewModel.DefaultView.class)
	private Date endDate;



    /** 횟수. */
    @Column(name="count")
	private Integer count;

    /** 금액. */
    @Column(name = "amount")
	@JsonView(value = ViewModel.DefaultView.class)
    private Double amount;

	/** 산출내역 (단가 * 수량 = 금액). */
	@Column(name = "output")
	@JsonView(value = ViewModel.DefaultView.class)
	private String output;	
	
	/** 프로그램 보고서 정보. */
	@ManyToOne
	@JoinColumn(name = "programreport_seq")
	@JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
	private ProgramReport programReport;
	
	/** 예산비목 코드. */	
	@Column(name = "budget_seq")
	@JsonView(value = ViewModel.DefaultView.class)
	private Long budgetSeq;
	
	/** 예산비목  명칭. */
	//@Transient	
	@Formula(" (select cc.name from commoncode cc where cc.class_code='2' and cc.middle_code='0001' and cc.seq=budget_seq) ")
	@JsonView(value = ViewModel.DefaultView.class)
	private String budgetName;
	
	
	/** 구분 코드(0:프로그램 개발 운영비, 1:장학금). */
	@Column(name = "classification")
	@JsonView(value = ViewModel.DefaultView.class)
	private Integer classification;
	
	/** 구분 명칭. */
	@Formula(" (select cc.name from commoncode cc where cc.class_code='2' and cc.middle_code='0004' and cc.id=classification::VARCHAR ) ")
	@JsonView(value = ViewModel.DefaultView.class)
	private String classificationName;
	

	@Builder
	public ProgramReportCost(String name,String nameEn,Double quantity,Double unitPrice,Integer count,Double amount,String output,ProgramReport programReport,Long budgetSeq,String budgetName,Date startDate,Date endDate,Integer classification){
			this.name = name;
			this.nameEn = nameEn;
			this.quantity = quantity;
			this.unitPrice = unitPrice;
			this.count = count;
			this.amount = amount;
			this.output = output;
			this.programReport = programReport;
			this.budgetSeq = budgetSeq;
			this.budgetName = budgetName;
			this.startDate = startDate;
			this.endDate = endDate;
			this.classification = classification;
	}
	
	public void changeClassification(Boolean isScholarShip) {
		
		if(isScholarShip) {
			this.classification = 1;
		}else { 
			this.classification = 0;
		}
	}
	
	
	
	

}
