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

import com.chonnam.clu.program.models.views.ProgramAllSummaryView;
import com.chonnam.clu.program.repositories.ProgramAllSummaryViewRepository;
import com.chonnam.clu.program.services.ProgramAllSummaryViewService;
import com.chonnam.clu.program.views.dto.ProgramAllSummaryViewDto;
import com.chonnam.clu.utils.SearchParam;


@Service
public class ProgramAllSummaryViewServiceImpl implements ProgramAllSummaryViewService {
	
	private final Logger LOG = LogManager.getLogger(ProgramAllSummaryViewService.class);

	@Autowired
	private ProgramAllSummaryViewRepository programAllSummaryViewRepository;

	@Override
	public <T> T findAll(SearchParam searchParam, Map<String, String> parameters) {
		T t = programAllSummaryViewRepository.findAll(searchParam, parameters);
		return t;
	}

	@Override
	public <T> ResponseEntity<?> getListByProgramSeq(Long programSeq) {
		
		try {
			List<ProgramAllSummaryView> programAllSummaryViewList =  programAllSummaryViewRepository.findByProgramSeq(programSeq);
			List<ProgramAllSummaryViewDto> programAllSummaryViewDtoList = new ArrayList<ProgramAllSummaryViewDto>();
			for (int i = 0; i < programAllSummaryViewList.size(); i++) {
				ProgramAllSummaryView programAllSummaryView = programAllSummaryViewList.get(i);
				
				ProgramAllSummaryViewDto dto = new ProgramAllSummaryViewDto(programAllSummaryView.getSeq(),
						programAllSummaryView.getNo(), programAllSummaryView.getProgramSeq(),
						programAllSummaryView.getId(), programAllSummaryView.getName(),
						programAllSummaryView.getNameEn(), programAllSummaryView.getAnnualSeq(),
						programAllSummaryView.getAnnualName(), programAllSummaryView.getUniversitySeq(),
						programAllSummaryView.getUniversityCode(), programAllSummaryView.getUniversityName(),
						programAllSummaryView.getCourseSeq(), programAllSummaryView.getCourseCode(),
						programAllSummaryView.getCourseName(), programAllSummaryView.getScheduleStartDate(),
						programAllSummaryView.getScheduleEndDate(), programAllSummaryView.getPeriod(),
						programAllSummaryView.getProgramCode(), programAllSummaryView.getProgramStatus(),
						programAllSummaryView.getProgramStatusName(), programAllSummaryView.getApplyDate(),
						programAllSummaryView.getStaffSeq(), programAllSummaryView.getStaffName(),
						programAllSummaryView.getApproveDate(), programAllSummaryView.getApproveStaffSeq(),
						programAllSummaryView.getApproveStaffName(), programAllSummaryView.getApproveDescription(),
						programAllSummaryView.getReceiptDate(), programAllSummaryView.getReceiptDateSeq(),
						programAllSummaryView.getReceiptDateSeqString(), programAllSummaryView.getReceiptStaffSeq(),
						programAllSummaryView.getReceiptStaffName(), programAllSummaryView.getReceiptDescription(),
						programAllSummaryView.getMemberCount(), programAllSummaryView.getTotalCount(),
						programAllSummaryView.getRelationName(), programAllSummaryView.getCooperationSeq(),
						programAllSummaryView.getCooperationName(),
						programAllSummaryView.getProgramClassificationSeq(),
						programAllSummaryView.getProgramClassificationName(),
						programAllSummaryView.getBusinessProgramSeq(),
						programAllSummaryView.getBusinessProgramName(),
						programAllSummaryView.getProgramBusinessSeq(), programAllSummaryView.getProgramBusinessId(),
						programAllSummaryView.getProgramBusinessName(), programAllSummaryView.getProgramTopSeq(),
						programAllSummaryView.getProgramTopId(), programAllSummaryView.getProgramTopName(),
						programAllSummaryView.getProgramBottomSeq(), programAllSummaryView.getProgramBottomId(),
						programAllSummaryView.getProgramBottomName(), programAllSummaryView.getProgramTopBottomId(),
						programAllSummaryView.getEtcParticipant(), programAllSummaryView.getNote(),
						programAllSummaryView.getUseClass(), programAllSummaryView.getInserted(),
						programAllSummaryView.getInsertedId(), programAllSummaryView.getInsertedIp(),
						programAllSummaryView.getUpdated(), programAllSummaryView.getUpdatedId(),
						programAllSummaryView.getUpdatedIp(), programAllSummaryView.getTotalAmount(), 
						programAllSummaryView.getBudgetPlanSeq(),
						programAllSummaryView.getBudgetPlanDetailSeq(), programAllSummaryView.getProgramBudgetSeq(),
						programAllSummaryView.getProgramBudgetName(),
						programAllSummaryView.getProgramBudgetAmount(), programAllSummaryView.getProgramReportSeq(),
						programAllSummaryView.getReportType(), programAllSummaryView.getReportTypeName(),
						programAllSummaryView.getDegree(), programAllSummaryView.getProgramContent(),
						programAllSummaryView.getReportTotalAmount(), programAllSummaryView.getDetailSeq(),
						programAllSummaryView.getDetaiNo(), programAllSummaryView.getDetailName(),
						programAllSummaryView.getType(), programAllSummaryView.getTypeName(),
						programAllSummaryView.getAwardApplyOrganization(),
						programAllSummaryView.getAwardApplyName(), programAllSummaryView.getAwardApplyPhone(),
						programAllSummaryView.getAwardApplyStatus(),
						programAllSummaryView.getAwardApplyStatusName(),
						programAllSummaryView.getAwardApplyBusinessTeam(),
						programAllSummaryView.getAwardApplyTotalAmount(),
						programAllSummaryView.getAwardApplyDetailUniversityName(),
						programAllSummaryView.getAwardApplyDetailCourseName(),
						programAllSummaryView.getAwardApplyDetailDepartmentName(),
						programAllSummaryView.getAwardApplyDetailStudentName(),
						programAllSummaryView.getAwardApplyDetailStudentNo(),
						programAllSummaryView.getAwardApplyDetailPhone(),
						programAllSummaryView.getAwardApplyDetailEmail(),
						programAllSummaryView.getAwardApplyDetailBank(),
						programAllSummaryView.getAwardApplyDetailAccount(), programAllSummaryView.getGub(),
						programAllSummaryView.getGubName(), programAllSummaryView.getClassification(),
						programAllSummaryView.getClassificationName(), programAllSummaryView.getBudgetSeq(),
						programAllSummaryView.getBudgetName(), programAllSummaryView.getAmount(),
						programAllSummaryView.getProgramReviewCount(), programAllSummaryView.getSatisfactionCount(),
						programAllSummaryView.getData());
				
				programAllSummaryViewDtoList.add(dto);

			}
			return new ResponseEntity<Object>(programAllSummaryViewList, HttpStatus.OK);
			
		} catch (Exception e) {
			e.printStackTrace();
			LOG.error("getListByProgramCode error : " + e.getMessage());
			return new ResponseEntity<>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);		
		}		
	}
	
	@Override
	public <T> ResponseEntity<?> getListByProgramCode(String programCode) {
		
		try {
			List<ProgramAllSummaryView> programAllSummaryViewList =  programAllSummaryViewRepository.findByProgramCode(programCode);
			List<ProgramAllSummaryViewDto> programAllSummaryViewDtoList = new ArrayList<ProgramAllSummaryViewDto>();
			for (int i = 0; i < programAllSummaryViewList.size(); i++) {
				ProgramAllSummaryView programAllSummaryView = programAllSummaryViewList.get(i);
				
				ProgramAllSummaryViewDto dto = new ProgramAllSummaryViewDto(programAllSummaryView.getSeq(),
						programAllSummaryView.getNo(), programAllSummaryView.getProgramSeq(),
						programAllSummaryView.getId(), programAllSummaryView.getName(),
						programAllSummaryView.getNameEn(), programAllSummaryView.getAnnualSeq(),
						programAllSummaryView.getAnnualName(), programAllSummaryView.getUniversitySeq(),
						programAllSummaryView.getUniversityCode(), programAllSummaryView.getUniversityName(),
						programAllSummaryView.getCourseSeq(), programAllSummaryView.getCourseCode(),
						programAllSummaryView.getCourseName(), programAllSummaryView.getScheduleStartDate(),
						programAllSummaryView.getScheduleEndDate(), programAllSummaryView.getPeriod(),
						programAllSummaryView.getProgramCode(), programAllSummaryView.getProgramStatus(),
						programAllSummaryView.getProgramStatusName(), programAllSummaryView.getApplyDate(),
						programAllSummaryView.getStaffSeq(), programAllSummaryView.getStaffName(),
						programAllSummaryView.getApproveDate(), programAllSummaryView.getApproveStaffSeq(),
						programAllSummaryView.getApproveStaffName(), programAllSummaryView.getApproveDescription(),
						programAllSummaryView.getReceiptDate(), programAllSummaryView.getReceiptDateSeq(),
						programAllSummaryView.getReceiptDateSeqString(), programAllSummaryView.getReceiptStaffSeq(),
						programAllSummaryView.getReceiptStaffName(), programAllSummaryView.getReceiptDescription(),
						programAllSummaryView.getMemberCount(), programAllSummaryView.getTotalCount(),
						programAllSummaryView.getRelationName(), programAllSummaryView.getCooperationSeq(),
						programAllSummaryView.getCooperationName(),
						programAllSummaryView.getProgramClassificationSeq(),
						programAllSummaryView.getProgramClassificationName(),
						programAllSummaryView.getBusinessProgramSeq(),
						programAllSummaryView.getBusinessProgramName(),
						programAllSummaryView.getProgramBusinessSeq(), programAllSummaryView.getProgramBusinessId(),
						programAllSummaryView.getProgramBusinessName(), programAllSummaryView.getProgramTopSeq(),
						programAllSummaryView.getProgramTopId(), programAllSummaryView.getProgramTopName(),
						programAllSummaryView.getProgramBottomSeq(), programAllSummaryView.getProgramBottomId(),
						programAllSummaryView.getProgramBottomName(), programAllSummaryView.getProgramTopBottomId(),
						programAllSummaryView.getEtcParticipant(), programAllSummaryView.getNote(),
						programAllSummaryView.getUseClass(), programAllSummaryView.getInserted(),
						programAllSummaryView.getInsertedId(), programAllSummaryView.getInsertedIp(),
						programAllSummaryView.getUpdated(), programAllSummaryView.getUpdatedId(),
						programAllSummaryView.getUpdatedIp(), programAllSummaryView.getTotalAmount(), 
						programAllSummaryView.getBudgetPlanSeq(),
						programAllSummaryView.getBudgetPlanDetailSeq(), programAllSummaryView.getProgramBudgetSeq(),
						programAllSummaryView.getProgramBudgetName(),
						programAllSummaryView.getProgramBudgetAmount(), programAllSummaryView.getProgramReportSeq(),
						programAllSummaryView.getReportType(), programAllSummaryView.getReportTypeName(),
						programAllSummaryView.getDegree(), programAllSummaryView.getProgramContent(),
						programAllSummaryView.getReportTotalAmount(), programAllSummaryView.getDetailSeq(),
						programAllSummaryView.getDetaiNo(), programAllSummaryView.getDetailName(),
						programAllSummaryView.getType(), programAllSummaryView.getTypeName(),
						programAllSummaryView.getAwardApplyOrganization(),
						programAllSummaryView.getAwardApplyName(), programAllSummaryView.getAwardApplyPhone(),
						programAllSummaryView.getAwardApplyStatus(),
						programAllSummaryView.getAwardApplyStatusName(),
						programAllSummaryView.getAwardApplyBusinessTeam(),
						programAllSummaryView.getAwardApplyTotalAmount(),
						programAllSummaryView.getAwardApplyDetailUniversityName(),
						programAllSummaryView.getAwardApplyDetailCourseName(),
						programAllSummaryView.getAwardApplyDetailDepartmentName(),
						programAllSummaryView.getAwardApplyDetailStudentName(),
						programAllSummaryView.getAwardApplyDetailStudentNo(),
						programAllSummaryView.getAwardApplyDetailPhone(),
						programAllSummaryView.getAwardApplyDetailEmail(),
						programAllSummaryView.getAwardApplyDetailBank(),
						programAllSummaryView.getAwardApplyDetailAccount(), programAllSummaryView.getGub(),
						programAllSummaryView.getGubName(), programAllSummaryView.getClassification(),
						programAllSummaryView.getClassificationName(), programAllSummaryView.getBudgetSeq(),
						programAllSummaryView.getBudgetName(), programAllSummaryView.getAmount(),
						programAllSummaryView.getProgramReviewCount(), programAllSummaryView.getSatisfactionCount(),
						programAllSummaryView.getData());

				programAllSummaryViewDtoList.add(dto);

			}
			return new ResponseEntity<Object>(programAllSummaryViewList, HttpStatus.OK);
			
		} catch (Exception e) {
			e.printStackTrace();
			LOG.error("getListByProgramCode error : " + e.getMessage());
			return new ResponseEntity<>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);		
		}		
	}
	
}
