package com.chonnam.clu.program.dto;

import lombok.Getter;
import lombok.Setter;

import java.sql.Timestamp;
import java.util.List;

@Getter
@Setter
public class ConfirmerRegDTO {
    private String email;
    private List<String> reports;
    private Timestamp inserted;
    private Timestamp updated;
}
