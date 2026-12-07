package com.chonnam.clu.program.dto;

import lombok.*;

import javax.validation.constraints.NegativeOrZero;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ProgramApplyResp {

    int total;
    List<ProgramApplyReview> applyReviews;

    @Getter
    @Setter
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class ProgramApplyReview{
        private Long seq;
        private String universityName;
        private String programName;
        private String courseName;
        private int count;
    }

}
