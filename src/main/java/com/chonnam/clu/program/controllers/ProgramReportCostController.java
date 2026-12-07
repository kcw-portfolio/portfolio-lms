package com.chonnam.clu.program.controllers;

import com.chonnam.clu.program.dto.ProgramReportCostDto;
import com.chonnam.clu.program.models.ProgramReport;
import com.chonnam.clu.program.models.ProgramReportCost;
import com.chonnam.clu.program.repositories.ProgramReportCostRepository;
import com.chonnam.clu.program.services.ProgramReportCostService;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/programs/programreports/costs")
public class ProgramReportCostController {

    @Autowired
    private ProgramReportCostService programReportCostService;


    private static Logger LOG = LogManager.getLogger(ProgramReportCostController.class);

    @RequestMapping(method = RequestMethod.POST)
    @ResponseStatus(value = HttpStatus.OK)
    public List<ProgramReportCost> saveAll(@RequestBody List<ProgramReportCostDto.Req> programReportCosts){
        return programReportCostService.saveAll(programReportCosts);
    }

    @RequestMapping(method = RequestMethod.DELETE,value="/{seq}")
    @ResponseStatus(value = HttpStatus.OK)
    public boolean delete(@PathVariable final Long seq){
            return programReportCostService.delete(seq);
    }


    @RequestMapping(method = RequestMethod.PUT)
    @ResponseStatus(value = HttpStatus.OK)
    public List<ProgramReportCost> update(@RequestBody List<ProgramReportCostDto.Req> requestList){
        return programReportCostService.updateAll(requestList);
    }


}
