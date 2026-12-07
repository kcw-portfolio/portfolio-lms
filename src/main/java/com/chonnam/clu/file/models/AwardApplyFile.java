package com.chonnam.clu.file.models;

import javax.persistence.*;

import com.chonnam.clu.program.models.AwardApply;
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
 * 장학금 파일 정보 모델 클래스.
 */
@Builder
@Setter
@Getter
@Entity
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "awardApplyfile")
public class AwardApplyFile extends FileAuditable {

	@Transient
	public static String DEFAULT_FILTER = "seq,key,id,category,fileName,fileExt,fileFullPath,fileFolderPath," +
			"mimeType,fileDate,paramName,fileSize,note,useClass,inserted,insertedId,insertedIp,updated,updatedId,updatedIp";

	@Id
    @SequenceGenerator(name = "awardApplyfile_seq", sequenceName = "awardApplyfile_seq", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.AUTO, generator = "awardApplyfile_seq")
	@JsonView(value = ViewModel.DefaultView.class)
    private Long seq;

	/** 장학금 정보. */
	@ManyToOne
	@JsonIgnore
	//@JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
	@JoinColumns({
		@JoinColumn(name = "awardapply_seq", nullable = true)
	})    
	private AwardApply awardApply;
}
