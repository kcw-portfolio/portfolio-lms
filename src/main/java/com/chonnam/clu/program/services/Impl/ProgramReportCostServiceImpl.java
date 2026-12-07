package com.chonnam.clu.program.services.Impl;

import java.util.List;
import java.util.stream.Collectors;

import javax.transaction.Transactional;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chonnam.clu.program.dto.ProgramReportCostDto;
import com.chonnam.clu.program.models.CommonCode;
import com.chonnam.clu.program.models.ProgramReport;
import com.chonnam.clu.program.models.ProgramReportCost;
import com.chonnam.clu.program.repositories.CommonCodeRepository;
import com.chonnam.clu.program.repositories.ProgramReportCostRepository;
import com.chonnam.clu.program.services.ProgramReportCostService;

@Service
public class ProgramReportCostServiceImpl implements ProgramReportCostService {
	
	private final Logger LOG = LogManager.getLogger(ProgramReportCostServiceImpl.class);

    @Autowired
    private ProgramReportCostRepository programReportCostDAO;
    
    @Autowired
    private CommonCodeRepository commonCodeDAO;
    
    
   
    @Override
    public List<ProgramReportCost> saveAll(List<ProgramReportCostDto.Req> costDtoList) {
    	try {
    		List<ProgramReportCost> costs =
                    costDtoList.stream().map(ProgramReportCostDto.Req::toEntity).collect(Collectors.toList());
            CommonCode code = null;
            for(ProgramReportCost reportCost: costs) {
            	code = commonCodeDAO.findBySeq(reportCost.getBudgetSeq());
            	reportCost.changeClassification(code.isScholarShip());
            }
            
            return programReportCostDAO.saveAll(costs);
            
		} catch (Exception e) {
			e.printStackTrace();
			return null;
		}
        
    }

    @Transactional
    @Override
    public boolean delete(Long seq) {

        programReportCostDAO.deleteById(seq);
        return true;
    }

    @Override
    @Transactional
    public List<ProgramReportCost> updateAll(List<ProgramReportCostDto.Req> costLists) {

        if(costLists.size()!=0){
            ProgramReport programReport = costLists.get(0).getProgramReport();
            if(programReport != null) {
            	for (ProgramReportCostDto.Req req : costLists) {
					if(req.getBudgetSeq() == null) {
						LOG.error("budgetSeq is null");
						return null;
					}
				}
                deleteAll(programReport);
            }

        }
        return saveAll(costLists);
    }

    @Override
    public void deleteAll(ProgramReport programReport) {
        programReportCostDAO.deleteByProgramReport(programReport);
    }
}
