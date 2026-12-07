package com.chonnam.clu.program.services.Impl;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.chonnam.clu.program.dto.AuthLevelMenuDto;
import com.chonnam.clu.program.dto.ProgramDto;
import com.chonnam.clu.program.models.AuthLevelMenu;
import com.chonnam.clu.program.models.Program;
import com.chonnam.clu.program.models.ProgramApply;
import com.chonnam.clu.program.models.Student;
import com.chonnam.clu.program.repositories.AuthLevelMenuRepository;
import com.chonnam.clu.program.services.AuthLevelMenuService;
import com.chonnam.clu.utils.JsonUtil;
import com.chonnam.clu.utils.SearchParam;
import com.chonnam.clu.utils.UpdateUtil;


@Service
public class AuthLevelMenuServiceImpl implements AuthLevelMenuService {
	
	private final Logger LOG = LogManager.getLogger(AuthLevelMenuService.class);

	@Autowired
	private AuthLevelMenuRepository authLevelMenuRepository;

	@Override
	public <T> T findAll(SearchParam searchParam, Map<String, String> parameters) {
		T t = authLevelMenuRepository.findAll(searchParam, parameters);
		return t;
	}

	@Override
	public AuthLevelMenuDto getOneBySeq(Long seq) {
		AuthLevelMenu authLevelMenu =  authLevelMenuRepository.getOne(seq);
		AuthLevelMenuDto dto = null;
		
		if(authLevelMenu!=null) {			
			dto = new AuthLevelMenuDto(authLevelMenu.getSeq(), authLevelMenu.getLevel(),
					authLevelMenu.getMenuFunction(), authLevelMenu.getNote(), authLevelMenu.getUseClass(),
					authLevelMenu.getInserted(), authLevelMenu.getInsertedId(), authLevelMenu.getInsertedIp(),
					authLevelMenu.getUpdated(), authLevelMenu.getUpdatedId(), authLevelMenu.getUpdatedIp());
		}
		
		return dto;
	}
	
	

	@Override
	public <T> ResponseEntity<?> findByLevelIdAndFunctionId(Long levelId, String functionId) {
		
//		AuthLevelMenu authLevelMenu =  authLevelMenuRepository.findByLevelId(seq);
//		AuthLevelMenuDto dto = null;
		List<AuthLevelMenuDto> authLevelMenus = new ArrayList<AuthLevelMenuDto>();
		List<AuthLevelMenu> list = authLevelMenuRepository.findByLevelIdAndFunctionId(levelId, functionId);
		//List<AuthLevelMenu> list = authLevelMenuRepository.findByLevelId(levelId, null);
				
		for(AuthLevelMenu authLevelMenu : list){
			AuthLevelMenuDto dto = new AuthLevelMenuDto(authLevelMenu.getSeq(), authLevelMenu.getLevel(),
					authLevelMenu.getMenuFunction(), authLevelMenu.getNote(), authLevelMenu.getUseClass(),
					authLevelMenu.getInserted(), authLevelMenu.getInsertedId(), authLevelMenu.getInsertedIp(),
					authLevelMenu.getUpdated(), authLevelMenu.getUpdatedId(), authLevelMenu.getUpdatedIp());
			authLevelMenus.add(dto);
		}
		int paging = 0;
		String filter = null;		
		String filterJsonString = JsonUtil.getFilterJsonString(authLevelMenus,filter==null ? AuthLevelMenu.DEFAULT_FILTER : filter, paging);
		
		return new ResponseEntity<Object>(filterJsonString, HttpStatus.OK);
	}

	
	//public <T> ResponseEntity<?> findByLevelIdAndMenuIdAndFunctionId(Long levelId, String menuId, String functionId );
	@Override
	public <T> ResponseEntity<?> findByLevelIdAndMenuIdAndFunctionId(Long levelId, String menuId, String functionId ) {
		
		AuthLevelMenuDto dto = null;
		AuthLevelMenu authLevelMenu = authLevelMenuRepository.findByLevelIdAndMenuIdAndFunctionId(levelId, menuId, functionId);
				
		if(authLevelMenu != null) {
			dto = new AuthLevelMenuDto(authLevelMenu.getSeq(), authLevelMenu.getLevel(),
					authLevelMenu.getMenuFunction(), authLevelMenu.getNote(), authLevelMenu.getUseClass(),
					authLevelMenu.getInserted(), authLevelMenu.getInsertedId(), authLevelMenu.getInsertedIp(),
					authLevelMenu.getUpdated(), authLevelMenu.getUpdatedId(), authLevelMenu.getUpdatedIp());
		}
		int paging = 0;
		String filter = null;		
		String filterJsonString = JsonUtil.getFilterJsonString(dto,filter==null ? AuthLevelMenu.DEFAULT_FILTER : filter, paging);
		
		return new ResponseEntity<Object>(filterJsonString, HttpStatus.OK);
	}
	
	@Override
	public AuthLevelMenuDto insert(AuthLevelMenu authLevelMenu) {
		authLevelMenu.setUseClass(1);
		authLevelMenu.setInserted(new Date());		
		authLevelMenu = authLevelMenuRepository.save(authLevelMenu);
		authLevelMenuRepository.refresh(authLevelMenu);
		AuthLevelMenuDto dto = new AuthLevelMenuDto(authLevelMenu.getSeq(), authLevelMenu.getLevel(),
				authLevelMenu.getMenuFunction(), authLevelMenu.getNote(), authLevelMenu.getUseClass(),
				authLevelMenu.getInserted(), authLevelMenu.getInsertedId(), authLevelMenu.getInsertedIp(),
				authLevelMenu.getUpdated(), authLevelMenu.getUpdatedId(), authLevelMenu.getUpdatedIp());
		return dto;
	}

	
	@Override
	public AuthLevelMenuDto update(AuthLevelMenu authLevelMenu) {
		UpdateUtil updateUtil = new UpdateUtil();		
		// dynamic update start
		AuthLevelMenu existing = authLevelMenuRepository.getOne(authLevelMenu.getSeq());
		existing.setUpdated(new Date());
		updateUtil.copyNonNullProperties(authLevelMenu, existing);
		// dynamic update end
		authLevelMenu =  authLevelMenuRepository.save(existing);
		authLevelMenuRepository.refresh(authLevelMenu);
		AuthLevelMenuDto dto = new AuthLevelMenuDto(authLevelMenu.getSeq(), authLevelMenu.getLevel(),
				authLevelMenu.getMenuFunction(), authLevelMenu.getNote(), authLevelMenu.getUseClass(),
				authLevelMenu.getInserted(), authLevelMenu.getInsertedId(), authLevelMenu.getInsertedIp(),
				authLevelMenu.getUpdated(), authLevelMenu.getUpdatedId(), authLevelMenu.getUpdatedIp());
		return dto;
	}
	
	@Override
	public void delete(List<Long> seqList) {
		authLevelMenuRepository.delete(seqList);
	}

}
