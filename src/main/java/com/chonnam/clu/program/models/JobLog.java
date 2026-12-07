package com.chonnam.clu.program.models;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import com.chonnam.clu.utils.JsonFormatUtil;
import com.chonnam.clu.view.model.ViewModel;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonView;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * 작업 로그 모델 클래스.
 */
@Builder
@Setter
@Getter
@Entity
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "joblog")
public class JobLog implements Serializable  {
	
	/** serialVersionUID. */
	private static final long serialVersionUID = 1L;

	@Transient
	public static String DEFAULT_ORDER_STRING = "seq:asc";
	
	/** 작업 로그 시퀀스. */
	@Id
	@SequenceGenerator(name = "joblog_seq", sequenceName = "joblog_seq", allocationSize = 1)
	@GeneratedValue(strategy = GenerationType.AUTO, generator = "joblog_seq")
	@JsonView(value = ViewModel.DefaultView.class)
	private Long seq;

	/** 테이블 명. */
	@Column(name = "table_name")
	@JsonView(value = ViewModel.DefaultView.class)
	private String tableName;
	
	/** 작업 종류(CRUD). */
	@Column(name = "job_kind")
	@JsonView(value = ViewModel.DefaultView.class)
	private String jobKind;

	/** json 로그 데이터. */
	@Column(name = "json_log_data" , columnDefinition="TEXT")
	@JsonView(value = ViewModel.DefaultView.class)
	private String jsonLogData;
	
	/** 로그데이터. */
	@Column(name = "log_data" , columnDefinition="TEXT")
	@JsonView(value = ViewModel.DefaultView.class)
	private String logData;
		
	/** 등록일시. */
    @Temporal(TemporalType.TIMESTAMP)
	@JsonView(value = ViewModel.DefaultView.class)
    @JsonFormat(shape= JsonFormat.Shape.STRING, pattern=JsonFormatUtil.PATTERN, timezone=JsonFormatUtil.TIMEZONE)
    private Date inserted;

    /** 등록자ID. */
    @JsonView(value = ViewModel.DefaultView.class)
    @Column(name="inserted_id")
    private Long insertedId;
    
    /** 등록IP. */
    @JsonView(value = ViewModel.DefaultView.class)
    @Column(name="inserted_ip")
    private String insertedIp;



}
