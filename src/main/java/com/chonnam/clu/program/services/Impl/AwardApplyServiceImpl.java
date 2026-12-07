package com.chonnam.clu.program.services.Impl;

import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Map;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;

import com.chonnam.clu.budget.models.BudgetPlanDetail;
import com.chonnam.clu.budget.repositories.BudgetPlanDetailRepository;
import com.chonnam.clu.config.FilePathProperties;
import com.chonnam.clu.excel.download.awardapplies.AwardApplyExcelMake;
import com.chonnam.clu.program.dto.AwardApplyDto;
import com.chonnam.clu.program.models.AwardApply;
import com.chonnam.clu.program.models.CommonCode;
import com.chonnam.clu.program.models.Program;
import com.chonnam.clu.program.repositories.AwardApplyRepository;
import com.chonnam.clu.program.repositories.CommonCodeRepository;
import com.chonnam.clu.program.repositories.ProgramRepository;
import com.chonnam.clu.program.services.AwardApplyService;
import com.chonnam.clu.utils.Base64ToImgDecoder;
import com.chonnam.clu.utils.SearchParam;
import com.chonnam.clu.utils.UpdateUtil;


@Service
public class AwardApplyServiceImpl implements AwardApplyService {
	
	private final Logger LOG = LogManager.getLogger(AwardApplyService.class);

	@Autowired
	private AwardApplyRepository awardApplyRepository;
	
	@Autowired
	private ProgramRepository programRepository;
	
	@Autowired
	private CommonCodeRepository commonCodeRepository;
	
	@Autowired
	private BudgetPlanDetailRepository budgetPlanDetailRepository;
	
	@Autowired
	private FilePathProperties propFilePath;
	
	SimpleDateFormat transFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS");
	
	@Override
	public <T> T findAll(Long programSeq, SearchParam searchParam, Map<String, String> parameters) {
		T t = awardApplyRepository.findAll(programSeq, searchParam, parameters);
		return t;
	}

	@Override
	public <T> T findAll(SearchParam searchParam, Map<String, String> parameters) {
		T t = awardApplyRepository.findAll(searchParam, parameters);
		return t;
	}

	@Override
	public AwardApplyDto getOneBySeq(Long seq) {
		AwardApply awardApply =  awardApplyRepository.getOne(seq);
		AwardApplyDto dto = null;
		
		if(awardApply!=null) {			
			dto = new AwardApplyDto(awardApply.getSeq(), awardApply.getId(), awardApply.getName(),
					awardApply.getNameEn(), awardApply.getOrganization(), awardApply.getApplyName(),
					awardApply.getApplyPhone(), awardApply.getBusinessTeam(), awardApply.getTotalAmount(),
					awardApply.getStatus(), awardApply.getStatusName(), awardApply.getProgram(),
					awardApply.getApplyDate(), awardApply.getStaff(), awardApply.getApproveDate(),
					awardApply.getApproveStaff(), awardApply.getApproveDescription(), awardApply.getReceiptDate(),
					awardApply.getReceiptStaff(), awardApply.getReceiptDescription(), awardApply.getBudget(),
					awardApply.getType(), awardApply.getTypeName(),
					awardApply.getNote(), awardApply.getUseClass(), awardApply.getInserted(),
					awardApply.getInsertedId(), awardApply.getInsertedIp(), awardApply.getUpdated(),
					awardApply.getUpdatedId(), awardApply.getUpdatedIp(), awardApply.getAwardApplyFiles());
		}
		
		return dto;
	}
	
	@Override
	public Boolean existsAwardApply(Long seq, Long programSeq) {
		return awardApplyRepository.existsAwardApply(seq, programSeq);
	}
	
