package com.chonnam.clu.satisfaction.models;

import com.chonnam.clu.program.models.CustomAuditable;
import com.chonnam.clu.view.model.ViewModel;
import com.fasterxml.jackson.annotation.JsonView;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import javax.persistence.*;


@MappedSuperclass
@EntityListeners(AuditingEntityListener.class)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class SuperSatisfactionDetail extends CustomAuditable<Long> {

	/** 항목 순서. */
	@Column(name = "no")
	@JsonView(value = ViewModel.DefaultView.class)
    private Integer no;

	/** 항목 표시 내용. */
	@Column(name = "content")
	@JsonView(value = ViewModel.DefaultView.class)
    private String content;

	/** 만족도 정도(수). */
	@Column(name = "satisfaction_num")
	@JsonView(value = ViewModel.DefaultView.class)
    private Integer satisfactionNum;
}
