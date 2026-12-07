package com.chonnam.clu.program.services.Impl;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.chonnam.clu.program.models.views.ProgramReportAwardSummaryView;
import com.chonnam.clu.program.repositories.ProgramReportAwardSummaryViewRepository;
import com.chonnam.clu.program.services.ProgramReportAwardSummaryViewService;
import com.chonnam.clu.program.views.dto.ProgramReportAwardSummaryViewDto;
import com.chonnam.clu.utils.SearchParam;


@Service
public class ProgramReportAwardSummaryViewServiceImpl implements ProgramReportAwardSummaryViewService {
	
	private final Logger LOG = LogManager.getLogger(ProgramReportAwardSummaryViewService.class);

	@Autowired
	private ProgramReportAwardSummaryViewRepository programReportAwardSummaryViewRepository;

	@Override
	public <T> T findAll(SearchParam searchParam, Map<String, String> parameters) {
		T t = programReportAwardSummaryViewRepository.findAll(searchParam, parameters);
		return t;
	}

	@Override
	public <T> ResponseEntity<?> getListByProgramSeq(Long programSeq) {
		
		try {
			List<ProgramReportAwardSummaryView> programReportAwardSummaryViewList =  programReportAwardSummaryViewRepository.findByProgramSeq(programSeq);
			List<ProgramReportAwardSummaryViewDto> programReportAwardSummaryViewDtoList = new ArrayList<ProgramReportAwardSummaryViewDto>();
			for (int i = 0; i < programReportAwardSummaryViewList.size(); i++) {
				ProgramReportAwardSummaryView programReportAwardSummaryView = programReportAwardSummaryViewList.get(i);
				
				ProgramReportAwardSummaryViewDto dto = new ProgramReportAwardSummaryViewDto(programReportAwardSummaryView.getSeq(),
						programReportAwardSummaryView.getNo(), programReportAwardSummaryView.getProgramSeq(),
						programReportAwardSummaryView.getId(), programReportAwardSummaryView.getName(),
						programReportAwardSummaryView.getNameEn(), programReportAwardSummaryView.getAnnualSeq(),
						programReportAwardSummaryView.getAnnualName(), programReportAwardSummaryView.getUniversitySeq(),
						programReportAwardSummaryView.getUniversityCode(), programReportAwardSummaryView.getUniversityName(),
						programReportAwardSummaryView.getCourseSeq(), programReportAwardSummaryView.getCourseCode(),
						programReportAwardSummaryView.getCourseName(), programReportAwardSummaryView.getScheduleStartDate(),
						programReportAwardSummaryView.getScheduleEndDate(), programReportAwardSummaryView.getPeriod(),
						programReportAwardSummaryView.getProgramCode(), programReportAwardSummaryView.getProgramStatus(),
						programReportAwardSummaryView.getProgramStatusName(), programReportAwardSummaryView.getApplyDate(),
						programReportAwardSummaryView.getStaffSeq(), programReportAwardSummaryView.getStaffName(),
						programReportAwardSummaryView.getApproveDate(), programReportAwardSummaryView.getApproveStaffSeq(),
						programReportAwardSummaryView.getApproveStaffName(), programReportAwardSummaryView.getApproveDescription(),
						programReportAwardSummaryView.getReceiptDate(), programReportAwardSummaryView.getReceiptDateSeq(),
						programReportAwardSummaryView.getReceiptDateSeqString(), programReportAwardSummaryView.getReceiptStaffSeq(),
						programReportAwardSummaryView.getReceiptStaffName(), programReportAwardSummaryView.getReceiptDescription(),
						programReportAwardSummaryView.getMemberCount(), programReportAwardSummaryView.getTotalCount(),
						programReportAwardSummaryView.getRelationName(), programReportAwardSummaryView.getCooperationSeq(),
						programReportAwardSummaryView.getCooperationName(),
						programReportAwardSummaryView.getProgramClassificationSeq(),
						programReportAwardSummaryView.getProgramClassificationName(),
						programReportAwardSummaryView.getBusinessProgramSeq(),
						programReportAwardSummaryView.getBusinessProgramName(),
						programReportAwardSummaryView.getProgramBusinessSeq(), programReportAwardSummaryView.getProgramBusinessId(),
						programReportAwardSummaryView.getProgramBusinessName(), programReportAwardSummaryView.getProgramTopSeq(),
						programReportAwardSummaryView.getProgramTopId(), programReportAwardSummaryView.getProgramTopName(),
						programReportAwardSummaryView.getProgramBottomSeq(), programReportAwardSummaryView.getProgramBottomId(),
						programReportAwardSummaryView.getProgramBottomName(), programReportAwardSummaryView.getProgramTopBottomId(),
						programReportAwardSummaryView.getEtcParticipant(), programReportAwardSummaryView.getNote(),
						programReportAwardSummaryView.getUseClass(), programReportAwardSummaryView.getInserted(),
						programReportAwardSummaryView.getInsertedId(), programReportAwardSummaryView.getInsertedIp(),
						programReportAwardSummaryView.getUpdated(), programReportAwardSummaryView.getUpdatedId(),
						programReportAwardSummaryView.getUpdatedIp(), programReportAwardSummaryView.getTotalAmount(),  
						programReportAwardSummaryView.getBudgetPlanSeq(),
						programReportAwardSummaryView.getBudgetPlanDetailSeq(), programReportAwardSummaryView.getProgramBudgetSeq(),
						programReportAwardSummaryView.getProgramBudgetName(),
						programReportAwardSummaryView.getProgramBudgetAmount(), programReportAwardSummaryView.getProgramReportSeq(),
						programReportAwardSummaryView.getReportType(), programReportAwardSummaryView.getReportTypeName(),
						programReportAwardSummaryView.getDegree(), programReportAwardSummaryView.getProgramContent(),
						programReportAwardSummaryView.getReportTotalAmount(), programReportAwardSummaryView.getDetailSeq(),
						programReportAwardSummaryView.getDetaiNo(), programReportAwardSummaryView.getDetailName(),
						programReportAwardSummaryView.getType(), programReportAwardSummaryView.getTypeName(),
						programReportAwardSummaryView.getAwardApplyOrganization(),
						programReportAwardSummaryView.getAwardApplyName(), programReportAwardSummaryView.getAwardApplyPhone(),
						programReportAwardSummaryView.getAwardApplyStatus(),
						programReportAwardSummaryView.getAwardApplyStatusName(),
						programReportAwardSummaryView.getAwardApplyBusinessTeam(),
						programReportAwardSummaryView.getAwardApplyTotalAmount(),
						programReportAwardSummaryView.getAwardApplyDetailUniversityName(),
						programReportAwardSummaryView.getAwardApplyDetailCourseName(),
						programReportAwardSummaryView.getAwardApplyDetailDepartmentName(),
						programReportAwardSummaryView.getAwardApplyDetailStudentName(),
						programReportAwardSummaryView.getAwardApplyDetailStudentNo(),
						programReportAwardSummaryView.getAwardApplyDetailPhone(),
						programReportAwardSummaryView.getAwardApplyDetailEmail(),
						programReportAwardSummaryView.getAwardApplyDetailBank(),
						programReportAwardSummaryView.getAwardApplyDetailAccount(), programReportAwardSummaryView.getGub(),
						programReportAwardSummaryView.getGubName(), programReportAwardSummaryView.getClassification(),
						programReportAwardSummaryView.getClassificationName(), programReportAwardSummaryView.getBudgetSeq(),
						programReportAwardSummaryView.getBudgetName(), programReportAwardSummaryView.getAmount(),
						programReportAwardSummaryView.getProgramReviewCount(), programReportAwardSummaryView.getSatisfactionCount(),
						programReportAwardSummaryView.getData());
				
				programReportAwardSummaryViewDtoList.add(dto);

			}
			return new ResponseEntity<Object>(programReportAwardSummaryViewList, HttpStatus.OK);
			
		} catch (Exception e) {
			e.printStackTrace();
			LOG.error("getListByProgramCode error : " + e.getMessage());
			return new ResponseEntity<>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);		
		}		
	}
	
	@Override
	public <T> ResponseEntity<?> getListByProgramCode(String programCode) {
		
		try {
			List<ProgramReportAwardSummaryView> programReportAwardSummaryViewList =  programReportAwardSummaryViewRepository.findByProgramCode(programCode);
			List<ProgramReportAwardSummaryViewDto> programReportAwardSummaryViewDtoList = new ArrayList<ProgramReportAwardSummaryViewDto>();
			for (int i = 0; i < programReportAwardSummaryViewList.size(); i++) {
				ProgramReportAwardSummaryView programReportAwardSummaryView = programReportAwardSummaryViewList.get(i);
				
				ProgramReportAwardSummaryViewDto dto = new ProgramReportAwardSummaryViewDto(programReportAwardSummaryView.getSeq(),
						programReportAwardSummaryView.getNo(), programReportAwardSummaryView.getProgramSeq(),
						programReportAwardSummaryView.getId(), programReportAwardSummaryView.getName(),
						programReportAwardSummaryView.getNameEn(), programReportAwardSummaryView.getAnnualSeq(),
						programReportAwardSummaryView.getAnnualName(), programReportAwardSummaryView.getUniversitySeq(),
						programReportAwardSummaryView.getUniversityCode(), programReportAwardSummaryView.getUniversityName(),
						programReportAwardSummaryView.getCourseSeq(), programReportAwardSummaryView.getCourseCode(),
						programReportAwardSummaryView.getCourseName(), programReportAwardSummaryView.getScheduleStartDate(),
						programReportAwardSummaryView.getScheduleEndDate(), programReportAwardSummaryView.getPeriod(),
						programReportAwardSummaryView.getProgramCode(), programReportAwardSummaryView.getProgramStatus(),
						programReportAwardSummaryView.getProgramStatusName(), programReportAwardSummaryView.getApplyDate(),
						programReportAwardSummaryView.getStaffSeq(), programReportAwardSummaryView.getStaffName(),
						programReportAwardSummaryView.getApproveDate(), programReportAwardSummaryView.getApproveStaffSeq(),
						programReportAwardSummaryView.getApproveStaffName(), programReportAwardSummaryView.getApproveDescription(),
						programReportAwardSummaryView.getReceiptDate(), programReportAwardSummaryView.getReceiptDateSeq(),
						programReportAwardSummaryView.getReceiptDateSeqString(), programReportAwardSummaryView.getReceiptStaffSeq(),
						programReportAwardSummaryView.getReceiptStaffName(), programReportAwardSummaryView.getReceiptDescription(),
						programReportAwardSummaryView.getMemberCount(), programReportAwardSummaryView.getTotalCount(),
						programReportAwardSummaryView.getRelationName(), programReportAwardSummaryView.getCooperationSeq(),
						programReportAwardSummaryView.getCooperationName(),
						programReportAwardSummaryView.getProgramClassificationSeq(),
						programReportAwardSummaryView.getProgramClassificationName(),
						programReportAwardSummaryView.getBusinessProgramSeq(),
						programReportAwardSummaryView.getBusinessProgramName(),
						programReportAwardSummaryView.getProgramBusinessSeq(), programReportAwardSummaryView.getProgramBusinessId(),
						programReportAwardSummaryView.getProgramBusinessName(), programReportAwardSummaryView.getProgramTopSeq(),
						programReportAwardSummaryView.getProgramTopId(), programReportAwardSummaryView.getProgramTopName(),
						programReportAwardSummaryView.getProgramBottomSeq(), programReportAwardSummaryView.getProgramBottomId(),
						programReportAwardSummaryView.getProgramBottomName(), programReportAwardSummaryView.getProgramTopBottomId(),
						programReportAwardSummaryView.getEtcParticipant(), programReportAwardSummaryView.getNote(),
						programReportAwardSummaryView.getUseClass(), programReportAwardSummaryView.getInserted(),
						programReportAwardSummaryView.getInsertedId(), programReportAwardSummaryView.getInsertedIp(),
						programReportAwardSummaryView.getUpdated(), programReportAwardSummaryView.getUpdatedId(),
						programReportAwardSummaryView.getUpdatedIp(), programReportAwardSummaryView.getTotalAmount(),   
						programReportAwardSummaryView.getBudgetPlanSeq(),
						programReportAwardSummaryView.getBudgetPlanDetailSeq(), programReportAwardSummaryView.getProgramBudgetSeq(),
						programReportAwardSummaryView.getProgramBudgetName(),
						programReportAwardSummaryView.getProgramBudgetAmount(), programReportAwardSummaryView.getProgramReportSeq(),
						programReportAwardSummaryView.getReportType(), programReportAwardSummaryView.getReportTypeName(),
						programReportAwardSummaryView.getDegree(), programReportAwardSummaryView.getProgramContent(),
						programReportAwardSummaryView.getReportTotalAmount(), programReportAwardSummaryView.getDetailSeq(),
						programReportAwardSummaryView.getDetaiNo(), programReportAwardSummaryView.getDetailName(),
						programReportAwardSummaryView.getType(), programReportAwardSummaryView.getTypeName(),
						programReportAwardSummaryView.getAwardApplyOrganization(),
						programReportAwardSummaryView.getAwardApplyName(), programReportAwardSummaryView.getAwardApplyPhone(),
						programReportAwardSummaryView.getAwardApplyStatus(),
						programReportAwardSummaryView.getAwardApplyStatusName(),
						programReportAwardSummaryView.getAwardApplyBusinessTeam(),
						programReportAwardSummaryView.getAwardApplyTotalAmount(),
						programReportAwardSummaryView.getAwardApplyDetailUniversityName(),
						programReportAwardSummaryView.getAwardApplyDetailCourseName(),
						programReportAwardSummaryView.getAwardApplyDetailDepartmentName(),
						programReportAwardSummaryView.getAwardApplyDetailStudentName(),
						programReportAwardSummaryView.getAwardApplyDetailStudentNo(),
						programReportAwardSummaryView.getAwardApplyDetailPhone(),
						programReportAwardSummaryView.getAwardApplyDetailEmail(),
						programReportAwardSummaryView.getAwardApplyDetailBank(),
						programReportAwardSummaryView.getAwardApplyDetailAccount(), programReportAwardSummaryView.getGub(),
						programReportAwardSummaryView.getGubName(), programReportAwardSummaryView.getClassification(),
						programReportAwardSummaryView.getClassificationName(), programReportAwardSummaryView.getBudgetSeq(),
						programReportAwardSummaryView.getBudgetName(), programReportAwardSummaryView.getAmount(),
						programReportAwardSummaryView.getProgramReviewCount(), programReportAwardSummaryView.getSatisfactionCount(),
						programReportAwardSummaryView.getData());

				programReportAwardSummaryViewDtoList.add(dto);

			}
			return new ResponseEntity<Object>(programReportAwardSummaryViewList, HttpStatus.OK);
			
		} catch (Exception e) {
			e.printStackTrace();
			LOG.error("getListByProgramCode error : " + e.getMessage());
			return new ResponseEntity<>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);		
		}		
	}
	
}