	@Override
	public AwardApplyDto insert(AwardApply awardApply) {
		Date currentDate = new Date();
		
		Program program = programRepository.findBySeq(awardApply.getProgram().getSeq());
		if( program == null) {
			return null;
		}
		BudgetPlanDetail budgetPlanDetail =  budgetPlanDetailRepository.findBudgetPlanDetailByMultiInfo(program.getAnnual().getSeq(),
				program.getUniversity().getSeq(), program.getCourse().getSeq(), 1);
		
		if(budgetPlanDetail == null) {
			return null;
		}
//		BudgetPlanDetail budgetPlanDetail2 =  budgetPlanDetailRepository.findBudgetPlanDetailByProgram(program.getSeq(), 1);		
//		LOG.info("budgetPlanDetail2 seq  : " +  budgetPlanDetail.getSeq());
		
		CommonCode commonCodeBudget =  commonCodeRepository.findDetailCodesByClassCodeAndMiddleCodeAndDetailName("2","0001","장학금");
		if(commonCodeBudget == null) {
			return null;
		}
		awardApply.setUseClass(1);
		awardApply.setInserted(currentDate);
		
		//장학금 신청 정보 셋팅
		awardApply.setApplyDate(currentDate);	//신청일자
		awardApply.setStatus(2);				//신청상태
		
		//프로그램 비목 정보 장학금으로 자동 셋팅
		awardApply.setBudgetPlanDetail(budgetPlanDetail);
		
		//예산 비목 정보 장학금으로 자동 셋팅
		awardApply.setBudget(commonCodeBudget);
		
		awardApply = awardApplyRepository.save(awardApply);
		awardApplyRepository.refresh(awardApply);
		AwardApplyDto dto = new AwardApplyDto(awardApply.getSeq(), awardApply.getId(), awardApply.getName(),
				awardApply.getNameEn(), awardApply.getOrganization(), awardApply.getApplyName(),
				awardApply.getApplyPhone(), awardApply.getBusinessTeam(), awardApply.getTotalAmount(),
				awardApply.getStatus(), awardApply.getStatusName(), awardApply.getProgram(),
				awardApply.getApplyDate(), awardApply.getStaff(), awardApply.getApproveDate(),
				awardApply.getApproveStaff(), awardApply.getApproveDescription(), awardApply.getReceiptDate(),
				awardApply.getReceiptStaff(), awardApply.getReceiptDescription(), awardApply.getBudget(),
				awardApply.getType(), awardApply.getTypeName(),
				awardApply.getNote(), awardApply.getUseClass(), awardApply.getInserted(),
				awardApply.getInsertedId(), awardApply.getInsertedIp(), awardApply.getUpdated(),
				awardApply.getUpdatedId(), awardApply.getUpdatedIp(), awardApply.getAwardApplyFiles());
		return dto;
	}

	
	@Override
	public AwardApplyDto update(AwardApply awardApply) {
		UpdateUtil updateUtil = new UpdateUtil();

		// dynamic update start
		AwardApply existing = awardApplyRepository.getOne(awardApply.getSeq());
		existing.setUpdated(new Date());
		updateUtil.copyNonNullProperties(awardApply, existing);
		// dynamic update end
		awardApply =  awardApplyRepository.save(existing);
		awardApplyRepository.refresh(awardApply);
		AwardApplyDto dto = new AwardApplyDto(awardApply.getSeq(), awardApply.getId(), awardApply.getName(),
				awardApply.getNameEn(), awardApply.getOrganization(), awardApply.getApplyName(),
				awardApply.getApplyPhone(), awardApply.getBusinessTeam(), awardApply.getTotalAmount(),
				awardApply.getStatus(), awardApply.getStatusName(), awardApply.getProgram(),
				awardApply.getApplyDate(), awardApply.getStaff(), awardApply.getApproveDate(),
				awardApply.getApproveStaff(), awardApply.getApproveDescription(), awardApply.getReceiptDate(),
				awardApply.getReceiptStaff(), awardApply.getReceiptDescription(), awardApply.getBudget(),
				awardApply.getType(), awardApply.getTypeName(),
				awardApply.getNote(), awardApply.getUseClass(), awardApply.getInserted(),
				awardApply.getInsertedId(), awardApply.getInsertedIp(), awardApply.getUpdated(),
				awardApply.getUpdatedId(), awardApply.getUpdatedIp(), awardApply.getAwardApplyFiles());
		return dto;
	}
	
