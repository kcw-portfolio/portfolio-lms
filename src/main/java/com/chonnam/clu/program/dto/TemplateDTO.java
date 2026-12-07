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
public class TemplateDTO {
    private Long seq;
    private String type;
    private String id;
    private Timestamp inserted;
    private Timestamp updated;
    private String descript;
}