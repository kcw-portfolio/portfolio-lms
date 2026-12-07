package com.chonnam.clu.mails.VO;

import com.chonnam.clu.mails.DTO.ConfirmerDTO;
import lombok.*;

import java.util.List;

@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Getter
public class ConfirmerVO {
    private long total;
    private List<ConfirmerDTO> dataset;
}
