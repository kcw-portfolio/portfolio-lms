package com.chonnam.clu.program.services.Impl;

import java.util.Date;
import java.util.List;
import java.util.Map;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chonnam.clu.program.dto.MenuDto;
import com.chonnam.clu.program.models.Menu;
import com.chonnam.clu.program.repositories.MenuRepository;
import com.chonnam.clu.program.services.MenuService;
import com.chonnam.clu.utils.SearchParam;
import com.chonnam.clu.utils.UpdateUtil;


@Service
public class MenuServiceImpl implements MenuService {
	
	private final Logger LOG = LogManager.getLogger(MenuService.class);

	@Autowired
	private MenuRepository menuRepository;

	@Override
	public <T> T findAll(SearchParam searchParam, Map<String, String> parameters) {
		T t = menuRepository.findAll(searchParam, parameters);
		return t;
	}

	@Override
	public MenuDto getOneById(String id) {
		Menu menu =  menuRepository.findById(id);
		MenuDto dto = new MenuDto(menu.getSeq(), menu.getId(), menu.getName(), menu.getNameEn(), menu.getDepth(),
				menu.getDisplayOrder(), menu.getPath(), menu.getNote(),
				menu.getUseClass(), menu.getInserted(), menu.getInsertedId(), menu.getInsertedIp(), menu.getUpdated(),
				menu.getUpdatedId(), menu.getUpdatedIp());
		return dto;
	}
	


	@Override
	public MenuDto getOneBySeq(Long seq) {
		Menu menu =  menuRepository.getOne(seq);
		MenuDto dto = null;
		
		if(menu!=null) {			
			dto = new MenuDto(menu.getSeq(), menu.getId(), menu.getName(), menu.getNameEn(), menu.getDepth(),
					menu.getDisplayOrder(), menu.getPath(), menu.getNote(),
					menu.getUseClass(), menu.getInserted(), menu.getInsertedId(), menu.getInsertedIp(), menu.getUpdated(),
					menu.getUpdatedId(), menu.getUpdatedIp());
		}
		
		return dto;
	}
	
	@Override
	public MenuDto insert(Menu menu) {
		menu.setUseClass(1);
		menu.setInserted(new Date());
	
		menu = menuRepository.save(menu);
		menuRepository.refresh(menu);
		MenuDto dto = new MenuDto(menu.getSeq(), menu.getId(), menu.getName(), menu.getNameEn(), menu.getDepth(),
				menu.getDisplayOrder(), menu.getPath(), menu.getNote(),
				menu.getUseClass(), menu.getInserted(), menu.getInsertedId(), menu.getInsertedIp(), menu.getUpdated(),
				menu.getUpdatedId(), menu.getUpdatedIp());
		return dto;
	}

	
	@Override
	public MenuDto update(Menu menu) {
		UpdateUtil updateUtil = new UpdateUtil();
		
		// dynamic update start
		Menu existing = menuRepository.getOne(menu.getSeq());
		existing.setUpdated(new Date());
		updateUtil.copyNonNullProperties(menu, existing);
		// dynamic update end
		menu =  menuRepository.save(existing);
		menuRepository.refresh(menu);
		MenuDto dto = new MenuDto(menu.getSeq(), menu.getId(), menu.getName(), menu.getNameEn(), menu.getDepth(),
				menu.getDisplayOrder(), menu.getPath(), menu.getNote(),
				menu.getUseClass(), menu.getInserted(), menu.getInsertedId(), menu.getInsertedIp(), menu.getUpdated(),
				menu.getUpdatedId(), menu.getUpdatedIp());
		return dto;
	}

	@Override
	public MenuDto update(String id, Menu menu) {
		UpdateUtil updateUtil = new UpdateUtil();

		// dynamic update start
		Menu existing = menuRepository.findById(id);
		existing.setUpdated(new Date());
		updateUtil.copyNonNullProperties(menu, existing);
		// dynamic update end
		menu =  menuRepository.save(existing);
		menuRepository.refresh(menu);
		MenuDto dto = new MenuDto(menu.getSeq(), menu.getId(), menu.getName(), menu.getNameEn(), menu.getDepth(),
				menu.getDisplayOrder(), menu.getPath(), menu.getNote(),
				menu.getUseClass(), menu.getInserted(), menu.getInsertedId(), menu.getInsertedIp(), menu.getUpdated(),
				menu.getUpdatedId(), menu.getUpdatedIp());
		return dto;
	}

	
	
	@Override
	public void delete(List<Long> seqList) {
		menuRepository.delete(seqList);
	}

}
