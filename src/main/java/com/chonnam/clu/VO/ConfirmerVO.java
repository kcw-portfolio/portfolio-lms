package com.chonnam.clu.VO;

import lombok.*;

import java.util.List;

import com.chonnam.clu.program.dto.ConfirmerDTO;

@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Getter
public class ConfirmerVO {
    private long total;
    private List<ConfirmerDTO> dataset;
}
