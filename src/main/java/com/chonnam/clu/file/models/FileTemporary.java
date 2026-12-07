package com.chonnam.clu.file.models;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import javax.persistence.Transient;

import com.chonnam.clu.program.models.CustomAuditable;
import com.chonnam.clu.view.model.ViewModel;
import com.fasterxml.jackson.annotation.JsonView;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

@Entity
@Table(name="filetemporary")
@Getter
@Setter
@NoArgsConstructor
public class FileTemporary extends CustomAuditable<Long> {
    @Transient
    public static String DEFAULT_ORDER_STRING = "insData:desc";

    @Id
    @SequenceGenerator(name = "filetemporary_seq", sequenceName = "filetemporary_seq", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.AUTO, generator = "filetemporary_seq")
    private Long seq;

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
}
