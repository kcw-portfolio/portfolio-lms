package com.chonnam.clu.mails.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import javax.persistence.*;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name="account")
@Getter
@Setter
@NoArgsConstructor
public class Account {

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO, generator = "account_seq")
	@SequenceGenerator(name = "account_seq", allocationSize = 1, sequenceName = "account_seq")
	private Long seq;
	private String service;	// gmail, hotmail, etc...
	private String server;	// smtp.gmail.com, etc...
	private Integer port;

	@OneToMany(mappedBy = "UI")
	@JsonIgnore
	private List<Template> mailTemplates = new ArrayList<>();

	private String id;
	private String password;
	private Timestamp inserted;
	private Timestamp updated;
	@Column(name = "limits")
	private Integer limit;
	private Integer usage;

	@Transient
	public static final String FILTER = "seq,id,service,server,inserted,updated";
}
