package com.chonnam.clu.program.services;

import com.chonnam.clu.program.dto.ProgramReportCostDto;
import com.chonnam.clu.program.models.Program;
import com.chonnam.clu.program.models.ProgramReport;
import com.chonnam.clu.program.models.ProgramReportCost;

import java.util.List;

public interface ProgramReportCostService {

    public List<ProgramReportCost> saveAll(List<ProgramReportCostDto.Req> costDtos);
    boolean delete(Long seq);
    List<ProgramReportCost> updateAll(List<ProgramReportCostDto.Req> costLists);
    void deleteAll(ProgramReport programReport);
}
