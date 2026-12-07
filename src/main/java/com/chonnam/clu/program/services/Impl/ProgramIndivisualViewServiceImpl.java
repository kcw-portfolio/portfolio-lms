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

import com.chonnam.clu.program.models.views.ProgramView;
import com.chonnam.clu.program.repositories.ProgramIndivisualViewRepository;
import com.chonnam.clu.program.services.ProgramIndivisualViewService;
import com.chonnam.clu.program.views.dto.ProgramViewDto;
import com.chonnam.clu.utils.SearchParam;


@Service
public class ProgramIndivisualViewServiceImpl implements ProgramIndivisualViewService {
	
	private final Logger LOG = LogManager.getLogger(ProgramIndivisualViewService.class);

	@Autowired
	private ProgramIndivisualViewRepository programIndivisualViewRepository;

	@Override
	public <T> T findAll(SearchParam searchParam, Map<String, String> parameters) {
		T t = programIndivisualViewRepository.findAll(searchParam, parameters);
		return t;
	}

	@Override
	public <T> ResponseEntity<?> getListByProgramSeq(Long programSeq) {
		
		try {
			List<ProgramView> programViewList =  programIndivisualViewRepository.findByProgramSeq(programSeq);
			List<ProgramViewDto> programViewDtoList = new ArrayList<ProgramViewDto>();
			for (int i = 0; i < programViewList.size(); i++) {
				ProgramView programView = programViewList.get(i);
				
				ProgramViewDto dto = new ProgramViewDto(programView.getSeq(), programView.getNo(),
						programView.getProgramSeq(), programView.getId(), programView.getName(),
						programView.getNameEn(), programView.getAnnualSeq(), programView.getAnnualName(),
						programView.getUniversitySeq(), programView.getUniversityCode(),
						programView.getUniversityName(), programView.getCourseSeq(), programView.getCourseCode(),
						programView.getCourseName(), programView.getScheduleStartDate(),
						programView.getScheduleEndDate(), programView.getPeriod(), programView.getProgramCode(),
						programView.getProgramStatus(), programView.getProgramStatusName(), programView.getApplyDate(),
						programView.getStaffSeq(), programView.getStaffName(), programView.getApproveDate(),
						programView.getApproveStaffSeq(), programView.getApproveStaffName(),
						programView.getApproveDescription(), programView.getReceiptDate(),
						programView.getReceiptDateSeq(), programView.getReceiptDateSeqString(),
						programView.getReceiptStaffSeq(), programView.getReceiptStaffName(),
						programView.getReceiptDescription(), programView.getMemberCount(), programView.getTotalCount(),
						programView.getRelationName(), programView.getCooperationSeq(),
						programView.getCooperationName(), programView.getProgramClassificationSeq(),
						programView.getProgramClassificationName(), programView.getBusinessProgramSeq(),
						programView.getBusinessProgramName(), programView.getProgramBusinessSeq(),
						programView.getProgramBusinessId(), programView.getProgramBusinessName(),
						programView.getProgramTopSeq(), programView.getProgramTopId(), programView.getProgramTopName(),
						programView.getProgramBottomSeq(), programView.getProgramBottomId(),
						programView.getProgramBottomName(), programView.getProgramTopBottomId(),
						programView.getEtcParticipant(), programView.getNote(), programView.getUseClass(),
						programView.getInserted(), programView.getInsertedId(), programView.getInsertedIp(),
						programView.getUpdated(), programView.getUpdatedId(), programView.getUpdatedIp(),
						programView.getTotalAmount(), 
						programView.getBudgetPlanSeq(), programView.getBudgetPlanDetailSeq(),
						programView.getProgramBudgetSeq(), programView.getProgramBudgetName(),
						programView.getProgramBudgetAmount(), programView.getProgramReportSeq(),
						programView.getReportType(), programView.getReportTypeName(), programView.getDegree(),
						programView.getProgramContent(), programView.getReportTotalAmount(), programView.getDetailSeq(),
						programView.getDetaiNo(), programView.getDetailName(),
						programView.getType(), programView.getReportTypeName(),
						programView.getAwardApplyOrganization(), programView.getAwardApplyName(),
						programView.getAwardApplyPhone(), programView.getAwardApplyStatus(),
						programView.getAwardApplyStatusName(), programView.getAwardApplyBusinessTeam(),
						programView.getAwardApplyTotalAmount(), programView.getAwardApplyDetailUniversityName(),
						programView.getAwardApplyDetailCourseName(), programView.getAwardApplyDetailDepartmentName(),
						programView.getAwardApplyDetailStudentName(), programView.getAwardApplyDetailStudentNo(),
						programView.getAwardApplyDetailPhone(), programView.getAwardApplyDetailEmail(),
						programView.getAwardApplyDetailBank(), programView.getAwardApplyDetailAccount(),
						programView.getGub(), programView.getGubName(), programView.getClassification(),
						programView.getClassificationName(), programView.getBudgetSeq(), programView.getBudgetName(),
						programView.getAmount(), programView.getProgramReviewCount(),
						programView.getSatisfactionCount(), programView.getData());
				
				programViewDtoList.add(dto);

			}
			return new ResponseEntity<Object>(programViewList, HttpStatus.OK);
			
		} catch (Exception e) {
			e.printStackTrace();
			LOG.error("getListByProgramCode error : " + e.getMessage());
			return new ResponseEntity<>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);		
		}		
	}
	
	@Override
	public <T> ResponseEntity<?> getListByProgramCode(String programCode) {
		
		try {
			List<ProgramView> programViewList =  programIndivisualViewRepository.findByProgramCode(programCode);
			List<ProgramViewDto> programViewDtoList = new ArrayList<ProgramViewDto>();
			for (int i = 0; i < programViewList.size(); i++) {
				ProgramView programView = programViewList.get(i);
				
				ProgramViewDto dto = new ProgramViewDto(programView.getSeq(), programView.getNo(),
						programView.getProgramSeq(), programView.getId(), programView.getName(),
						programView.getNameEn(), programView.getAnnualSeq(), programView.getAnnualName(),
						programView.getUniversitySeq(), programView.getUniversityCode(),
						programView.getUniversityName(), programView.getCourseSeq(), programView.getCourseCode(),
						programView.getCourseName(), programView.getScheduleStartDate(),
						programView.getScheduleEndDate(), programView.getPeriod(), programView.getProgramCode(),
						programView.getProgramStatus(), programView.getProgramStatusName(), programView.getApplyDate(),
						programView.getStaffSeq(), programView.getStaffName(), programView.getApproveDate(),
						programView.getApproveStaffSeq(), programView.getApproveStaffName(),
						programView.getApproveDescription(), programView.getReceiptDate(),
						programView.getReceiptDateSeq(), programView.getReceiptDateSeqString(),
						programView.getReceiptStaffSeq(), programView.getReceiptStaffName(),
						programView.getReceiptDescription(), programView.getMemberCount(), programView.getTotalCount(),
						programView.getRelationName(), programView.getCooperationSeq(),
						programView.getCooperationName(), programView.getProgramClassificationSeq(),
						programView.getProgramClassificationName(), programView.getBusinessProgramSeq(),
						programView.getBusinessProgramName(), programView.getProgramBusinessSeq(),
						programView.getProgramBusinessId(), programView.getProgramBusinessName(),
						programView.getProgramTopSeq(), programView.getProgramTopId(), programView.getProgramTopName(),
						programView.getProgramBottomSeq(), programView.getProgramBottomId(),
						programView.getProgramBottomName(), programView.getProgramTopBottomId(),
						programView.getEtcParticipant(), programView.getNote(), programView.getUseClass(),
						programView.getInserted(), programView.getInsertedId(), programView.getInsertedIp(),
						programView.getUpdated(), programView.getUpdatedId(), programView.getUpdatedIp(),
						programView.getTotalAmount(), 
						programView.getBudgetPlanSeq(), programView.getBudgetPlanDetailSeq(),
						programView.getProgramBudgetSeq(), programView.getProgramBudgetName(),
						programView.getProgramBudgetAmount(), programView.getProgramReportSeq(),
						programView.getReportType(), programView.getReportTypeName(), programView.getDegree(),
						programView.getProgramContent(), programView.getReportTotalAmount(), programView.getDetailSeq(),
						programView.getDetaiNo(), programView.getDetailName(),
						programView.getType(), programView.getReportTypeName(),
						programView.getAwardApplyOrganization(), programView.getAwardApplyName(),
						programView.getAwardApplyPhone(), programView.getAwardApplyStatus(),
						programView.getAwardApplyStatusName(), programView.getAwardApplyBusinessTeam(),
						programView.getAwardApplyTotalAmount(), programView.getAwardApplyDetailUniversityName(),
						programView.getAwardApplyDetailCourseName(), programView.getAwardApplyDetailDepartmentName(),
						programView.getAwardApplyDetailStudentName(), programView.getAwardApplyDetailStudentNo(),
						programView.getAwardApplyDetailPhone(), programView.getAwardApplyDetailEmail(),
						programView.getAwardApplyDetailBank(), programView.getAwardApplyDetailAccount(),
						programView.getGub(), programView.getGubName(), programView.getClassification(),
						programView.getClassificationName(), programView.getBudgetSeq(), programView.getBudgetName(),
						programView.getAmount(), programView.getProgramReviewCount(),
						programView.getSatisfactionCount(), programView.getData());
				
				programViewDtoList.add(dto);

			}
			return new ResponseEntity<Object>(programViewList, HttpStatus.OK);
			
		} catch (Exception e) {
			e.printStackTrace();
			LOG.error("getListByProgramCode error : " + e.getMessage());
			return new ResponseEntity<>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);		
		}		
	}
		
}
