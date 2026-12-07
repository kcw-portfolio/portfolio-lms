package com.chonnam.clu.program.services.Impl;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chonnam.clu.program.dto.AwardApplyDetailDto;
import com.chonnam.clu.program.models.AwardApplyDetail;
import com.chonnam.clu.program.repositories.AwardApplyDetailRepository;
import com.chonnam.clu.program.services.AwardApplyDetailService;
import com.chonnam.clu.utils.SearchParam;
import com.chonnam.clu.utils.UpdateUtil;


@Service
public class AwardApplyDetailServiceImpl implements AwardApplyDetailService {
	
	private final Logger LOG = LogManager.getLogger(AwardApplyDetailService.class);

	@Autowired
	private AwardApplyDetailRepository awardApplyDetailRepository;

	@Override
	public <T> T findAll(Long porgramSeq, Long awardApplySeq, SearchParam searchParam, Map<String, String> parameters) {
		T t = awardApplyDetailRepository.findAll(porgramSeq, awardApplySeq, searchParam, parameters);
		return t;
	}
	
	@Override
	public List<AwardApplyDetailDto> getListByAwardApply(Long awardApplySeq) {
		
		List<AwardApplyDetail> list = awardApplyDetailRepository.findByAwardApply(awardApplySeq);
		
		List<AwardApplyDetailDto> dtoList = new ArrayList<AwardApplyDetailDto>();
		
		for (int i = 0; i < list.size(); i++) {
			AwardApplyDetail awardApplyDetail = list.get(i);	
			AwardApplyDetailDto dto = new AwardApplyDetailDto(awardApplyDetail.getSeq(), awardApplyDetail.getId(),
					awardApplyDetail.getName(), awardApplyDetail.getNameEn(), awardApplyDetail.getClassification(),
					awardApplyDetail.getClassificationName(), awardApplyDetail.getUniversityName(),
					awardApplyDetail.getCourseName(), awardApplyDetail.getDepartmentName(),
					awardApplyDetail.getStudentName(), awardApplyDetail.getStudentNo(), awardApplyDetail.getPhone(),
					awardApplyDetail.getEmail(), awardApplyDetail.getBank(), awardApplyDetail.getAccount(),
					awardApplyDetail.getAmount(), awardApplyDetail.getAwardApply(), awardApplyDetail.getNote(),
					awardApplyDetail.getUseClass(), awardApplyDetail.getInserted(),
					awardApplyDetail.getInsertedId(), awardApplyDetail.getInsertedIp(),
					awardApplyDetail.getUpdated(), awardApplyDetail.getUpdatedId(),
					awardApplyDetail.getUpdatedIp());
			dtoList.add(dto);
		}

		return dtoList;
	}

	@Override
	public AwardApplyDetailDto getOneBySeq(Long seq) {
		AwardApplyDetail awardApplyDetail =  awardApplyDetailRepository.getOne(seq);
		AwardApplyDetailDto dto = null;
		
		if(awardApplyDetail!=null) {			
			dto = new AwardApplyDetailDto(awardApplyDetail.getSeq(), awardApplyDetail.getId(),
					awardApplyDetail.getName(), awardApplyDetail.getNameEn(), awardApplyDetail.getClassification(),
					awardApplyDetail.getClassificationName(), awardApplyDetail.getUniversityName(),
					awardApplyDetail.getCourseName(), awardApplyDetail.getDepartmentName(),
					awardApplyDetail.getStudentName(), awardApplyDetail.getStudentNo(), awardApplyDetail.getPhone(),
					awardApplyDetail.getEmail(), awardApplyDetail.getBank(), awardApplyDetail.getAccount(),
					awardApplyDetail.getAmount(), awardApplyDetail.getAwardApply(), awardApplyDetail.getNote(),
					awardApplyDetail.getUseClass(), awardApplyDetail.getInserted(),
					awardApplyDetail.getInsertedId(), awardApplyDetail.getInsertedIp(),
					awardApplyDetail.getUpdated(), awardApplyDetail.getUpdatedId(),
					awardApplyDetail.getUpdatedIp());
		}
		
		return dto;
	}	
	
