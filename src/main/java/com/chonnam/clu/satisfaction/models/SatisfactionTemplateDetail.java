package com.chonnam.clu.satisfaction.models;

import com.chonnam.clu.program.models.CustomAuditable;
import com.chonnam.clu.view.model.ViewModel;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonView;
import lombok.*;

import javax.persistence.*;

/**
 * 만족도 템플릿 상세 정보(문항  정보)모델 클래스.
 */

@Builder
@Setter
@Getter
@Entity
@NoArgsConstructor
@AllArgsConstructor
@ToString
@Table(name = "satisfactiontemplatedetail")
public class SatisfactionTemplateDetail extends SuperSatisfactionDetail {
    @Id
    @SequenceGenerator(name = "satisfactiontemplatedetail_seq", sequenceName = "satisfactiontemplatedetail_seq", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.AUTO, generator = "satisfactiontemplatedetail_seq")
    private Long seq;

    @ManyToOne
    @JoinColumns({
            @JoinColumn(name = "satisfaction_template_seq")
    })
    @JsonIgnore
    private SatisfactionTemplate satisfactionTemplate;
}
