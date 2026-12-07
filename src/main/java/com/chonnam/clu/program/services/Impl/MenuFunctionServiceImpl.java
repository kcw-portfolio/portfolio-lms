package com.chonnam.clu.program.services.Impl;

import java.util.Date;
import java.util.List;
import java.util.Map;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chonnam.clu.program.dto.MenuFunctionDto;
import com.chonnam.clu.program.models.MenuFunction;
import com.chonnam.clu.program.repositories.MenuFunctionRepository;
import com.chonnam.clu.program.services.MenuFunctionService;
import com.chonnam.clu.utils.SearchParam;
import com.chonnam.clu.utils.UpdateUtil;


@Service
public class MenuFunctionServiceImpl implements MenuFunctionService {
	
	private final Logger LOG = LogManager.getLogger(MenuFunctionService.class);

	@Autowired
	private MenuFunctionRepository menuFunctionRepository;

	@Override
	public <T> T findAll(SearchParam searchParam, Map<String, String> parameters) {
		T t = menuFunctionRepository.findAll(searchParam, parameters);
		return t;
	}	

	@Override
	public MenuFunctionDto getOneBySeq(Long seq) {
		MenuFunction menuFunction =  menuFunctionRepository.getOne(seq);
		MenuFunctionDto dto = null;
		
		if(menuFunction!=null) {			
			dto = new MenuFunctionDto(menuFunction.getSeq(), menuFunction.getMenu(),
					menuFunction.getFunction(), menuFunction.getNote(), menuFunction.getUseClass(),
					menuFunction.getInserted(), menuFunction.getInsertedId(), menuFunction.getInsertedIp(),
					menuFunction.getUpdated(), menuFunction.getUpdatedId(), menuFunction.getUpdatedIp());
		}
		
		return dto;
	}
	
	@Override
	public MenuFunctionDto insert(MenuFunction menuFunction) {
		menuFunction.setUseClass(1);
		menuFunction.setInserted(new Date());

		menuFunction = menuFunctionRepository.save(menuFunction);
		menuFunctionRepository.refresh(menuFunction);
		MenuFunctionDto dto = new MenuFunctionDto(menuFunction.getSeq(), menuFunction.getMenu(),
				menuFunction.getFunction(), menuFunction.getNote(), menuFunction.getUseClass(),
				menuFunction.getInserted(), menuFunction.getInsertedId(), menuFunction.getInsertedIp(),
				menuFunction.getUpdated(), menuFunction.getUpdatedId(), menuFunction.getUpdatedIp());
		return dto;
	}

	
	@Override
	public MenuFunctionDto update(MenuFunction menuFunction) {
		UpdateUtil updateUtil = new UpdateUtil();

		// dynamic update start
		MenuFunction existing = menuFunctionRepository.getOne(menuFunction.getSeq());
		existing.setUpdated(new Date());
		updateUtil.copyNonNullProperties(menuFunction, existing);
		// dynamic update end
		menuFunction =  menuFunctionRepository.save(existing);
		menuFunctionRepository.refresh(menuFunction);
		MenuFunctionDto dto = new MenuFunctionDto(menuFunction.getSeq(), menuFunction.getMenu(),
				menuFunction.getFunction(), menuFunction.getNote(), menuFunction.getUseClass(),
				menuFunction.getInserted(), menuFunction.getInsertedId(), menuFunction.getInsertedIp(),
				menuFunction.getUpdated(), menuFunction.getUpdatedId(), menuFunction.getUpdatedIp());
		return dto;
	}	
	
	@Override
	public void delete(List<Long> seqList) {
		menuFunctionRepository.delete(seqList);
	}

}