	@Override
	public List<AwardApplyDetailDto> insertMulti(List<AwardApplyDetail> awardApplyDetails) {

		List<AwardApplyDetailDto> dtoList = new ArrayList<AwardApplyDetailDto>();

		Long awardApplySeq = awardApplyDetails.get(0).getAwardApply().getSeq();
		//program seq에 의한 자료 삭제
		awardApplyDetailRepository.deleteByAwardApply(awardApplySeq);
		
		for (int i = 0; i < awardApplyDetails.size(); i++) {
			AwardApplyDetail awardApplyDetail = awardApplyDetails.get(i);	
			if (awardApplyDetail.getUniversityName() != null
					&& awardApplyDetail.getCourseName() != null
					&& awardApplyDetail.getDepartmentName() != null
					&& awardApplyDetail.getStudentName() != null
					&& awardApplyDetail.getStudentNo() != null
					&& awardApplyDetail.getPhone() != null
					&& awardApplyDetail.getEmail() != null
					&& awardApplyDetail.getBank() != null
					&& awardApplyDetail.getClass() != null
					&& awardApplyDetail.getAmount() != null) {
				awardApplyDetail.setUseClass(1);
				awardApplyDetail.setInserted(new Date());				
				awardApplyDetail.setClassification(1);		//구분-장학금
				awardApplyDetail = awardApplyDetailRepository.save(awardApplyDetail);
				awardApplyDetailRepository.refresh(awardApplyDetail);
				
				AwardApplyDetailDto dto = new AwardApplyDetailDto(awardApplyDetail.getSeq(), awardApplyDetail.getId(),
						awardApplyDetail.getName(), awardApplyDetail.getNameEn(), awardApplyDetail.getClassification(),
						awardApplyDetail.getClassificationName(), awardApplyDetail.getUniversityName(),
						awardApplyDetail.getCourseName(), awardApplyDetail.getDepartmentName(),
						awardApplyDetail.getStudentName(), awardApplyDetail.getStudentNo(), awardApplyDetail.getPhone(),
						awardApplyDetail.getEmail(), awardApplyDetail.getBank(), awardApplyDetail.getAccount(),
						awardApplyDetail.getAmount(), awardApplyDetail.getAwardApply(), awardApplyDetail.getNote(),
						awardApplyDetail.getUseClass(), awardApplyDetail.getInserted(),
						awardApplyDetail.getInsertedId(), awardApplyDetail.getInsertedIp(),
						awardApplyDetail.getUpdated(), awardApplyDetail.getUpdatedId(),
						awardApplyDetail.getUpdatedIp());
				
				dtoList.add(dto);
			}
		}

		return dtoList;
	}
	
	
	@Override
	public AwardApplyDetailDto insert(AwardApplyDetail awardApplyDetail) {
		
		AwardApplyDetailDto dto = null;
		awardApplyDetail.setUseClass(1);
		awardApplyDetail.setInserted(new Date());
		awardApplyDetail.setClassification(1);		//구분-장학금
		if (awardApplyDetail.getUniversityName() != null
				&& awardApplyDetail.getCourseName() != null
				&& awardApplyDetail.getDepartmentName() != null
				&& awardApplyDetail.getStudentName() != null
				&& awardApplyDetail.getStudentNo() != null
				&& awardApplyDetail.getPhone() != null
				&& awardApplyDetail.getEmail() != null
				&& awardApplyDetail.getBank() != null
				&& awardApplyDetail.getClass() != null
				&& awardApplyDetail.getAmount() != null) {
			awardApplyDetail = awardApplyDetailRepository.save(awardApplyDetail);
			awardApplyDetailRepository.refresh(awardApplyDetail);
			dto = new AwardApplyDetailDto(awardApplyDetail.getSeq(), awardApplyDetail.getId(),
					awardApplyDetail.getName(), awardApplyDetail.getNameEn(), awardApplyDetail.getClassification(),
					awardApplyDetail.getClassificationName(), awardApplyDetail.getUniversityName(),
					awardApplyDetail.getCourseName(), awardApplyDetail.getDepartmentName(),
					awardApplyDetail.getStudentName(), awardApplyDetail.getStudentNo(), awardApplyDetail.getPhone(),
					awardApplyDetail.getEmail(), awardApplyDetail.getBank(), awardApplyDetail.getAccount(),
					awardApplyDetail.getAmount(), awardApplyDetail.getAwardApply(), awardApplyDetail.getNote(),
					awardApplyDetail.getUseClass(), awardApplyDetail.getInserted(),
					awardApplyDetail.getInsertedId(), awardApplyDetail.getInsertedIp(),
					awardApplyDetail.getUpdated(), awardApplyDetail.getUpdatedId(),
					awardApplyDetail.getUpdatedIp());
			
		}
		
		return dto;
	}

	
	@Override
	public AwardApplyDetailDto update(AwardApplyDetail awardApplyDetail) {
		UpdateUtil updateUtil = new UpdateUtil();
		
		// dynamic update start
		AwardApplyDetail existing = awardApplyDetailRepository.getOne(awardApplyDetail.getSeq());
		existing.setUpdated(new Date());
		updateUtil.copyNonNullProperties(awardApplyDetail, existing);
		// dynamic update end
		awardApplyDetail =  awardApplyDetailRepository.save(existing);
		awardApplyDetailRepository.refresh(awardApplyDetail);
		AwardApplyDetailDto dto = new AwardApplyDetailDto(awardApplyDetail.getSeq(), awardApplyDetail.getId(),
				awardApplyDetail.getName(), awardApplyDetail.getNameEn(), awardApplyDetail.getClassification(),
				awardApplyDetail.getClassificationName(), awardApplyDetail.getUniversityName(),
				awardApplyDetail.getCourseName(), awardApplyDetail.getDepartmentName(),
				awardApplyDetail.getStudentName(), awardApplyDetail.getStudentNo(), awardApplyDetail.getPhone(),
				awardApplyDetail.getEmail(), awardApplyDetail.getBank(), awardApplyDetail.getAccount(),
				awardApplyDetail.getAmount(), awardApplyDetail.getAwardApply(), awardApplyDetail.getNote(),
				awardApplyDetail.getUseClass(), awardApplyDetail.getInserted(),
				awardApplyDetail.getInsertedId(), awardApplyDetail.getInsertedIp(),
				awardApplyDetail.getUpdated(), awardApplyDetail.getUpdatedId(),
				awardApplyDetail.getUpdatedIp());
		return dto;
	}
	
	@Override
	public void deleteByAwardApply(Long awardApplySeq) {
		awardApplyDetailRepository.deleteByAwardApply(awardApplySeq);
	}
	
	@Override
	public void delete(List<Long> seqList) {
		awardApplyDetailRepository.delete(seqList);
	}

}
