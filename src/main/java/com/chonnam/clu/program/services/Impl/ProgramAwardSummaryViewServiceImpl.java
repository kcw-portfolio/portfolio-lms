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

import com.chonnam.clu.program.models.views.ProgramAwardSummaryView;
import com.chonnam.clu.program.repositories.ProgramAwardSummaryViewRepository;
import com.chonnam.clu.program.services.ProgramAwardSummaryViewService;
import com.chonnam.clu.program.views.dto.ProgramAwardSummaryViewDto;
import com.chonnam.clu.utils.SearchParam;


@Service
public class ProgramAwardSummaryViewServiceImpl implements ProgramAwardSummaryViewService {
	
	private final Logger LOG = LogManager.getLogger(ProgramAwardSummaryViewService.class);

	@Autowired
	private ProgramAwardSummaryViewRepository programAwardSummaryViewRepository;

	@Override
	public <T> T findAll(SearchParam searchParam, Map<String, String> parameters) {
		T t = programAwardSummaryViewRepository.findAll(searchParam, parameters);
		return t;
	}

	@Override
	public <T> ResponseEntity<?> getListByProgramSeq(Long programSeq) {
		
		try {
			List<ProgramAwardSummaryView> programAwardSummaryViewList =  programAwardSummaryViewRepository.findByProgramSeq(programSeq);
			List<ProgramAwardSummaryViewDto> programAwardSummaryViewDtoList = new ArrayList<ProgramAwardSummaryViewDto>();
			for (int i = 0; i < programAwardSummaryViewList.size(); i++) {
				ProgramAwardSummaryView programAwardSummaryView = programAwardSummaryViewList.get(i);
				
				ProgramAwardSummaryViewDto dto = new ProgramAwardSummaryViewDto(programAwardSummaryView.getSeq(),
						programAwardSummaryView.getNo(), programAwardSummaryView.getProgramSeq(),
						programAwardSummaryView.getId(), programAwardSummaryView.getName(),
						programAwardSummaryView.getNameEn(), programAwardSummaryView.getAnnualSeq(),
						programAwardSummaryView.getAnnualName(), programAwardSummaryView.getUniversitySeq(),
						programAwardSummaryView.getUniversityCode(), programAwardSummaryView.getUniversityName(),
						programAwardSummaryView.getCourseSeq(), programAwardSummaryView.getCourseCode(),
						programAwardSummaryView.getCourseName(), programAwardSummaryView.getScheduleStartDate(),
						programAwardSummaryView.getScheduleEndDate(), programAwardSummaryView.getPeriod(),
						programAwardSummaryView.getProgramCode(), programAwardSummaryView.getProgramStatus(),
						programAwardSummaryView.getProgramStatusName(), programAwardSummaryView.getApplyDate(),
						programAwardSummaryView.getStaffSeq(), programAwardSummaryView.getStaffName(),
						programAwardSummaryView.getApproveDate(), programAwardSummaryView.getApproveStaffSeq(),
						programAwardSummaryView.getApproveStaffName(), programAwardSummaryView.getApproveDescription(),
						programAwardSummaryView.getReceiptDate(), programAwardSummaryView.getReceiptDateSeq(),
						programAwardSummaryView.getReceiptDateSeqString(), programAwardSummaryView.getReceiptStaffSeq(),
						programAwardSummaryView.getReceiptStaffName(), programAwardSummaryView.getReceiptDescription(),
						programAwardSummaryView.getMemberCount(), programAwardSummaryView.getTotalCount(),
						programAwardSummaryView.getRelationName(), programAwardSummaryView.getCooperationSeq(),
						programAwardSummaryView.getCooperationName(),
						programAwardSummaryView.getProgramClassificationSeq(),
						programAwardSummaryView.getProgramClassificationName(),
						programAwardSummaryView.getBusinessProgramSeq(),
						programAwardSummaryView.getBusinessProgramName(),
						programAwardSummaryView.getProgramBusinessSeq(), programAwardSummaryView.getProgramBusinessId(),
						programAwardSummaryView.getProgramBusinessName(), programAwardSummaryView.getProgramTopSeq(),
						programAwardSummaryView.getProgramTopId(), programAwardSummaryView.getProgramTopName(),
						programAwardSummaryView.getProgramBottomSeq(), programAwardSummaryView.getProgramBottomId(),
						programAwardSummaryView.getProgramBottomName(), programAwardSummaryView.getProgramTopBottomId(),
						programAwardSummaryView.getEtcParticipant(), programAwardSummaryView.getNote(),
						programAwardSummaryView.getUseClass(), programAwardSummaryView.getInserted(),
						programAwardSummaryView.getInsertedId(), programAwardSummaryView.getInsertedIp(),
						programAwardSummaryView.getUpdated(), programAwardSummaryView.getUpdatedId(),
						programAwardSummaryView.getUpdatedIp(), programAwardSummaryView.getTotalAmount(), 
						programAwardSummaryView.getBudgetPlanSeq(),
						programAwardSummaryView.getBudgetPlanDetailSeq(), programAwardSummaryView.getProgramBudgetSeq(),
						programAwardSummaryView.getProgramBudgetName(),
						programAwardSummaryView.getProgramBudgetAmount(), programAwardSummaryView.getProgramReportSeq(),
						programAwardSummaryView.getReportType(), programAwardSummaryView.getReportTypeName(),
						programAwardSummaryView.getDegree(), programAwardSummaryView.getProgramContent(),
						programAwardSummaryView.getReportTotalAmount(), programAwardSummaryView.getDetailSeq(),
						programAwardSummaryView.getDetaiNo(), programAwardSummaryView.getDetailName(),
						programAwardSummaryView.getType(), programAwardSummaryView.getTypeName(),
						programAwardSummaryView.getAwardApplyOrganization(),
						programAwardSummaryView.getAwardApplyName(), programAwardSummaryView.getAwardApplyPhone(),
						programAwardSummaryView.getAwardApplyStatus(),
						programAwardSummaryView.getAwardApplyStatusName(),
						programAwardSummaryView.getAwardApplyBusinessTeam(),
						programAwardSummaryView.getAwardApplyTotalAmount(),
						programAwardSummaryView.getAwardApplyDetailUniversityName(),
						programAwardSummaryView.getAwardApplyDetailCourseName(),
						programAwardSummaryView.getAwardApplyDetailDepartmentName(),
						programAwardSummaryView.getAwardApplyDetailStudentName(),
						programAwardSummaryView.getAwardApplyDetailStudentNo(),
						programAwardSummaryView.getAwardApplyDetailPhone(),
						programAwardSummaryView.getAwardApplyDetailEmail(),
						programAwardSummaryView.getAwardApplyDetailBank(),
						programAwardSummaryView.getAwardApplyDetailAccount(), programAwardSummaryView.getGub(),
						programAwardSummaryView.getGubName(), programAwardSummaryView.getClassification(),
						programAwardSummaryView.getClassificationName(), programAwardSummaryView.getBudgetSeq(),
						programAwardSummaryView.getBudgetName(), programAwardSummaryView.getAmount(),
						programAwardSummaryView.getProgramReviewCount(), programAwardSummaryView.getSatisfactionCount(),
						programAwardSummaryView.getData());
				
				programAwardSummaryViewDtoList.add(dto);

			}
			return new ResponseEntity<Object>(programAwardSummaryViewList, HttpStatus.OK);
			
		} catch (Exception e) {
			e.printStackTrace();
			LOG.error("getListByProgramCode error : " + e.getMessage());
			return new ResponseEntity<>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);		
		}		
	}
	
	@Override
	public <T> ResponseEntity<?> getListByProgramCode(String programCode) {
		
		try {
			List<ProgramAwardSummaryView> programAwardSummaryViewList =  programAwardSummaryViewRepository.findByProgramCode(programCode);
			List<ProgramAwardSummaryViewDto> programAwardSummaryViewDtoList = new ArrayList<ProgramAwardSummaryViewDto>();
			for (int i = 0; i < programAwardSummaryViewList.size(); i++) {
				ProgramAwardSummaryView programAwardSummaryView = programAwardSummaryViewList.get(i);
				
				ProgramAwardSummaryViewDto dto = new ProgramAwardSummaryViewDto(programAwardSummaryView.getSeq(),
						programAwardSummaryView.getNo(), programAwardSummaryView.getProgramSeq(),
						programAwardSummaryView.getId(), programAwardSummaryView.getName(),
						programAwardSummaryView.getNameEn(), programAwardSummaryView.getAnnualSeq(),
						programAwardSummaryView.getAnnualName(), programAwardSummaryView.getUniversitySeq(),
						programAwardSummaryView.getUniversityCode(), programAwardSummaryView.getUniversityName(),
						programAwardSummaryView.getCourseSeq(), programAwardSummaryView.getCourseCode(),
						programAwardSummaryView.getCourseName(), programAwardSummaryView.getScheduleStartDate(),
						programAwardSummaryView.getScheduleEndDate(), programAwardSummaryView.getPeriod(),
						programAwardSummaryView.getProgramCode(), programAwardSummaryView.getProgramStatus(),
						programAwardSummaryView.getProgramStatusName(), programAwardSummaryView.getApplyDate(),
						programAwardSummaryView.getStaffSeq(), programAwardSummaryView.getStaffName(),
						programAwardSummaryView.getApproveDate(), programAwardSummaryView.getApproveStaffSeq(),
						programAwardSummaryView.getApproveStaffName(), programAwardSummaryView.getApproveDescription(),
						programAwardSummaryView.getReceiptDate(), programAwardSummaryView.getReceiptDateSeq(),
						programAwardSummaryView.getReceiptDateSeqString(), programAwardSummaryView.getReceiptStaffSeq(),
						programAwardSummaryView.getReceiptStaffName(), programAwardSummaryView.getReceiptDescription(),
						programAwardSummaryView.getMemberCount(), programAwardSummaryView.getTotalCount(),
						programAwardSummaryView.getRelationName(), programAwardSummaryView.getCooperationSeq(),
						programAwardSummaryView.getCooperationName(),
						programAwardSummaryView.getProgramClassificationSeq(),
						programAwardSummaryView.getProgramClassificationName(),
						programAwardSummaryView.getBusinessProgramSeq(),
						programAwardSummaryView.getBusinessProgramName(),
						programAwardSummaryView.getProgramBusinessSeq(), programAwardSummaryView.getProgramBusinessId(),
						programAwardSummaryView.getProgramBusinessName(), programAwardSummaryView.getProgramTopSeq(),
						programAwardSummaryView.getProgramTopId(), programAwardSummaryView.getProgramTopName(),
						programAwardSummaryView.getProgramBottomSeq(), programAwardSummaryView.getProgramBottomId(),
						programAwardSummaryView.getProgramBottomName(), programAwardSummaryView.getProgramTopBottomId(),
						programAwardSummaryView.getEtcParticipant(), programAwardSummaryView.getNote(),
						programAwardSummaryView.getUseClass(), programAwardSummaryView.getInserted(),
						programAwardSummaryView.getInsertedId(), programAwardSummaryView.getInsertedIp(),
						programAwardSummaryView.getUpdated(), programAwardSummaryView.getUpdatedId(),
						programAwardSummaryView.getUpdatedIp(),  programAwardSummaryView.getTotalAmount(),  
						programAwardSummaryView.getBudgetPlanSeq(),
						programAwardSummaryView.getBudgetPlanDetailSeq(), programAwardSummaryView.getProgramBudgetSeq(),
						programAwardSummaryView.getProgramBudgetName(),
						programAwardSummaryView.getProgramBudgetAmount(), programAwardSummaryView.getProgramReportSeq(),
						programAwardSummaryView.getReportType(), programAwardSummaryView.getReportTypeName(),
						programAwardSummaryView.getDegree(), programAwardSummaryView.getProgramContent(),
						programAwardSummaryView.getReportTotalAmount(), programAwardSummaryView.getDetailSeq(),
						programAwardSummaryView.getDetaiNo(), programAwardSummaryView.getDetailName(),
						programAwardSummaryView.getType(), programAwardSummaryView.getTypeName(),
						programAwardSummaryView.getAwardApplyOrganization(),
						programAwardSummaryView.getAwardApplyName(), programAwardSummaryView.getAwardApplyPhone(),
						programAwardSummaryView.getAwardApplyStatus(),
						programAwardSummaryView.getAwardApplyStatusName(),
						programAwardSummaryView.getAwardApplyBusinessTeam(),
						programAwardSummaryView.getAwardApplyTotalAmount(),
						programAwardSummaryView.getAwardApplyDetailUniversityName(),
						programAwardSummaryView.getAwardApplyDetailCourseName(),
						programAwardSummaryView.getAwardApplyDetailDepartmentName(),
						programAwardSummaryView.getAwardApplyDetailStudentName(),
						programAwardSummaryView.getAwardApplyDetailStudentNo(),
						programAwardSummaryView.getAwardApplyDetailPhone(),
						programAwardSummaryView.getAwardApplyDetailEmail(),
						programAwardSummaryView.getAwardApplyDetailBank(),
						programAwardSummaryView.getAwardApplyDetailAccount(), programAwardSummaryView.getGub(),
						programAwardSummaryView.getGubName(), programAwardSummaryView.getClassification(),
						programAwardSummaryView.getClassificationName(), programAwardSummaryView.getBudgetSeq(),
						programAwardSummaryView.getBudgetName(), programAwardSummaryView.getAmount(),
						programAwardSummaryView.getProgramReviewCount(), programAwardSummaryView.getSatisfactionCount(),
						programAwardSummaryView.getData());

				programAwardSummaryViewDtoList.add(dto);

			}
			return new ResponseEntity<Object>(programAwardSummaryViewList, HttpStatus.OK);
			
		} catch (Exception e) {
			e.printStackTrace();
			LOG.error("getListByProgramCode error : " + e.getMessage());
			return new ResponseEntity<>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);		
		}		
	}
	
}
