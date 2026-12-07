package com.chonnam.clu.program.services.Impl;

import static java.util.Objects.isNull;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import com.chonnam.clu.program.dto.ProgramReviewDto;
import com.chonnam.clu.program.models.ProgramReview;
import com.chonnam.clu.program.repositories.ProgramReviewRepository;
import com.chonnam.clu.program.services.ProgramReviewService;
import com.chonnam.clu.utils.SearchParam;
import com.chonnam.clu.utils.UpdateUtil;
import com.chonnam.clu.utils.exception.NotFoundElementException;


@Service
public class ProgramReviewServiceImpl implements ProgramReviewService {
	
	private final Logger LOG = LogManager.getLogger(ProgramReviewServiceImpl.class);

	@Autowired
	private ProgramReviewRepository programReviewRepository;

	@Override
	public Map<String, Object> findByUniversityNameOrCourseNameOrProgramName(Specification<ProgramReview> programReviewSpecification, Pageable pageable) {
		Page<ProgramReview> programReviews = programReviewRepository.findAll(programReviewSpecification, pageable);
		Map<String, Object> returnPageData = new HashMap<>();

		returnPageData.put("total", programReviews.getTotalElements());
		returnPageData.put("data", programReviews.getContent());

		return returnPageData;
	}

	@Override
	public <T> T findAll(SearchParam searchParam, Map<String, String> parameters) {
		T t = programReviewRepository.findAll(searchParam, parameters);
		return t;
	}

	@Override
	public ProgramReviewDto getOneBySeq(Long seq) {
		ProgramReview programReview =  programReviewRepository.getOne(seq);
		ProgramReviewDto dto = null;
		
		if(programReview!=null) {
		
			dto = new ProgramReviewDto(programReview.getSeq(), programReview.getId(),
					programReview.getName(), programReview.getNameEn(), programReview.getDescription(),
					programReview.getImpression(), programReview.getUrl(), programReview.getProgramApply(),
					programReview.getNote(), programReview.getUseClass(),
					programReview.getInserted(), programReview.getInsertedId(), programReview.getInsertedIp(),
					programReview.getUpdated(), programReview.getUpdatedId(), programReview.getUpdatedIp());
		}
		
		return dto;
	}
	
	@Override
	public ProgramReviewDto insert(ProgramReview programReview) {
		programReview.setUseClass(1);
		programReview.setInserted(new Date());
		programReview = programReviewRepository.save(programReview);
		programReviewRepository.refresh(programReview);
		
		ProgramReviewDto dto = new ProgramReviewDto(programReview.getSeq(), programReview.getId(),
				programReview.getName(), programReview.getNameEn(), programReview.getDescription(),
				programReview.getImpression(), programReview.getUrl(), programReview.getProgramApply(),
				programReview.getNote(), programReview.getUseClass(),
				programReview.getInserted(), programReview.getInsertedId(), programReview.getInsertedIp(),
				programReview.getUpdated(), programReview.getUpdatedId(), programReview.getUpdatedIp());
		return dto;
	}


	@Override
	public ProgramReviewDto update(ProgramReview programReview) {
		UpdateUtil updateUtil = new UpdateUtil();
		// dynamic update start
		ProgramReview existing = programReviewRepository.getOne(programReview.getSeq());
		existing.setUpdated(new Date());
		updateUtil.copyNonNullProperties(programReview, existing);
		// dynamic update end
		programReview =  programReviewRepository.save(existing);
		programReviewRepository.refresh(programReview);
		
		ProgramReviewDto dto = new ProgramReviewDto(programReview.getSeq(), programReview.getId(),
				programReview.getName(), programReview.getNameEn(), programReview.getDescription(),
				programReview.getImpression(), programReview.getUrl(), programReview.getProgramApply(),
				programReview.getNote(), programReview.getUseClass(),
				programReview.getInserted(), programReview.getInsertedId(), programReview.getInsertedIp(),
				programReview.getUpdated(), programReview.getUpdatedId(), programReview.getUpdatedIp());
		return dto;
	}


