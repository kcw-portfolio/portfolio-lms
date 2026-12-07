package com.chonnam.clu.mails.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import javax.persistence.*;
import java.sql.Timestamp;
import java.util.Map;

@Entity
@Table(name="template")
@ToString
@Getter
@Setter
@NoArgsConstructor
public class Template {

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO, generator = "mails_seq")
	@SequenceGenerator(name = "mails_seq", allocationSize = 1, sequenceName = "mails_seq")
	private Long seq;
	private String type;

	private String id;

	@ManyToOne
	@JoinColumn(name = "account_seq")
	@JsonIgnore
	private Account UI;

	private String subject;
	private String subject_en;
	private String descript;
	private String body;
	private String body_en;
	private Timestamp inserted;
	private Timestamp updated;

	@Transient
	private String to;

	@Transient
	private Map<String, String> arguments;

	@JsonIgnore
	public Account getUI() {
		return UI;
	}

	@JsonProperty
	public void setUI(Account UI) {
		this.UI = UI;
	}

	@Transient
	public static final String FILTER = "seq,type,id,descript,inserted,updated";
}
