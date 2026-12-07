package com.chonnam.clu.program.models;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import javax.persistence.*;

@Embeddable
@NoArgsConstructor
@Setter
@Getter
public class ReportContent {



    /*프로그램 내용 및 결과 내용*/

    @Column(name="program_content",columnDefinition = "TEXT")
    private String programContent;

    /*지도교수*/
    @Column(name="adviser")
    private String adviser;

    /*책임교수*/
    @Column(name="professor")
    private String professor;

    /*일시 */
    @Column(name="date")
    private String date;

    /*장소*/
    @Column(name="place")
    private String place;

    /*참여 인원*/
    @Column(name="join_count")
    private Integer joinCount;

    /*참여 대상*/
    @Column(name="join_target")
    private String joinTarget;

    /*세부 내용*/
    @Column(name="detail_content",columnDefinition = "TEXT")
    private String detailContent;

    /*주요 내용 */
    @Column(name="major_content",columnDefinition = "TEXT")
    private String majorContent;


    /*사업 효과*/
    @Column(name="business_effect",columnDefinition = "TEXT")
    private String businessEffect;

    /*향후 계획 */
    @Column(name="plan",columnDefinition = "TEXT")
    private String plan;

}