	@Override
	public void delete(List<Long> seqList) {
		programReviewRepository.delete(seqList);
	}


	@Override
	public ProgramReviewDto findByProgramApplySeq(Long seq) {
		ProgramReview pr = programReviewRepository.getByProgramApplySeq(seq);
		
		return new ProgramReviewDto(pr.getSeq(), pr.getId(),
				pr.getName(), pr.getNameEn(), pr.getDescription(),
				pr.getImpression(), pr.getUrl(), pr.getProgramApply(),
				pr.getNote(), pr.getUseClass(),
				pr.getInserted(), pr.getInsertedId(), pr.getInsertedIp(),
				pr.getUpdated(), pr.getUpdatedId(), pr.getUpdatedIp());
	}

	@Override
	public List<ProgramReviewDto> findByProgramApplySeqs(Long seq) {
//	
		List<ProgramReview> pr = programReviewRepository.getByProgramApplySeqs(seq);
		List<ProgramReviewDto> programReviewDtos = new ArrayList<>();

		for (int i = 0; i < pr.size(); i++) {
			programReviewDtos.add(new ProgramReviewDto(pr.get(i).getSeq(), pr.get(i).getId(),
					pr.get(i).getName(), pr.get(i).getNameEn(), pr.get(i).getDescription(),
					pr.get(i).getImpression(), pr.get(i).getUrl(), pr.get(i).getProgramApply(),
					pr.get(i).getNote(), pr.get(i).getUseClass(),
					pr.get(i).getInserted(), pr.get(i).getInsertedId(), pr.get(i).getInsertedIp(),
					pr.get(i).getUpdated(), pr.get(i).getUpdatedId(), pr.get(i).getUpdatedIp()));
		}

		return programReviewDtos;
	}

	@Override
	public boolean checkIsWritten(Long seq) {
		ProgramReview pr = programReviewRepository.getByProgramApplySeq(seq);
		return !isNull(pr);
	}

	@Override
	public List<ProgramReviewDto> findByProgramSeq(Long programSeq) {
		List<ProgramReview> programReviews = programReviewRepository.getByProgramSeq(programSeq);
		List<ProgramReviewDto> programReviewDtos = new ArrayList<>();
		if(programReviews.size()!=0){
			for(ProgramReview pr: programReviews){

				programReviewDtos.add(new ProgramReviewDto(pr.getSeq(), pr.getId(),
						pr.getName(), pr.getNameEn(), pr.getDescription(),
						pr.getImpression(), pr.getUrl(), pr.getProgramApply(),
						pr.getNote(), pr.getUseClass(),
						pr.getInserted(), pr.getInsertedId(), pr.getInsertedIp(),
						pr.getUpdated(), pr.getUpdatedId(), pr.getUpdatedIp()));
			}
		}
		return programReviewDtos;
	}
	
	//kcw
	@Override
	public List<ProgramReviewDto> findByProgramlistProgramSeqs(Long seq) {
//	
		List<ProgramReview> pr = programReviewRepository.getByProgramlistProgramSeqs(seq);
		List<ProgramReviewDto> programReviewDtos = new ArrayList<>();

		for (int i = 0; i < pr.size(); i++) {
			programReviewDtos.add(new ProgramReviewDto(pr.get(i).getSeq(), pr.get(i).getId(),
					pr.get(i).getName(), pr.get(i).getNameEn(), pr.get(i).getDescription(),
					pr.get(i).getImpression(), pr.get(i).getUrl(), pr.get(i).getProgramApply(),
					pr.get(i).getNote(), pr.get(i).getUseClass(),
					pr.get(i).getInserted(), pr.get(i).getInsertedId(), pr.get(i).getInsertedIp(),
					pr.get(i).getUpdated(), pr.get(i).getUpdatedId(), pr.get(i).getUpdatedIp()));
		}

		return programReviewDtos;
	}

	@Override
	public ProgramReview findById(Long seq) {
		return programReviewRepository.findById(seq).orElseThrow(()-> new NotFoundElementException());
	}
	
	

}
