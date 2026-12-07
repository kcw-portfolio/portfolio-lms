package com.chonnam.clu.mails.model;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import javax.persistence.*;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name="confirmer")
@ToString
@Getter
@Setter
public class Confirmer {

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO, generator = "confirms_seq")
	@SequenceGenerator(name = "confirms_seq", allocationSize = 1, sequenceName = "confirms_seq")
	private Long seq;
	private String email;
	private String reports;
	private Timestamp inserted;
	private Timestamp updated;

	@OneToMany(mappedBy = "confirmer")
	private List<ReportList> reportLists = new ArrayList<>();

	@Transient
	public static final String FILTER = "seq,email,reportLists,inserted,updated";
}
