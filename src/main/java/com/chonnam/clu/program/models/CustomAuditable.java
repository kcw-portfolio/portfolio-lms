package com.chonnam.clu.program.models;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.EntityListeners;
import javax.persistence.MappedSuperclass;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

import org.springframework.data.annotation.CreatedBy;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedBy;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import com.chonnam.clu.utils.JsonFormatUtil;
import com.chonnam.clu.view.model.ViewModel;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonView;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@MappedSuperclass
@EntityListeners(AuditingEntityListener.class)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CustomAuditable<U> {

	@JsonView(value = ViewModel.DefaultView.class)
	@Column(name="note", columnDefinition="TEXT")
	private String note;
	
	@Column(name = "useClass", columnDefinition = "int default 1", insertable = false)
	@JsonView(value = ViewModel.DefaultView.class)
	private Integer useClass;
    	
    @CreatedDate
    @Temporal(TemporalType.TIMESTAMP)
	@JsonView(value = ViewModel.DefaultView.class)
    @JsonFormat(shape= JsonFormat.Shape.STRING, pattern=JsonFormatUtil.PATTERN, timezone=JsonFormatUtil.TIMEZONE)
    //2020.09.10 columnDefinition 주석처리
    //@Column(columnDefinition = "TIMESTAMP WITHOUT TIME ZONE default (now() at time zone 'Asia/Seoul')", insertable = false)
	protected Date inserted;

    @CreatedBy
    @JsonView(value = ViewModel.DefaultView.class)
    @Column(name="inserted_id")
    protected U insertedId;
    
    @CreatedBy
    @JsonView(value = ViewModel.DefaultView.class)
    @Column(name="inserted_ip")
    protected String insertedIp;

    @LastModifiedDate
    @Temporal(TemporalType.TIMESTAMP)
	@JsonView(value = ViewModel.DefaultView.class)
    @JsonFormat(shape= JsonFormat.Shape.STRING, pattern=JsonFormatUtil.PATTERN, timezone=JsonFormatUtil.TIMEZONE)
    @Column(name="updated", columnDefinition="TIMESTAMP DEFAULT NULL")
    protected Date updated;

    @LastModifiedBy
    @JsonView(value = ViewModel.DefaultView.class)
    @Column(name = "updated_id")
    protected U updatedId;
    
    @LastModifiedBy
    @JsonView(value = ViewModel.DefaultView.class)
    @Column(name = "updated_ip")
    protected String updatedIp;
	

}
