package com.chonnam.clu.file.models;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.JoinColumns;
import javax.persistence.ManyToOne;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import javax.persistence.Transient;

import com.chonnam.clu.program.models.ProgramReport;
import com.chonnam.clu.view.model.ViewModel;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonView;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;


/**
 * 프로그램 보고서 파일(중간,최종보고서) 파일 정보 모델 클래스.
 */
@Builder
@Setter
@Getter
@Entity
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "programreportresultfile")
public class ProgramReportResultFile extends FileAuditable {

	@Transient
	public static String DEFAULT_FILTER = "seq,kind,key,id,category,fileName,fileExt,fileFullPath,fileFolderPath," +
			"mimeType,fileDate,paramName,fileSize,note,useClass,inserted,insertedId,insertedIp,updated,updatedId,updatedIp";

	@Id
    @SequenceGenerator(name = "programreportresultfile_seq", sequenceName = "programreportresultfile_seq", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.AUTO, generator = "programreportresultfile_seq")
	@JsonView(value = ViewModel.DefaultView.class)
    private Long seq;

	
    /** 구분 0 : 활동사진, 1: 결과물. */
	@Column(name = "kind")
	@JsonView(value = ViewModel.DefaultView.class)
    private Integer kind;
	
	/** 설명. */
	@Column(name = "description", columnDefinition="TEXT")
	@JsonView(value = ViewModel.DefaultView.class)
	private String description;
	
	/** 프로그램 보고서 (중간,최종보고서) 정보. */
	@ManyToOne
	@JsonIgnore
	@JoinColumns({
		@JoinColumn(name = "programReport_seq", nullable = true)
	})    
	private ProgramReport programReport;
}
