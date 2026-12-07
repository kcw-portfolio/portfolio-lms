package com.chonnam.clu.file.models;

import javax.persistence.*;

import com.chonnam.clu.program.models.Notice;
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
 * 공지사항 파일 정보 모델 클래스.
 */
@Builder
@Setter
@Getter
@Entity
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "noticefile")
public class NoticeFile extends FileAuditable {

	@Transient
	public static String DEFAULT_FILTER = "seq,key,id,category,fileName,fileExt,fileFullPath,fileFolderPath," +
			"mimeType,fileDate,paramName,fileSize,note,useClass,inserted,insertedId,insertedIp,updated,updatedId,updatedIp";

	@Id
    @SequenceGenerator(name = "noticefile_seq", sequenceName = "noticefile_seq", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.AUTO, generator = "noticefile_seq")
	@JsonView(value = ViewModel.DefaultView.class)
    private Long seq;

	/** 공지사항 정보. */
	@ManyToOne
	@JsonIgnore
	@JoinColumns({
		@JoinColumn(name = "notice_seq", nullable = true)
	})    
	private Notice notice;
}
