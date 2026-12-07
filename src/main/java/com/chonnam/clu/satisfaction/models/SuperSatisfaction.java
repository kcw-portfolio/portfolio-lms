package com.chonnam.clu.satisfaction.models;

import com.chonnam.clu.program.models.CustomAuditable;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import javax.persistence.*;
import java.sql.Timestamp;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Date;

@MappedSuperclass
@EntityListeners(AuditingEntityListener.class)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class SuperSatisfaction extends CustomAuditable<Long> {

    @Column(name = "title")
    private String title;

    @Column(name = "sub_title")
    private String subTitle;

    @Column(name= "type")
    private String type;

    @Column(name = "submit_date")
    private Date submitDate;

    @Column(name = "satisfaction_title")
    private String satisfactionTitle;

    @Column(name = "satiscation_txt")
    private String satisfactionTxt;

    @Column(name = "regret_title")
    private String regretTitle;

    @Column(name = "regret_txt")
    private String regretTxt;
}
