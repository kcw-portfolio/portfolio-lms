package com.chonnam.clu.mails.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import javax.persistence.*;

@Entity
@Table(name = "reportlist")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class ReportList {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO, generator = "report_seq")
    @SequenceGenerator(name = "report_seq", allocationSize = 1, sequenceName = "report_seq")
    private Long seq;

    @Column(nullable = false, length = 20)
    private String name;

    @ManyToOne
    @JoinColumn(name = "confirms_seq")
    @JsonIgnore
    private Confirmer confirmer;
}