package com.chonnam.clu.file.models;

import com.chonnam.clu.program.models.Report;
import com.chonnam.clu.view.model.ViewModel;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonView;
import lombok.*;

import javax.persistence.*;


/**
 * 보도 자료실 파일 정보 모델 클래스.
 */
@Builder
@Setter
@Getter
@Entity
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "reportfile")
public class ReportFile extends FileAuditable {

	@Transient
	public static String DEFAULT_FILTER = "seq,key,id,category,fileName,fileExt,fileFullPath,fileFolderPath," +
			"mimeType,fileDate,paramName,fileSize,note,useClass,inserted,insertedId,insertedIp,updated,updatedId,updatedIp";

	@Id
    @SequenceGenerator(name = "reportfile_seq", sequenceName = "reportfile_seq", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.AUTO, generator = "reportfile_seq")
	@JsonView(value = ViewModel.DefaultView.class)
    private Long seq;

	/** 보도 자료실 정보. */
	@ManyToOne
	@JsonIgnore
	@JoinColumns({
		@JoinColumn(name = "report_seq", nullable = true)
	})    
	private Report report;
}
