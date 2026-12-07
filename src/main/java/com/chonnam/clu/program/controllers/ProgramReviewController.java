package com.chonnam.clu.program.controllers;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.chonnam.clu.filters.IsAuth;
import com.chonnam.clu.program.dto.ProgramReviewDto;
import com.chonnam.clu.program.enums.Auth;
import com.chonnam.clu.program.models.CommonSpec;
import com.chonnam.clu.program.models.ProgramReview;
import com.chonnam.clu.program.services.ProgramReviewService;
import com.chonnam.clu.utils.NetWorkUtils;
import com.chonnam.clu.utils.SearchParam;
import com.chonnam.clu.utils.SearchParameterSet;

@RestController
@RequestMapping("/api/programreviews")
public class ProgramReviewController {

	private final Logger LOG = LogManager.getLogger(ProgramReviewController.class);

	@Autowired
	ProgramReviewService programReviewService;

	// 프로그램 활동 수기 목록 조회
	@IsAuth(isAuth = Auth.AUTH)
	@GetMapping()
	public <T> T findAll(@RequestParam Map<String, String> parameters, Pageable pageable) {
		SearchParam searchParam = null;
		SearchParameterSet searchParameterSet = new SearchParameterSet();
		T t = null;
		try {

			searchParam = searchParameterSet.setParams(parameters, null, ProgramReview.DEFAULT_ORDER_STRING);
			t = programReviewService.findAll(searchParam, parameters);

		} catch (Exception e) {
			LOG.error("error : " + e.getMessage());
		}
		return t;
	}

	// 프로그램 활동 수기 개별 조회
	@IsAuth(isAuth = Auth.AUTH)
	@GetMapping("/{seq}")
	public ProgramReviewDto getOneBySeq(@PathVariable Long seq) {
		return programReviewService.getOneBySeq(seq);
	}

	// 프로그램 활동 수기 입력
	@IsAuth(isAuth = Auth.AUTH)
	@PostMapping
	public ProgramReviewDto insert(HttpServletRequest req, @RequestBody ProgramReview programReview) {
		String clientIp = NetWorkUtils.getClientIp(req);
		programReview.setInsertedIp(clientIp);
		return programReviewService.insert(programReview);
	}

	// 프로그램 활동 수기 개별 수정
	@IsAuth(isAuth = Auth.AUTH)
	@PutMapping
	public ProgramReviewDto update(HttpServletRequest req, @RequestBody ProgramReview programReview) {
		String clientIp = NetWorkUtils.getClientIp(req);
		programReview.setUpdatedIp(clientIp);
		return programReviewService.update(programReview);
	}

	// 프로그램 활동 수기 개별, 다중 삭제 (삭제여부)
	@IsAuth(isAuth = Auth.AUTH)
	@DeleteMapping("/{seqs}")
	public void delete(@PathVariable String seqs) {
		List<Long> seqList = new ArrayList<Long>();
		String[] arr = seqs.split(",");
		for (int i = 0; i < arr.length; i++) {
			seqList.add(Long.parseLong(arr[i]));
		}
		programReviewService.delete(seqList);
	}

	@IsAuth(isAuth = Auth.AUTH)
	@GetMapping("/program/{seq}")
	public ProgramReviewDto getByProgramApplySeq(@PathVariable Long seq) {
		return programReviewService.findByProgramApplySeq(seq);
	}

	@IsAuth(isAuth = Auth.AUTH)
	@GetMapping("/programs/{programApplySeq}")
	public List<ProgramReviewDto> findByProgramApplySeq(@PathVariable("programApplySeq") String seq) {
		return programReviewService.findByProgramApplySeqs(Long.parseLong(seq));
	}

	@IsAuth(isAuth = Auth.AUTH)
	@GetMapping("/programlist/{seq}")
	public List<ProgramReviewDto> getByProgramApplySeqs(@PathVariable Long seq) {
		return programReviewService.findByProgramApplySeqs(seq);
	}

	@IsAuth(isAuth = Auth.AUTH)
	@GetMapping("/programlist/program/{seq}")
	public List<ProgramReviewDto> getByProgramSeqs(@PathVariable Long seq) {
		return programReviewService.findByProgramlistProgramSeqs(seq);
	}

	@IsAuth(isAuth = Auth.AUTH)
	@GetMapping("/check")
	public boolean checkWritten(@RequestParam("pgApplySeq") Long pgApplySeq) {
		return programReviewService.checkIsWritten(pgApplySeq);
	};

	@IsAuth(isAuth = Auth.AUTH)
	@GetMapping("/search")
	public Map<String, Object> searchProgramReview(@RequestParam Map<String, String> params, Pageable pageable) {
		LOG.info("pageNum : " + pageable.getPageNumber());
		Integer pageNum;

		pageNum = pageable.getPageNumber();

		if (pageNum > 0)
			pageNum--;

		pageable = PageRequest.of(pageNum, pageable.getPageSize(), Sort.by("seq").descending());
		Specification<ProgramReview> noticeSpecification = CommonSpec.findProgramReviewByFilter(params);
		return programReviewService.findByUniversityNameOrCourseNameOrProgramName(noticeSpecification, pageable);
	}

	@IsAuth(isAuth = Auth.AUTH)
	@PutMapping("/{seq}/image/{imageSeq}")
	public boolean update(@PathVariable("seq") final Long seq, @PathVariable("imageSeq") final Long imageSeq) {

		ProgramReview review = programReviewService.findById(seq);
		String url = review.getUrl();

		int index = 0;
		
		List<String> imgSeqList = Arrays.asList(url.split("([0-9])"));
		
		for (String s : imgSeqList) {
			if (s.equals(imageSeq.toString())) {
				break;
			}
			++index;
		}
		
		imgSeqList.remove(index);
		
		
		String newUrl="";
		
		if (imgSeqList.size() != 0) {
			for (int i = 0; i < imgSeqList.size(); i++) {
				String s = imgSeqList.get(i);

				if (imgSeqList.size() == 1) {
					newUrl = "/api/images/" + s;
				} else {

					if (imgSeqList.size() != i) {
						newUrl += "/api/images/" + s + ",";
					} else {
						newUrl += "/api/images/" + s;
					}

				}
			}
			
			review.setUrl(newUrl);
			programReviewService.update(review);			
		}else {
			
			review.setUrl(null);
			programReviewService.update(review);
		}
		
		return true;

	}

//	@IsAuth(isAuth = Auth.AUTH)
//	@GetMapping("/programs/{programSeq}")
//	public List<ProgramReviewDto> getProgramSeq(@PathVariable final Long programSeq){
//		return programReviewService.findByProgramSeq(programSeq);
//	}
//	

}
