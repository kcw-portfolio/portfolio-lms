package com.chonnam.clu.program.services;

import java.util.List;
import java.util.Map;

import com.chonnam.clu.program.dto.StaffContactDto;
import com.chonnam.clu.program.models.StaffContact;
import com.chonnam.clu.utils.SearchParam;

public interface StaffContactService {

	<T>T findAll(SearchParam searchParam, Map<String, String> parameters);

	StaffContactDto getOneBySeq(Long seq);

	StaffContactDto getOneById(String id);

	StaffContactDto insert(StaffContact staffContact);

//	StaffContactDto checkStaffContactInfo(String name, String phone, String email);

	Boolean existsIfId(String id);

	StaffContactDto update(StaffContact staffContact);

	StaffContactDto update(Long seq, StaffContact staffContact);

	void delete(List<Long> seqList);


}
