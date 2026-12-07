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

import com.chonnam.clu.program.models.PDSPrivate;
import com.chonnam.clu.view.model.ViewModel;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonView;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;


/**
 * 비공개 자료실 파일 정보 모델 클래스.
 */
@Setter
@Getter
@Entity
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "pdsprivatefile")
public class PDSPrivateFile extends FileAuditable {

	@Transient
	public static String DEFAULT_FILTER = "seq,key,id,category,fileName,fileExt,fileFullPath,fileFolderPath," +
			"mimeType,fileDate,paramName,fileSize,note,useClass,inserted,insertedId,insertedIp,updated,updatedId,updatedIp";

	
	@Id
    @SequenceGenerator(name = "pdsprivatefile_seq", sequenceName = "pdsprivatefile_seq", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.AUTO, generator = "pdsprivatefile_seq")
	@JsonView(value = ViewModel.DefaultView.class)
    private Long seq;
    
	/** 비공개 자료실 정보. */
	@ManyToOne
	@JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
	@JoinColumns({
		@JoinColumn(name = "pdsprivate_seq", nullable = true)
	})    
	private PDSPrivate pDSPrivate;
}
