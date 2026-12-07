package com.chonnam.clu.mails.DTO;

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
