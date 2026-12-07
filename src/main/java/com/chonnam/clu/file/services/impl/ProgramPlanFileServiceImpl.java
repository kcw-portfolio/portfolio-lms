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
import com.chonnam.clu.file.models.ProgramChangeFile;
import com.chonnam.clu.file.models.ProgramPlanFile;
import com.chonnam.clu.file.models.ProgramPlanFile;
import com.chonnam.clu.file.repositories.ProgramPlanFileRepository;
import com.chonnam.clu.file.services.FileTemporaryService;
import com.chonnam.clu.file.services.ProgramChangeFileService;
import com.chonnam.clu.file.services.ProgramPlanFileService;
import com.chonnam.clu.program.models.Program;
import com.chonnam.clu.program.models.ProgramChange;
import com.chonnam.clu.program.repositories.ProgramRepository;
import com.chonnam.clu.program.services.ModelConvertService;
import com.chonnam.clu.utils.SearchParam;

@Service
public class ProgramPlanFileServiceImpl extends FileAuditableServiceImpl<ProgramPlanFile> implements ProgramPlanFileService<ProgramPlanFile> {

    private static final Logger LOG = LogManager.getLogger(ProgramPlanFileServiceImpl.class);

    @Autowired
    ProgramPlanFileRepository programPlanFileRepository;
    @Autowired
    FileTemporaryService fileTemporaryService;
    @Autowired
    ProgramRepository programRepository;
    @Autowired
    private FilePathProperties filePathProperties;
    @Autowired
    private ProgramChangeFileService programChangeFileService;
    @Autowired
    private ModelConvertService modelConvertService;
    
    final String BOARD_ID = "programPlan";

    @Override
    public ResponseEntity<?> transfer(Long boardSeq, Map map) {
        List<Object> file = new ArrayList<>();
        String key = null;
        Optional<Program> oProgramPlan = programRepository.findById(boardSeq);
        if(oProgramPlan.isPresent()){
            for(int i = 0 ; i< map.size(); i++){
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
        ProgramPlanFile file = new ProgramPlanFile();
        Program program = null;
        FileTemporary fileTemporary = null;
        ResponseEntity<?> result = null;
        Date date = new Date();
        SimpleDateFormat format = new SimpleDateFormat("yyyy");
        String year = format.format(date);
        try {
            fileTemporary = fileTemporaryService.getFileTemporaryOne(key);
            String folderPath = filePathProperties.getFileUpload() + "/" + year;
            file.setFileDate(fileTemporary.getFileDate());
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
            //noinspection OptionalGetWithoutIsPresent
            file.setProgram(programRepository.findById(boardSeq).get());
            /*
            if (loginData != null) {
                file.setInsertedBy(loginData.getSeq());
            }
             */
            file = programPlanFileRepository.save(file);
            programPlanFileRepository.refresh(file);

            result = new ResponseEntity<>(file, HttpStatus.OK);

        } catch (Exception e) {
            e.printStackTrace();
            return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
        }

        // 파일 복사 처리
        if (result.getStatusCode() == HttpStatus.OK || result.getStatusCode() == HttpStatus.CREATED) {
            try {
                super.fileCopy((ProgramPlanFile)result.getBody(), year);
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
    public ProgramPlanFile getFileOne(String key) {
        ProgramPlanFile file = null;
        try {
            file = super.fileNullCheck(programPlanFileRepository.findByKey(key));
        } catch (Exception e) {
            e.printStackTrace();
        }
        return file;
    }

    @Override
    public <U> U findAll(SearchParam searchParam, Long boardSeq) {
    	U u = null;
        try {
            u = programPlanFileRepository.findAll(searchParam, boardSeq, ProgramPlanFile.class);            
        } catch (Exception e) {
        	e.printStackTrace();
        	LOG.error("ProgramPlanFile findAll error : " + e.getMessage());
        }
        return u;
    }

    @Override
    public Resource download(String key, Boolean routing) throws IOException {
        try {
            ProgramPlanFile file = getFileOne(key);
            Resource resource = super.getDownloadResource(file, key);
            if (resource.exists()) {
                /* 파일 다운로드 카운트 추가할 경우 주석 해제
                if (!routing) {
                    file.setDownloadCnt(file.getDownloadCnt() + 1);
                    fileRepository.save(file);
                }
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
        return super.fileNullCheck(programPlanFileRepository.findByKey(key)) != null;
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
    
    @Override
	public void delete(List<Long> seqList) {

    	//programPlanFileRepository.delete(seqList);    	    	
    	//데이터 삭제 전 정보 저장		
		for (Long seq : seqList) {
			ProgramPlanFile programPlanFile = programPlanFileRepository.findBySeq(seq);
			
			//ProgramPlanFile 자료 파일 삭제
			deleteFileByKey(programPlanFile.getKey());
			programPlanFileRepository.delete(seq);	
		}    	
	}

    private ResponseEntity<?> deleteFileByKeyFunc(String key, boolean flag) {

        File chkfile = null;
        ProgramPlanFile file = null;

        ResponseEntity<?> result = null;
        chkfile = checkExistsFile(key);

        if (chkfile != null && chkfile.exists()) {
            try {
                chkfile.delete();
                if (flag) {
                    file = getFileOne(key);
                    programPlanFileRepository.delete(file);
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

    private File checkExistsFile(String key) {

        ProgramPlanFile file = null;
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

	@Override
	public List<ProgramChangeFile> move(Program program,ProgramChange programChange) {
		
		List<ProgramPlanFile> originFiles = program.getProgramPlanFiles();
		List<ProgramChangeFile> programChangesfiles = modelConvertService.toProgramChangeFile(originFiles);
		
		for(ProgramChangeFile pcf: programChangesfiles) {
			pcf.setProgramChange(programChange);
		}
		
		return programChangeFileService.saveAll(programChangesfiles);

	}

	@Override
	public List<ProgramPlanFile> findByProgram(Program program) {
		return programPlanFileRepository.findByProgram(program);
	}

	@Override
	public List<ProgramPlanFile> saveAll(List<ProgramPlanFile> saveFiles) {
		return programPlanFileRepository.saveAll(saveFiles);
	}

	
	
	
    


}
