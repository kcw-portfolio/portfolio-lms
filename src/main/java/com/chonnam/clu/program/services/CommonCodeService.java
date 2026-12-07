package com.chonnam.clu.program.services;

import java.util.List;
import java.util.Map;

import org.springframework.data.repository.query.Param;

import com.chonnam.clu.program.dto.CommonCodeDto;
import com.chonnam.clu.program.dto.TopAndBottomCode;
import com.chonnam.clu.program.models.CommonCode;
import com.chonnam.clu.program.models.Staff;
import com.chonnam.clu.utils.SearchParam;

public interface CommonCodeService {
	
	public CommonCodeDto insert(CommonCode commonCode);
	public <T> T findAll(SearchParam searchParam, Map<String, String> parameters);
	public List<CommonCodeDto> findByProgramCodeList();	
	public List<CommonCodeDto> findByProgramCode(String classCode);
	public List<CommonCodeDto> findByProgramClassificationCodeList(String classCode, String middleCode, String courseCode);
	public List<CommonCodeDto> findCommonCodes();
	public CommonCodeDto findCommonCodeByClassCode(String classCode);	
	public List<CommonCodeDto> findParentList(Long parentSeq, Integer useClass);	
	public List<CommonCodeDto> findMiddleCodesByClassCode(String classCode, Integer useClass);
	public CommonCodeDto findMiddleCodesByClassCodeAndMiddleCode(String classCode, String middleCode);
	public List<CommonCodeDto> findDetailCodesByClassCodeAndMiddleCode(String classCode, String middleCode, Integer useClass, Integer award);
	public CommonCodeDto findDetailCodesByClassCodeAndMiddleCodeAndDetailCode(String classCode, String middleCode, String detailCode);
	public List<CommonCodeDto> findByClassCode(String classCode, Integer useClass);
	public List<CommonCodeDto> findByMiddleCode(String classCode, String middleCode, Integer useClass);
	//public List<CommonCodeDto> findByProgramParentSeq(String classCode, String middleCode, Long parentSeq);
	public List<CommonCodeDto> findByParentSeq(Long parentSeq);
	public List<TopAndBottomCode> findByProgramBottomAndTopCodeList(Integer useClass);
	public CommonCodeDto findByProgramParentSeqAndId(String classCode, String middleCode, Long parentSeq, String id);
	public CommonCodeDto getOneBySeq(Long seq);
	public CommonCodeDto getOneById(String id);
	public CommonCodeDto update(CommonCode commonCode);
	public CommonCodeDto update(String id, CommonCode commonCode);
	public void updateDelete(Long seq);
	public void delete(Long seq, Staff staff);
	public Long checkDeletable(Long seq);
	public CommonCode findBySeqOrigin(Long seq);
}
