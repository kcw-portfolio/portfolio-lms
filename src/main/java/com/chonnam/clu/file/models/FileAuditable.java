package com.chonnam.clu.file.models;

import com.chonnam.clu.program.models.CustomAuditable;
import com.chonnam.clu.view.model.ViewModel;
import com.fasterxml.jackson.annotation.JsonView;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import javax.persistence.*;
import java.io.Serializable;

@MappedSuperclass
@EntityListeners(AuditingEntityListener.class)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class FileAuditable extends CustomAuditable<Long> {

    @Transient
    public static String DEFAULT_ORDER_STRING = "insData:desc";

    @Column(unique=true, name = "key")
    @JsonView(value = ViewModel.DefaultView.class)
    private String key; //uuid

    @Column(name = "id")
    @JsonView(value = ViewModel.DefaultView.class)
    private String id;	//fileDate+_+key(uuid)

    //본문 글 종류(notice, pdspublic,pdsprivate…)
    @Column(name = "category")
    @JsonView(value = ViewModel.DefaultView.class)
    private String category;

    @Column(name = "file_name")
    @JsonView(value = ViewModel.DefaultView.class)
    private String fileName;

    @Column(name = "file_ext")
    @JsonView(value = ViewModel.DefaultView.class)
    private String fileExt;

    @Column(name = "file_full_path")
    @JsonView(value = ViewModel.DefaultView.class)
    private String fileFullPath;

    @Column(name = "file_folder_path")
    @JsonView(value = ViewModel.DefaultView.class)
    private String fileFolderPath;

    @Column(name = "mime_type")
    @JsonView(value = ViewModel.DefaultView.class)
    private String mimeType;

    @Column(name = "file_date")
    @JsonView(value = ViewModel.DefaultView.class)
    private String fileDate;

    @Column(name = "param_name")
    @JsonView(value = ViewModel.DefaultView.class)
    private String paramName;

    @Column(name = "file_size")
    @JsonView(value = ViewModel.DefaultView.class)
    private Integer fileSize;

}
