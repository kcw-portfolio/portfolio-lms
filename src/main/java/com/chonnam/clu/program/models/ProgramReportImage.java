package com.chonnam.clu.program.models;

import com.chonnam.clu.view.model.ViewModel;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonView;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.GeneratorType;

import javax.persistence.*;

@Entity
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class ProgramReportImage {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO,generator = "program_report_image_seq")
    @SequenceGenerator(name = "program_report_image_seq",sequenceName = "program_report_image_seq",allocationSize = 1)
    private Long seq;

    /** 구분 0 : 활동사진, 1: 결과물. */
    @Column(name = "kind")
    @JsonView(value = ViewModel.DefaultView.class)
    private Integer kind;

    /** 설명. */
    @Column(name = "description", columnDefinition="TEXT")
    @JsonView(value = ViewModel.DefaultView.class)
    private String description;


    //본문 글 종류(notice, pdspublic,pdsprivate…)
    @Column(name = "category")
    @JsonView(value = ViewModel.DefaultView.class)
    private String category;

    @Column(name = "id")
    @JsonView(value = ViewModel.DefaultView.class)
    private String id;

    @Column(name = "key")
    @JsonView(value = ViewModel.DefaultView.class)
    private String key;

    @Column(name = "param_name")
    @JsonView(value = ViewModel.DefaultView.class)
    private String paramName;

    @Column(name = "file_folder_path")
    @JsonView(value = ViewModel.DefaultView.class)
    private String fileFolderPath;

    @Column(name = "name")
    @JsonView(value = ViewModel.DefaultView.class)
    private String name;

    @Column(name = "ext")
    @JsonView(value = ViewModel.DefaultView.class)
    private String ext;

    @Column(name = "full_path")
    @JsonView(value = ViewModel.DefaultView.class)
    private String fullPath;

    @Column(name = "mime_type")
    @JsonView(value = ViewModel.DefaultView.class)
    private String mimeType;

    @Column(name = "file_date")
    @JsonView(value = ViewModel.DefaultView.class)
    private String fileDate;

    @Column(name = "size")
    @JsonView(value = ViewModel.DefaultView.class)
    private Integer size;

    @Column(name = "uploaded")
    @JsonView(value = ViewModel.DefaultView.class)
    private Integer uploaded;

    @Column(name = "error")
    @JsonView(value = ViewModel.DefaultView.class)
    private String error;

    /** 프로그램 보고서 (중간,최종보고서) 정보. */
    @ManyToOne
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    @JoinColumn(name = "programReport_seq", nullable = true)
    private ProgramReport programReport;

    @Builder
    public ProgramReportImage(Integer kind, String description, String category, String id, String key, String paramName, String fileFolderPath, String name, String ext, String fullPath, String mimeType, String fileDate, Integer size, Integer uploaded, String error, ProgramReport programReport) {
        this.kind = kind;
        this.description = description;
        this.category = category;
        this.id = id;
        this.key = key;
        this.paramName = paramName;
        this.fileFolderPath = fileFolderPath;
        this.name = name;
        this.ext = ext;
        this.fullPath = fullPath;
        this.mimeType = mimeType;
        this.fileDate = fileDate;
        this.size = size;
        this.uploaded = uploaded;
        this.error = error;
        this.programReport = programReport;
    }

    public void rollBackUploadState(){
        this.uploaded = 0;
    }

}
