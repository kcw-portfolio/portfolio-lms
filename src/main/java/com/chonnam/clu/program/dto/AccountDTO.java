package com.chonnam.clu.program.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.sql.Timestamp;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class AccountDTO {
    private Long seq;
    private String service;
    private String server;
    private String id;
    private Integer limit;
    private Integer usage;
    private Timestamp inserted;
    private Timestamp updated;
}