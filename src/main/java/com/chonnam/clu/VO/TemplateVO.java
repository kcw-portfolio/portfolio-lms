package com.chonnam.clu.VO;

import lombok.*;

import java.util.List;

import com.chonnam.clu.program.dto.TemplateDTO;

@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Getter
public class TemplateVO {
//    private String page;
//    private String limit;
//    private String keyword;
//
//    private String[] target;
//
//    private HashMap<String, String> sort; // key : Sort Column, value : Sort Direction(asc/desc)
//    private String[] path;			//1:1 mulit search
//
//    private String filter;			//요청 지정 항목만 반환

    private long total;
    private List<TemplateDTO> dataset;
}
