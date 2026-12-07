package com.chonnam.clu.program.models;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.JoinColumns;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.OrderBy;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import org.springframework.data.annotation.CreatedBy;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedBy;
import org.springframework.data.annotation.LastModifiedDate;

import com.chonnam.clu.budget.models.BudgetPlanDetail;
import com.chonnam.clu.satisfaction.models.Satisfaction;
import com.chonnam.clu.utils.JsonFormatUtil;
import com.chonnam.clu.view.model.ViewModel;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonView;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

/**
 * 통합코드 모델 클래스.
 */
@Builder
@Setter
@Getter
@Entity
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "commoncode")
public class CommonCode extends CustomAuditable<Long> implements Serializable {

	/** serialVersionUID. */
	private static final long serialVersionUID = 1L;

	/** 기본 정렬 순서 대학교이름(오름차순), 트랙시퀀스(오름차순), 프로그램이름(오름차순), 프로그램Seq(오름차순) . */
	@Transient
	public static String DEFAULT_ORDER_STRING = "classCode:asc,middleCode:asc,name:asc,detailCode:asc";

	/** 통합코드 시퀀스. */
	@Id
	@SequenceGenerator(name = "commoncode_seq", sequenceName = "commoncode_seq", allocationSize = 1)
	@GeneratedValue(strategy = GenerationType.AUTO, generator = "commoncode_seq")
	@JsonView(value = ViewModel.DefaultView.class)
	private Long seq;

	/** 대분류코드. */
	@Column(name = "class_code")
	@JsonView(value = ViewModel.DefaultView.class)
	private String classCode;

	/** 중분류코드. */
	@Column(name = "middle_code")
	@JsonView(value = ViewModel.DefaultView.class)
	private String middleCode;

	/** 세분류코드. */
	@Column(name = "detail_code")
	@JsonView(value = ViewModel.DefaultView.class)
	private String detailCode;

	/** 아이디 or 기타 코드. */
	@Column(name = "id")
	@JsonView(value = ViewModel.DefaultView.class)
	private String id;

	/** 별칭 or 기타 명칭. */
	@Column(name = "alias")
	@JsonView(value = ViewModel.DefaultView.class)
	private String alias;

	/** Depth. */
	@Column(name = "depth", columnDefinition = "int default 1", insertable = false)
	@JsonView(value = ViewModel.DefaultView.class)
	private Integer depth;

	/** 하위 분류 부모 코드 사용여부. */
	@Column(name = "parent_use_class", columnDefinition = "int default 0", insertable = false)
	@JsonView(value = ViewModel.DefaultView.class)
	private Integer parentUseClass;

	/** 하위 코드 부모코드. */
	@ManyToOne
	@JoinColumns({ @JoinColumn(name = "parent_common_seq", nullable = true) })
	@JsonView(value = ViewModel.DefaultView.class)
	// @JsonIgnore
	private CommonCode parentCode;

	/** 화면표시 순서. */
	@Column(name = "display_order")
	@JsonView(value = ViewModel.DefaultView.class)
	private Integer displayOrder;

	@Transient
	@JsonView(value = ViewModel.DefaultView.class)
	private List<CommonCode> childs;

	@Transient
	@JsonView(value = ViewModel.DefaultView.class)
	private Integer value = 0;

	/** 한글이름. */
	@Column(name = "name")
	@JsonView(value = ViewModel.DefaultView.class)
	private String name;

	/** 영문이름. */
	@Column(name = "name_en")
	@JsonView(value = ViewModel.DefaultView.class)
	private String nameEn;

	/** 하위코드 자리수 */
	@Column(name = "len")
	@JsonView(value = ViewModel.DefaultView.class)
	private Integer len;

	@OneToMany(fetch = FetchType.LAZY, mappedBy = "programParent")
	@JsonIgnore
	@OrderBy("seq ASC")
	private List<Program> programs = new ArrayList<Program>();

	// 프로그램 비목
	@OneToMany(fetch = FetchType.LAZY, mappedBy = "programBudget")
	@JsonIgnore
	@OrderBy("seq ASC")
	private List<BudgetPlanDetail> budgetPlanDetails = new ArrayList<BudgetPlanDetail>();

	// 프로그램 계획서 예산 비목
	@OneToMany(fetch = FetchType.LAZY, mappedBy = "programPlanBudget")
	@JsonIgnore
	@OrderBy("seq ASC")
	private List<ProgramPlanBudget> programPlanBudgets = new ArrayList<ProgramPlanBudget>();

