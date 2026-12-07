package com.chonnam.clu.satisfaction.models;

import com.chonnam.clu.view.model.ViewModel;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonView;
import lombok.*;

import javax.persistence.*;

import org.hibernate.annotations.Formula;

/**
 * 만족도-학생 만족도 응답 정보 모델 클래스.
 */

@Builder
@Setter
@Getter
@Entity
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "satisfaction_detail")
public class SatisfactionDetail extends SuperSatisfactionDetail {

    @Id
    @SequenceGenerator(name = "satisfactiondetail_seq", sequenceName = "satisfactiondetail_seq", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.AUTO, generator = "satisfactiondetail_seq")
    @JsonView(value = ViewModel.DefaultView.class)
    private Long seq;

    @ManyToOne
    @JoinColumns({
            @JoinColumn(name = "satisfaction_seq")
    })
    @JsonIgnore
    private Satisfaction satisfaction;

}
