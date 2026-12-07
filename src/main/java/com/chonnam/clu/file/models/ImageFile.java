package com.chonnam.clu.file.models;

import com.chonnam.clu.view.model.ViewModel;
import com.fasterxml.jackson.annotation.JsonView;
import lombok.*;

import javax.persistence.*;

@Entity
@Table(name = "imagefile")
@Getter
@Setter
@NoArgsConstructor
public class ImageFile {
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

    @Column(name = "uploaded")
    @JsonView(value = ViewModel.DefaultView.class)
    private Integer uploaded;

    @Column(name = "error")
    @JsonView(value = ViewModel.DefaultView.class)
    private String error;


    public ImageFile(String category, String id, String key, String paramName, String fileFolderPath
            , String name, String ext, String fullPath, String mimeType, String fileData, Integer size, Integer uploaded) {
        this.category = category;
        this.id = id;
        this.key = key;
        this.paramName = paramName;
        this.fileFolderPath = fileFolderPath;
        this.name = name;
        this.ext = ext;
        this.fullPath = fullPath;
        this.mimeType = mimeType;
        this.fileDate = fileData;
        this.size = size;
        this.uploaded = uploaded;
    }
}