	@OneToMany(fetch = FetchType.LAZY, mappedBy = "parentCode")
	// @JsonView(value = ViewModel.DefaultView.class)
	@JsonIgnore
	@OrderBy("displayOrder ASC")
	private List<CommonCode> childCommonCodes;

	@OneToMany(fetch = FetchType.LAZY, mappedBy = "cooperation")
	// @JsonView(value = ViewModel.DefaultView.class)
	@JsonIgnore
	@OrderBy("displayOrder ASC")
	private List<Program> programCooperations = new ArrayList<Program>();

	@OneToMany(fetch = FetchType.LAZY, mappedBy = "programClassification")
	// @JsonView(value = ViewModel.DefaultView.class)
	@JsonIgnore
	@OrderBy("displayOrder ASC")
	private List<Program> programClassifications = new ArrayList<Program>();

	@OneToMany(fetch = FetchType.LAZY, mappedBy = "businessProgram")
	@JsonIgnore
	@OrderBy("seq ASC")
	private List<Program> businessPrograms = new ArrayList<Program>();

	/** 학생 - 참여 희망프로그램 목록. */
	@OneToMany(fetch = FetchType.LAZY, mappedBy = "hopeProgram")
	@JsonIgnore
	@OrderBy("seq ASC")
	private List<StudentHopeProgram> studentHopePrograms = new ArrayList<StudentHopeProgram>();

	/** 프로그램 이수 - 참여 희망프로그램 목록. */
	@OneToMany(fetch = FetchType.LAZY, mappedBy = "programApplyHopeProgram")
	@JsonIgnore
	@OrderBy("seq ASC")
	private List<ProgramApplyHopeProgram> programApplyHopePrograms = new ArrayList<ProgramApplyHopeProgram>();

	/** 학생 정보 - 취업처. */
	@OneToMany(fetch = FetchType.LAZY, mappedBy = "employment")
	@JsonIgnore
	@OrderBy("seq ASC")
	private List<Student> studentEmployment = new ArrayList<Student>();

	/** 프로그램 이수 정보 - 취업처. */
	@OneToMany(fetch = FetchType.LAZY, mappedBy = "employment")
	@JsonIgnore
	@OrderBy("seq ASC")
	private List<ProgramApply> programApplies = new ArrayList<ProgramApply>();

	@JsonView(value = ViewModel.DefaultView.class)
	@Column(name = "note")
	private String note;

	@Column(name = "useClass", columnDefinition = "int default 1", insertable = false)
	@JsonView(value = ViewModel.DefaultView.class)
	private Integer useClass;

	@CreatedDate
	@Temporal(TemporalType.TIMESTAMP)
	@JsonView(value = ViewModel.DefaultView.class)
	@Column(columnDefinition = "TIMESTAMP WITHOUT TIME ZONE default (now() at time zone 'Asia/Seoul')", insertable = false)
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = JsonFormatUtil.PATTERN, timezone = JsonFormatUtil.TIMEZONE)
	protected Date inserted;

	@CreatedBy
	@JsonView(value = ViewModel.DefaultView.class)
	@Column(name = "inserted_id")
	protected Long insertedId;

	@CreatedBy
	@JsonView(value = ViewModel.DefaultView.class)
	@Column(name = "inserted_ip")
	protected String insertedIp;

	@LastModifiedDate
	@Temporal(TemporalType.TIMESTAMP)
	@JsonView(value = ViewModel.DefaultView.class)
	@Column(name = "updated", columnDefinition = "TIMESTAMP DEFAULT NULL")
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = JsonFormatUtil.PATTERN, timezone = JsonFormatUtil.TIMEZONE)
	protected Date updated;

	@LastModifiedBy
	@JsonView(value = ViewModel.DefaultView.class)
	@Column(name = "updated_id")
	protected Long updatedId;

	@LastModifiedBy
	@JsonView(value = ViewModel.DefaultView.class)
	@Column(name = "updated_ip")
	protected String updatedIp;

	@JsonIgnore
	public boolean isScholarShip() {
		if (getSeq() != null && getName() != null && "장학금".equals(getName())) {
			return true;
		} else {
			return false;
		}
	}
	
	public CommonCode(Long seq) {
		this.seq = seq;
	}

}
