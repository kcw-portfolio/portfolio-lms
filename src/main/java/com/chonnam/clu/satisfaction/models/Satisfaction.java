package com.chonnam.clu.satisfaction.models;

import com.chonnam.clu.program.models.ProgramApply;
import com.chonnam.clu.view.model.ViewModel;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonView;
import lombok.*;

import javax.persistence.*;

import org.hibernate.annotations.Formula;

import java.util.ArrayList;
import java.util.List;


/**
 * 만족도-학생 프로그램 신청 정보 모델 클래스.
 */

@Builder
@Setter
@Getter
@Entity
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "satisfaction")
public class Satisfaction extends SuperSatisfaction {

	/** 기본 정렬 순서 대학교이름(오름차순), 트랙시퀀스(오름차순), 프로그램이름(오름차순) . */	
	@Transient
	public static String DEFAULT_ORDER_STRING = "programApply.program.annual.name:desc,"
			+ "programApply.program.university.name:asc,programApply.program.course.seq:asc,"
			+ "programApply.program.name:asc,programApply.name:asc";
	
	@Transient
	public static String DEFAULT_FILTER = "seq,title,subTitle,type,submitDate,satisfactionTitle,satisfactionTxt,regretTitle,useClass,regretTxt,"
			+ "satisfactionDetails[seq,no,content,satisfactionNum],programApply[seq,id,name,applyStatus,applyStatusName,applyKind,applyKindName,"
			+ "status,statusName,satisfactionStatus,department[seq,name,kind,kindName,university[seq,id,name],course[seq,id,name]],"
			+ "program[seq,name,recruitStartDate,recruitEndDate,scheduleStartDate,scheduleEndDate,applyDate,approveDate,receiptDate,programCode,programStatus,"
			+ "programStatusName,annual[seq,name,startDate,endDate],university[seq,id,name]," + "course[seq,id,name]],"
			+ "student[seq,id,name.email.phone],course[seq,id,name]]";
	
    @Id
    @SequenceGenerator(name = "satisfaction_seq", sequenceName = "satisfaction_seq", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.AUTO, generator = "satisfaction_seq")
    @JsonView(value = ViewModel.DefaultView.class)
    private Long seq;

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "satisfaction", cascade = CascadeType.REMOVE)
    @OrderBy("no ASC")
    private List<SatisfactionDetail> satisfactionDetails = new ArrayList<>();

    @ManyToOne
    @JoinColumns({
            @JoinColumn(name = "programapply_seq")
    })
    private ProgramApply programApply;

    public Satisfaction(Long seq){
        this.seq = seq;
    }

}
