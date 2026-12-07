package com.chonnam.clu.file.models;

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

import com.chonnam.clu.program.models.Program;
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
 * 프로그램 온라인신청 모델 클래스.
 */
@Builder
@Setter
@Getter
@Entity
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "programonlinefile")
public class ProgramOnlineFile extends FileAuditable {

	@Transient
	public static String DEFAULT_FILTER = "seq,key,id,category,fileName,fileExt,fileFullPath,fileFolderPath," +
			"mimeType,fileDate,paramName,fileSize,note,useClass,inserted,insertedId,insertedIp,updated,updatedId,updatedIp";
	
	@Id
    @SequenceGenerator(name = "programonlinefile_seq", sequenceName = "programonlinefile_seq", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.AUTO, generator = "programonlinefile_seq")
	@JsonView(value = ViewModel.DefaultView.class)
    private Long seq;

	/** 프로그램 정보. */
	@ManyToOne
	@JsonIgnore
	@JoinColumns({
		@JoinColumn(name = "program_seq", nullable = true)
	})    
	private Program program;
}
