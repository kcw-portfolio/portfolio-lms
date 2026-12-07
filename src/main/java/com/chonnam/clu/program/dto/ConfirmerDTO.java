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
public class ConfirmerDTO {
    private Long seq;
    private String email;
    private String reports;
    private Timestamp inserted;
    private Timestamp updated;
}