package com.chonnam.clu.file.services.impl;

import java.io.File;
import java.io.IOException;
import java.net.MalformedURLException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.chonnam.clu.config.FilePathProperties;
import com.chonnam.clu.file.models.FileTemporary;
import com.chonnam.clu.file.models.NoticeFile;
import com.chonnam.clu.file.models.ProgramOnlineFile;
import com.chonnam.clu.file.models.ProgramPlanFile;
import com.chonnam.clu.file.repositories.ProgramOnlineFileRepository;
import com.chonnam.clu.file.services.FileTemporaryService;
import com.chonnam.clu.file.services.ProgramOnlineFileService;
import com.chonnam.clu.program.models.Program;

import com.chonnam.clu.program.repositories.ProgramRepository;
import com.chonnam.clu.utils.SearchParam;

@Service
public class ProgramOnlineFileServiceImpl extends FileAuditableServiceImpl<ProgramOnlineFile>
		implements ProgramOnlineFileService<ProgramOnlineFile> {

	private static final Logger LOG = LogManager.getLogger(ProgramOnlineFileServiceImpl.class);

	@Autowired
	ProgramOnlineFileRepository programOnlineFileRepository;
	@Autowired
	FileTemporaryService fileTemporaryService;
	@Autowired
	ProgramRepository programRepository;
	@Autowired
	private FilePathProperties filePathProperties;

	final String BOARD_ID = "programOnline";

	@Override
	public ResponseEntity<?> transfer(Long boardSeq, Map map) {
		List<Object> file = new ArrayList<>();
		String key = null;
		Optional<Program> oProgramOnline = programRepository.findById(boardSeq);
		if (oProgramOnline.isPresent()) {
			for (int i = 0; i < map.size(); i++) {
				LOG.info("file" + (i + 1) + ":" + map.get("file" + (i + 1)));
				key = String.valueOf(map.get("file" + (i + 1)));
				LOG.info("key : " + key);
				file.add(getTransFileOne(boardSeq, key).getBody());
			}
		} else {
			return new ResponseEntity<>("null", HttpStatus.NOT_FOUND);
		}
		return new ResponseEntity<>(file, HttpStatus.OK);
	}

	@Override
	public ResponseEntity<?> getTransFileOne(Long boardSeq, String key) {
		ProgramOnlineFile file = new ProgramOnlineFile();
		Program program = null;
		FileTemporary fileTemporary = null;
		ResponseEntity<?> result = null;
		Date date = new Date();
		SimpleDateFormat format = new SimpleDateFormat("yyyy");
		String year = format.format(date);
		try {
			fileTemporary = fileTemporaryService.getFileTemporaryOne(key);
			file.setFileDate(fileTemporary.getFileDate());
			String folderPath = filePathProperties.getFileUpload() + "/" + year;
            //파일 업로드 시간 포함으로 수정
            String fullPath  = filePathProperties.getFileUpload() + "/" + year +"/"+ fileTemporary.getFileDate()+"_"+fileTemporary.getName();            
            LOG.debug("id : " + fileTemporary.getId());
            LOG.debug("path : " + filePathProperties.getFileUpload());
            LOG.debug("folderPath : " + fullPath);
            LOG.debug("fullPath : " + fullPath);
			file.setFileExt(fileTemporary.getExt());
			file.setFileFolderPath(folderPath);
			file.setFileFullPath(fullPath);
			file.setFileName(fileTemporary.getName());
			file.setFileSize(fileTemporary.getSize());
			file.setId(fileTemporary.getId());
			file.setKey(fileTemporary.getKey());
			file.setMimeType(fileTemporary.getMimeType());
			file.setParamName(fileTemporary.getParamName());
			file.setCategory(BOARD_ID);
			file.setInserted(new Date());
			// noinspection OptionalGetWithoutIsPresent
			file.setProgram(programRepository.findById(boardSeq).get());
			/*
			 * if (loginData != null) { file.setInsertedBy(loginData.getSeq()); }
			 */
			file = programOnlineFileRepository.save(file);
			programOnlineFileRepository.refresh(file);

			result = new ResponseEntity<>(file, HttpStatus.OK);

		} catch (Exception e) {
			e.printStackTrace();
			return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
		}

		// 파일 복사 처리
		if (result.getStatusCode() == HttpStatus.OK || result.getStatusCode() == HttpStatus.CREATED) {
			try {
				super.fileCopy((ProgramOnlineFile) result.getBody(), year);
			} catch (Exception e) {
				e.printStackTrace();
				result = new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
			}
		} else {
			result = new ResponseEntity<>("file copy failure", HttpStatus.NOT_FOUND);
		}
		return result;
	}

	@Override
	public ProgramOnlineFile getFileOne(String key) {
		ProgramOnlineFile file = null;
		try {
			file = super.fileNullCheck(programOnlineFileRepository.findByKey(key));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return file;
	}

	@Override
	public <U> U findAll(SearchParam searchParam, Long boardSeq) {
		U u = null;
		try {
			u = programOnlineFileRepository.findAll(searchParam, boardSeq,
					ProgramOnlineFile.class);
		} catch (Exception e) {
			e.printStackTrace();
        	LOG.error("ProgramOnlineFile findAll error : " + e.getMessage());
		}
		return u;
	}

	@Override
	public Resource download(String key, Boolean routing) throws IOException {
		try {
			ProgramOnlineFile file = getFileOne(key);
			Resource resource = super.getDownloadResource(file, key);
			if (resource.exists()) {
				/*
				 * 파일 다운로드 카운트 추가할 경우 주석 해제 if (!routing) {
				 * file.setDownloadCnt(file.getDownloadCnt() + 1); fileRepository.save(file); }
				 */
				return resource;
			} else {
				LOG.info("파일을 찾을 수 없습니다");
				return null;
			}
		} catch (MalformedURLException e) {
			LOG.info("파일을 찾을 수 없습니다2");
			return null;
		}

	}

	@Override
	public boolean fileExist(String key) {
		LOG.info("key : " + key);
		return super.fileNullCheck(programOnlineFileRepository.findByKey(key)) != null;
	}

	@Override
	public ResponseEntity<?> deleteFileByKey(String key) {

		ResponseEntity<?> result = null;
		try {
			result = deleteFileByKeyFunc(key, true);
		} catch (Exception e) {
			e.printStackTrace();
			return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
		}
		return result;
	}

	private ResponseEntity<?> deleteFileByKeyFunc(String key, boolean flag) {

		File chkfile = null;
		ProgramOnlineFile file = null;

		ResponseEntity<?> result = null;
		chkfile = checkExistsFile(key);

		if (chkfile != null && chkfile.exists()) {
			try {
				chkfile.delete();
				if (flag) {
					file = getFileOne(key);
					programOnlineFileRepository.delete(file);
				}
				result = new ResponseEntity<>("success to delete file", HttpStatus.OK);
			} catch (Exception e) {
				e.printStackTrace();
				return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
			}
		} else {
			result = new ResponseEntity<>("Not Found The File", HttpStatus.NOT_FOUND);
		}
		return result;
	}


    @Override
	public void delete(List<Long> seqList) {

    	//programOnlineFileRepository.delete(seqList);    	    	
    	//데이터 삭제 전 정보 저장		
		for (Long seq : seqList) {
			ProgramOnlineFile programOnlineFile = programOnlineFileRepository.findBySeq(seq);
			
			//ProgramOnlineFile 자료 삭제
			deleteFileByKey(programOnlineFile.getKey());
			programOnlineFileRepository.delete(seq);	
		}    	
	}
    
    
	private File checkExistsFile(String key) {

		ProgramOnlineFile file = null;
		File chkfile = null;
		String fileFullPath = null;
		boolean fileisExists = false;
		try {
			file = getFileOne(key);
			if (file != null) {
				fileFullPath = file.getFileFullPath();
				LOG.info("fileFullPath : " + fileFullPath);
				chkfile = new File(fileFullPath);
				fileisExists = super.checkFileIsExists(chkfile);
				if (fileisExists) {
					return chkfile;
				} else {
					return null;
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}

}
