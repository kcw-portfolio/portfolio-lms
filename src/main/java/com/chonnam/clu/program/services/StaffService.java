package com.chonnam.clu.program.services;


import java.util.List;
import java.util.Map;

import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;

import com.chonnam.clu.program.dto.StaffDto;
import com.chonnam.clu.program.models.Staff;
import com.chonnam.clu.utils.SearchParam;

public interface StaffService {
	
	public StaffDto insert(Staff staff);
	public <T> T findAll(SearchParam searchParam, Map<String, String> parameters);
	public Boolean checkLogin(String id, String password);
	public StaffDto getOneBySeq(Long seq);
	public StaffDto getOneById(String id);
	public Boolean existsIfEmail(String email);
	public StaffDto update(Staff staff);
	public StaffDto update(String id, Staff staff);
	public void delete(List<Long> seqList);
	public boolean existsById(String id);
	public List<Staff> getStaffListBySeq(List<Long> seqList);
	public void changeStatus(List<Staff> staffList);
	public List<Staff> saveList(List<Staff> staffList);
	public Staff findByIdAndPasswordAndPhone(Map<String,String> userInfo);
	public Map<String,Object> findStaffByFilter(Specification<Staff> specification, Pageable pageable);
	public boolean exsistsEmail(String email);
	public StaffDto updateLevel(Staff staff);
	public boolean checkUseClass(String id);
}
