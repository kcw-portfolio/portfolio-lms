package com.chonnam.clu.program.models;

import static java.util.Objects.nonNull;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.Map;

import javax.persistence.*;

import com.chonnam.clu.program.dto.ProgramChangeDto;
import com.chonnam.clu.program.enums.ChangeStatus;
import com.chonnam.clu.utils.DateUtils;
import com.chonnam.clu.view.model.ViewModel;
import com.fasterxml.jackson.annotation.JsonView;
//import com.vladmihalcea.hibernate.type.json.JsonBinaryType;

import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * 프로그램 변경 모델 클래스.
 */
@Setter
@Getter
@Entity
@NoArgsConstructor
@Table(name = "programchange")
public class ProgramChange extends CustomAuditable<Long> implements Serializable {

	/** serialVersionUID. */
	private static final long serialVersionUID = 1L;

	/*변경 신청이 불가능한  경우 (승인,미승인,반려)*/
	@Transient 
	public static List<Integer> changeImpossibleList = Arrays.asList(ChangeStatus.CHANGE_ACCEPT.getStatus(),ChangeStatus.CHANGE_DENY.getStatus(),ChangeStatus.CHANGE_REJECT.getStatus());

	/** 프로그램 변경 시퀀스. */
	@Id
	@SequenceGenerator(name = "programchange_seq", sequenceName = "programchange_seq", allocationSize = 1)
	@GeneratedValue(strategy = GenerationType.AUTO, generator = "programchange_seq")
	@JsonView(value = ViewModel.DefaultView.class)
	private Long seq;

	/** 아이디. */
	@Column(name = "id")
	@JsonView(value = ViewModel.DefaultView.class)
	private String id;

	/** 한글이름. */
	@Column(name = "name", nullable = true)
	@JsonView(value = ViewModel.DefaultView.class)
	private String name;

	/** 영문이름. */
	@Column(name = "name_en")
	@JsonView(value = ViewModel.DefaultView.class)
	private String nameEn;

	/** 차수. */
	@Column(name = "degree")
	@JsonView(value = ViewModel.DefaultView.class)
	private Integer degree;

	/** 변경이력 json 데이터. */
	// @Type(type = "jsonb")
	// @Column(name = "history_data", columnDefinition = "jsonb")
	// @JsonProperty("historydata")
	@Column(name = "history_data", columnDefinition = "TEXT")
	@JsonView(value = ViewModel.DefaultView.class)
	private String history;

	/** 변경 사유 **/
	private String reason;

	@Column(name = "item_code")
	private String itemCode;

	/* 정원 */
	@Column(name = "member_count")
	private Integer memberCount;

	/* 신청 인원 */
	@Column(name = "apply_count")
	private Integer applyCount;

	/** 프로그램 정보. */
	@ManyToOne
	@JoinColumns({ @JoinColumn(name = "program_seq", nullable = true) })
	private Program program;

	/*
	 * 1: 변경 요청 2:취소 신청 3:승인처리 , 4:취소처리
	 */
	@Column(name = "change_status")
	private Integer changeStatus;

	@Builder
	public ProgramChange(Long seq, String id, String name, String nameEn, Integer degree, String history, String reason,
			Program program, Integer memberCount, Integer applyCount, String itemCode) {
		this.seq = seq;
		this.id = id;
		this.name = name;
		this.nameEn = nameEn;
		this.degree = degree;
		this.history = history;
		this.reason = reason;
		this.program = program;
		this.memberCount = memberCount;
		this.applyCount = applyCount;
		this.itemCode = itemCode;
	}

//	/** 프로그램 변경 파일 리스트 정보. */
//	@OneToMany(fetch = FetchType.LAZY, mappedBy = "programChange")
//	@JsonIgnore
//	@OrderBy("seq ASC")
//	private List<ProgramChangePlanFile> programChanges = new ArrayList<ProgramChangePlanFile>();

	public void toChangeRequest() {

		ChangeStatus changeStatus = ChangeStatus.CHANGE_REQUEST;
		this.changeStatus = changeStatus.getStatus();

	}
	public void toChangeAccept() {
		ChangeStatus changeStatus = ChangeStatus.CHANGE_ACCEPT;
		this.changeStatus = changeStatus.getStatus();
		
	}
	public void toChangeReject() {
		
		ChangeStatus changeStatus = ChangeStatus.CHANGE_REJECT;
		this.changeStatus = changeStatus.getStatus();
	}
	
	public void toChangeAllow() {
		ChangeStatus changeStatus = ChangeStatus.CHANGE_ALLOW;
		this.changeStatus = changeStatus.getStatus();
	}
	public void toChangeDeny() {
		ChangeStatus changeStatus = ChangeStatus.CHANGE_DENY;
		this.changeStatus = changeStatus.getStatus();
		
	}
	
	public void changeStatusToNull() {
		this.changeStatus = null;
	}
	
	
//
//	public void toCancelChange() {
//		ChangeStatus changeStatus = ChangeStatus.CANCEL_REQUEST;
//		this.changeStatus = changeStatus.getStatus();
//	}
//
//	public void toCancelAccept() {
//		ChangeStatus changeStatus = ChangeStatus.CANCEL_ACCEPT;
//		this.changeStatus = changeStatus.getStatus();
//	}

	public Map<String, Object> convertToEnumMap() {

		Map<String, Object> maps = null;

		if (nonNull(this.changeStatus)) {

			switch (this.changeStatus) {
			case 2:
				maps = ChangeStatus.CHANGE_REQUEST.getMaps();
				break;
			case 3:
				maps = ChangeStatus.CHANGE_ACCEPT.getMaps();
				break;
			case 4:
				maps = ChangeStatus.CHANGE_REJECT.getMaps();
				break;
			case 5:
				maps = ChangeStatus.CHANGE_ALLOW.getMaps();
				break;
			case 6:
				maps = ChangeStatus.CHANGE_DENY.getMaps();
				break;
			default:
				break;
			}

		}
		return maps;
	}

	public void previousData(String data) {
		this.history = data;
	}

	public void currentProgram(Program program) {
		this.program = program;
	}

	public ProgramChangeDto toDto() {
		return ProgramChangeDto.builder().
								degree(this.degree).
								history(this.history).
								seq(this.seq).
								program(this.program).
								reason(this.reason)
								.build();
	}

	@PreUpdate
	public void updatedTime() {
		setUpdated(new Date());
	}

	public ProgramChangeDto.SubList toModalList() {

		/* 프로그램 변경 목록 Modal 부분 */
		String programName = this.getProgram().getName();
		String programHistory = programName + "_" + DateUtils.convertToDateStr(updated);
		String updatedString = DateUtils.getTimestampToDate(this.updated);

		return ProgramChangeDto.SubList.builder().seq(this.seq).degree(this.getDegree()).changeHistory(programHistory)
				.updated(updatedString).reason(reason).build();
	}
}
