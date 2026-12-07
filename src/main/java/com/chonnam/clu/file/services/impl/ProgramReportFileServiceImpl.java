package com.chonnam.clu.file.services.impl;


import com.chonnam.clu.config.FilePathProperties;
import com.chonnam.clu.file.models.FileTemporary;
import com.chonnam.clu.file.models.ProgramReportFile;


import com.chonnam.clu.file.repositories.ProgramReportFileRepository;
import com.chonnam.clu.file.services.FileTemporaryService;
import com.chonnam.clu.file.services.ProgramReportFileService;
import com.chonnam.clu.program.models.ProgramReport;

import com.chonnam.clu.program.repositories.ProgressReportRepository;
import com.chonnam.clu.utils.SearchParam;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import javax.transaction.Transactional;
import java.io.File;
import java.io.IOException;
import java.net.MalformedURLException;
import java.text.SimpleDateFormat;
import java.util.*;

@Service
public class ProgramReportFileServiceImpl extends
        FileAuditableServiceImpl<ProgramReportFile> implements ProgramReportFileService<ProgramReportFile> {


    @Autowired
    ProgramReportFileRepository programReportFileRepository;

    @Autowired
    FileTemporaryService fileTemporaryService;

    @Autowired
    private FilePathProperties filePathProperties;

    @Autowired
    ProgressReportRepository progressReportRepository;

    private final String PROGRAM_REPORT_ID="programreports";

    private static final Logger LOG = LogManager.getLogger(ProgramReportFileServiceImpl.class);

    @Override
    public ResponseEntity<?> transfer(Long seq, Map map) {
        List<Object> file = new ArrayList<>();
        String key = null;
        Optional<ProgramReport> oPDSPrivate = progressReportRepository.findById(seq);
        if(oPDSPrivate.isPresent()){
            for(int i = 0 ; i< map.size(); i++){
                LOG.info("file" + (i + 1) + ":" + map.get("file" + (i + 1)));
                key = String.valueOf(map.get("file" + (i + 1)));
                LOG.info("key : " + key);
                file.add(getTransFileOne(seq, key).getBody());
            }
        } else {
            return new ResponseEntity<>("null", HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(file, HttpStatus.OK);
    }

    @Override
    public ResponseEntity<?> getTransFileOne(Long seq, String key) {
        ProgramReportFile file = new ProgramReportFile();
        ProgramReport pDSPrivate = null;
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
            file.setFileExt(fileTemporary.getExt());
            file.setFileFolderPath(folderPath);
            file.setFileFullPath(fullPath);
            file.setFileName(fileTemporary.getName());
            file.setFileSize(fileTemporary.getSize());
            file.setId(fileTemporary.getId());
            file.setKey(fileTemporary.getKey());
            file.setMimeType(fileTemporary.getMimeType());
            file.setParamName(fileTemporary.getParamName());
            file.setCategory(PROGRAM_REPORT_ID);
            file.setInserted(new Date());
            //noinspection OptionalGetWithoutIsPresent
            file.setProgramReport(progressReportRepository.findById(seq).get());

            file = programReportFileRepository.save(file);
            programReportFileRepository.refresh(file);

            result = new ResponseEntity<>(file, HttpStatus.OK);

        } catch (Exception e) {
            e.printStackTrace();
            return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
        }

        // 파일 복사 처리
        if (result.getStatusCode() == HttpStatus.OK || result.getStatusCode() == HttpStatus.CREATED) {
            try {
                super.fileCopy((ProgramReportFile)result.getBody(), year);
            } catch (Exception e) {
                e.printStackTrace();
                result = new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
            }
        } else {
            result = new ResponseEntity<>("file copy failure", HttpStatus.NOT_FOUND);
        }
        return result;
    }

    @Transactional
    @Override
    public ProgramReportFile getFileOne(String key) {
        ProgramReportFile file = null;
        try {
            file = super.fileNullCheck(programReportFileRepository.findByKey(key));
        } catch (Exception e) {
            e.printStackTrace();
        }
        return file;
    }

    @Transactional
    @Override
    public <U> U findAll(SearchParam searchParam, Long seq) {
        U u = null;
        try {
            u =  programReportFileRepository.findAll(searchParam, seq, ProgramReportFile.class);
        } catch (Exception e) {
            e.printStackTrace();
            LOG.error("PDSPrivateFile findAll error : " + e.getMessage());
        }
        return u;
    }

    @Transactional
    @Override
    public Resource download(String key, Boolean routing) throws IOException {
        try {
            ProgramReportFile file = getFileOne(key);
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
        return super.fileNullCheck(programReportFileRepository.findByKey(key)) != null;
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

        //pDSPrivateFileRepository.delete(seqList);
        //데이터 삭제 전 정보 저장
        for (Long seq : seqList) {
            ProgramReportFile programReportFile = programReportFileRepository.findById(seq).get();

            //PDSPrivateFile 자료 삭제
            deleteFileByKey(programReportFile.getKey());
            programReportFileRepository.delete(seqList);
        }
    }

    private ResponseEntity<?> deleteFileByKeyFunc(String key, boolean flag) {

        File chkfile = null;
        ProgramReportFile file = null;

        ResponseEntity<?> result = null;
        chkfile = checkExistsFile(key);

        if (chkfile != null && chkfile.exists()) {
            try {
                chkfile.delete();
                if (flag) {
                    file = getFileOne(key);
                    programReportFileRepository.delete(file);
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

        ProgramReportFile file = null;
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
