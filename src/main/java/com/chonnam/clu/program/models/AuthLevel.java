package com.chonnam.clu.program.models;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.OneToMany;
import javax.persistence.OrderBy;
import javax.persistence.Table;

import com.fasterxml.jackson.annotation.JsonIgnore;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;


/**
 * 사용자(학생/직원) 등급 모델 클래스.
 */
@Builder
@Setter
@Getter
@Entity
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "user_auth_level")
public class AuthLevel extends CustomAuditable<Long> implements Serializable  {
	
	@Id
	@Column(name= "user_auth_level_id")	
	private Long id;
	
	@Column(length=200)
	private String name;
	
	@Column(length=200)
	private String name_en;
	
	@Column(length=255)
	private String rights;
	
	@OneToMany(fetch = FetchType.LAZY , mappedBy = "level", cascade = CascadeType.ALL )
    @JsonIgnore
    private List<Staff> staffs = new ArrayList<Staff>();
	
	@OneToMany(fetch = FetchType.LAZY , mappedBy = "level", cascade = CascadeType.ALL )
    @JsonIgnore
    private List<Student> students = new ArrayList<Student>();
	
    /** 권한별 메뉴 목록. */
    @OneToMany(fetch = FetchType.LAZY , mappedBy = "level")
    @OrderBy("seq ASC")
    @JsonIgnore
    private List<AuthLevelMenu> authLevelMenus = new ArrayList<AuthLevelMenu>();

}