	@Override
	public AwardApplyDto update2(AwardApply awardApply, Integer statusCode) {
		UpdateUtil updateUtil = new UpdateUtil();
		Date currentDate = new Date();
		Date nexDate = null;		
		Calendar c = Calendar.getInstance(); 
		c.setTime(currentDate); 
		c.add(Calendar.DATE, 1);
		nexDate = c.getTime();
		
		Date currentDateCustomStart = null;
		Date currentDateCustomEnd = null;
		String currentDateStartStr = "";
		String currentDateEndStr = "";
		currentDateStartStr  = transFormat.format(currentDate).substring(0, 10) + " 00:00:00.000";
		currentDateEndStr  = transFormat.format(nexDate).substring(0, 10) + " 00:00:00.000";		
		LOG.debug("currentDateStartStr : " + currentDateStartStr + ", currentDateEndStr : " + currentDateEndStr);
		try {
			currentDateCustomStart = transFormat.parse(currentDateStartStr);
			currentDateCustomEnd = transFormat.parse(currentDateEndStr);
		} catch (ParseException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}

		// dynamic update start
		AwardApply existing = awardApplyRepository.getOne(awardApply.getSeq());

		existing.setUpdated(new Date());
		
		updateUtil.copyNonNullProperties(awardApply, existing);
		// dynamic update end
		awardApply =  awardApplyRepository.save(existing);
		awardApplyRepository.refresh(awardApply);
		
		AwardApplyDto dto = new AwardApplyDto(awardApply.getSeq(), awardApply.getId(), awardApply.getName(),
				awardApply.getNameEn(), awardApply.getOrganization(), awardApply.getApplyName(),
				awardApply.getApplyPhone(), awardApply.getBusinessTeam(), awardApply.getTotalAmount(),
				awardApply.getStatus(), awardApply.getStatusName(), awardApply.getProgram(),
				awardApply.getApplyDate(), awardApply.getStaff(), awardApply.getApproveDate(),
				awardApply.getApproveStaff(), awardApply.getApproveDescription(), awardApply.getReceiptDate(),
				awardApply.getReceiptStaff(), awardApply.getReceiptDescription(), awardApply.getBudget(),
				awardApply.getType(), awardApply.getTypeName(),
				awardApply.getNote(), awardApply.getUseClass(), awardApply.getInserted(),
				awardApply.getInsertedId(), awardApply.getInsertedIp(), awardApply.getUpdated(),
				awardApply.getUpdatedId(), awardApply.getUpdatedIp(), awardApply.getAwardApplyFiles());
		
		return dto;
	}

	
	@Override
	public void deleteByProgram(Long programSeq) {
		awardApplyRepository.deleteByProgram(programSeq);
	}
	
	@Override
	public Integer delete(List<Long> seqList) {
		return awardApplyRepository.delete(seqList);
	}

	@Override
	public Resource excelPrint(Long seq) {
		Base64ToImgDecoder b2i = new Base64ToImgDecoder();
		AwardApplyExcelMake awardApplyExcelMake = new AwardApplyExcelMake();
		
		AwardApply awardApply = awardApplyRepository.findBySeq(seq);	
		
		String[] arr = new String[1];		
		Resource resource = null;
		
		try {
			//도장이미지  이미지 없는경우 예외 처리
			if(awardApply.getStaff() !=null && awardApply.getStaff().getImageSign() != null && awardApply.getStaff().getImageSign().length()>0 ) {				
				arr[0] = b2i.decoder(propFilePath, awardApply.getStaff().getImageSign(), true);
			}
			
			awardApplyExcelMake.printExcelMaking(propFilePath, awardApply, arr);
			arr = null;
			resource = awardApplyExcelMake.download(propFilePath, awardApply);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return resource;
	}
}
