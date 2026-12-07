package com.chonnam.clu.mails.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "service_list")
@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
public class ServiceList {

    @Id
    @Column(nullable = false, length = 20)
    private String code;

    @Column(nullable = false, length = 20)
    private String service;

    @Column(length = 50)
    private String server;

    @Column(name = "limits", length = 20)
    private Integer limit;
}