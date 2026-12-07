package com.chonnam.clu.mails.VO;

import com.chonnam.clu.mails.DTO.AccountDTO;
import lombok.*;

import java.util.List;

@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Getter
public class AccountVO {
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
    private List<AccountDTO> dataset;
}
