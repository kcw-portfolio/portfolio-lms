package com.chonnam.clu.mails.model;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "template_type_list")
@NoArgsConstructor
@AllArgsConstructor
public class TemplateTypeList {

    @Id
    @Column(nullable = false, length = 20)
    private String code;

    @Column(nullable = false, length = 20)
    private String type;
}
