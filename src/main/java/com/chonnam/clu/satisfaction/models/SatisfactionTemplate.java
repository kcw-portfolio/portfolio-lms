package com.chonnam.clu.satisfaction.models;

import com.chonnam.clu.view.model.ViewModel;
import com.fasterxml.jackson.annotation.JsonView;
import lombok.*;

import javax.persistence.*;
import java.util.ArrayList;
import java.util.List;

/**
 * 만족도 템플릿 모델 클래스.
 */

@Builder
@Setter
@Getter
@Entity
@NoArgsConstructor
@AllArgsConstructor
@ToString
@Table(name = "satisfactiontemplate")
public class SatisfactionTemplate extends SuperSatisfaction {
    @Id
    @SequenceGenerator(name = "satisfactiontemplate_seq", sequenceName = "satisfactiontemplate_seq", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.AUTO, generator = "satisfactiontemplate_seq")
    @JsonView(value = ViewModel.DefaultView.class)
    private Long seq;

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "satisfactionTemplate", cascade = CascadeType.REMOVE)
    private List<SatisfactionTemplateDetail> satisfactionTemplateDetails = new ArrayList<SatisfactionTemplateDetail>();

    public SatisfactionTemplate(Long seq){
        this.seq = seq;
    }

}
