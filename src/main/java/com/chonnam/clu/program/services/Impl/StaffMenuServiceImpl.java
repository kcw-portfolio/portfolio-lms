package com.chonnam.clu.program.services.Impl;

import java.util.Date;
import java.util.List;
import java.util.Map;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chonnam.clu.program.dto.StaffMenuDto;
import com.chonnam.clu.program.models.StaffMenu;
import com.chonnam.clu.program.repositories.StaffMenuRepository;
import com.chonnam.clu.program.services.StaffMenuService;
import com.chonnam.clu.utils.SearchParam;
import com.chonnam.clu.utils.UpdateUtil;


@Service
public class StaffMenuServiceImpl implements StaffMenuService {
	
	private final Logger LOG = LogManager.getLogger(StaffMenuService.class);

	@Autowired
	private StaffMenuRepository staffMenuRepository;

	@Override
	public <T> T findAll(SearchParam searchParam, Map<String, String> parameters) {
		T t = staffMenuRepository.findAll(searchParam, parameters);
		return t;
	}

	@Override
	public StaffMenuDto getOneBySeq(Long seq) {
		StaffMenu staffMenu =  staffMenuRepository.getOne(seq);
		StaffMenuDto dto = null;
		
		if(staffMenu!=null) {			
			dto = new StaffMenuDto(staffMenu.getSeq(), staffMenu.getStaff(),
					staffMenu.getMenuFunction(), staffMenu.getValue(), staffMenu.getNote(), staffMenu.getUseClass(),
					staffMenu.getInserted(), staffMenu.getInsertedId(), staffMenu.getInsertedIp(),
					staffMenu.getUpdated(), staffMenu.getUpdatedId(), staffMenu.getUpdatedIp());
		}
		
		return dto;
	}
	
	@Override
	public StaffMenuDto insert(StaffMenu staffMenu) {
		staffMenu.setUseClass(1);
		staffMenu.setInserted(new Date());		
		staffMenu = staffMenuRepository.save(staffMenu);
		staffMenuRepository.refresh(staffMenu);
		StaffMenuDto dto = new StaffMenuDto(staffMenu.getSeq(), staffMenu.getStaff(),
				staffMenu.getMenuFunction(), staffMenu.getValue(), staffMenu.getNote(), staffMenu.getUseClass(),
				staffMenu.getInserted(), staffMenu.getInsertedId(), staffMenu.getInsertedIp(),
				staffMenu.getUpdated(), staffMenu.getUpdatedId(), staffMenu.getUpdatedIp());
		return dto;
	}

	
	@Override
	public StaffMenuDto update(StaffMenu staffMenu) {
		UpdateUtil updateUtil = new UpdateUtil();		
		// dynamic update start
		StaffMenu existing = staffMenuRepository.getOne(staffMenu.getSeq());
		existing.setUpdated(new Date());
		updateUtil.copyNonNullProperties(staffMenu, existing);
		// dynamic update end
		staffMenu =  staffMenuRepository.save(existing);
		staffMenuRepository.refresh(staffMenu);
		StaffMenuDto dto = new StaffMenuDto(staffMenu.getSeq(), staffMenu.getStaff(),
				staffMenu.getMenuFunction(), staffMenu.getValue(), staffMenu.getNote(), staffMenu.getUseClass(),
				staffMenu.getInserted(), staffMenu.getInsertedId(), staffMenu.getInsertedIp(),
				staffMenu.getUpdated(), staffMenu.getUpdatedId(), staffMenu.getUpdatedIp());
		return dto;
	}
	
	@Override
	public void delete(List<Long> seqList) {
		staffMenuRepository.delete(seqList);
	}

}
