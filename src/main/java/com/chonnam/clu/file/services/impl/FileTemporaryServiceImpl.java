package com.chonnam.clu.file.services.impl;

import com.chonnam.clu.config.FilePathProperties;
import com.chonnam.clu.file.models.FileTemporary;
import com.chonnam.clu.file.repositories.FileTemporaryRepository;
import com.chonnam.clu.file.services.FileTemporaryService;
import com.chonnam.clu.file.utils.FileUtil;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import org.apache.commons.io.FilenameUtils;

import javax.ws.rs.core.Response;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.UUID;

@Service
public class FileTemporaryServiceImpl implements FileTemporaryService {

    private static final Logger LOG = LogManager.getLogger(FileTemporaryServiceImpl.class);
    @Autowired
    FileTemporaryRepository fileTemporaryRepository;
    
    @Autowired
    FilePathProperties filePathProperties;

    public List<FileTemporary> insert(String boardId, MultipartFile[] files) {
        List<FileTemporary> list = new ArrayList<>();

        Path fileStorageLocation1 = Paths.get(filePathProperties.getFileTemp() + "/").toAbsolutePath().normalize();
        try {
            String tempDirectory = filePathProperties.getFileTemp();
            LOG.debug("fileTempDirectory : " + tempDirectory);
            String temporaryDirectory = filePathProperties.getFileTemp();
            LOG.debug("temporaryDirectory : " + temporaryDirectory);
            int cnt = 0;

            for (MultipartFile multipartFile : files) {
                LOG.debug("cnt : " + ++cnt);
                try {
                    Response response = null;
                    FileTemporary fileTemporary = new FileTemporary();
                    String mimeType = multipartFile.getContentType();
                    byte[] fileAsBytes = multipartFile.getBytes();

                    String originFileName = multipartFile.getOriginalFilename();
                    if(originFileName.contains(File.separator)){
                        originFileName = FileUtil.getFileNameFromFileFullPath(originFileName);
                    }
                    LOG.debug("multipartfile originFileName : " + originFileName); // 파일 이름

                    Date date = new Date();
                    SimpleDateFormat format = new SimpleDateFormat("yyyy");
                    String year = format.format(date);
                    String path = temporaryDirectory + "/" + year;
                    LOG.debug("path : " + path);
                    File f = new File(path);
                    if(!f.exists()) {
                        f.mkdirs();
                    }

                    Path fileStorageLocation2 = Paths.get(path + "/").toAbsolutePath().normalize();

                    UUID uuid = UUID.randomUUID();
                    Long unixTime = System.currentTimeMillis();
                    String uploadFileName = unixTime.toString() + "_" + uuid.toString();

                    fileTemporary.setCategory(boardId);
                    fileTemporary.setId(unixTime.toString() + "_" + uuid.toString()); // unix시간값
                    fileTemporary.setKey(uuid.toString()); // response 대상 //랜덤키
                    fileTemporary.setParamName(multipartFile.getName() + cnt); // response 대상
                    fileTemporary.setName(originFileName);
                    LOG.debug("originFileName : " + originFileName);
                    String ext = FilenameUtils.getExtension(originFileName);
                    LOG.debug("ext : " + ext);
                    fileTemporary.setExt(ext);
                    // String saveName = unixTime.toString() + "_" + originFileName;
                    fileTemporary.setFullPath(path + "/" + uploadFileName);
                    fileTemporary.setFileFolderPath(path);
                    fileTemporary.setMimeType(mimeType);
                    fileTemporary.setFileDate(unixTime.toString());
                    fileTemporary.setSize(fileAsBytes.length);
                    fileTemporary.setInserted(new Date()); // temp파일 업로드 시간


                    list.add(fileTemporary);
                    fileTemporaryRepository.save(fileTemporary);
                    fileTemporary = getFileTemporaryOne(fileTemporary.getKey());
                    response = Response.ok().entity(fileTemporary).build();

                    // 파일 복사 처리
                    if (response.getStatusInfo().getStatusCode() == Response.Status.OK.getStatusCode()
                            || response.getStatusInfo().getStatusCode() == Response.Status.CREATED.getStatusCode()) {
//								InputStream is = formDataBodyPart.getValueAs(InputStream.class);
                        InputStream is = multipartFile.getInputStream();
                        FileTemporary rtnFileTemporary = (FileTemporary) response.getEntity();

                        try {
                            // Path targetLocation1 = fileStorageLocation1.resolve(saveName); // 임시파일 폴더 파일
                            Path targetLocation2 = fileStorageLocation2.resolve(uploadFileName); // 실제파일

                            LOG.debug("targetLocation2 : " + targetLocation2.toString());
                            // Files.copy(is, targetLocation1, StandardCopyOption.REPLACE_EXISTING);
                            // Files.copy(targetLocation1, targetLocation2, StandardCopyOption.REPLACE_EXISTING);
                            Files.copy(is, targetLocation2, StandardCopyOption.REPLACE_EXISTING);
                            LOG.debug("file copy success.................");
                        } catch (IOException e) {
                            e.printStackTrace();
                        }
                        LOG.info("rtnFileTemporary : " + rtnFileTemporary.getSeq());
                    } else {
                        LOG.error("code : " + response.getStatusInfo().getStatusCode() + ", message : "
                                + response.getEntity());
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    @Override
    public FileTemporary getFileTemporaryOne(/* long seq, */String key) {
        FileTemporary fileTemporary = null;
        try {
            fileTemporary = fileTemporaryRepository.findByKey(/* seq, */ key);
        } catch (Exception e) {
            // TODO: handle exception
            e.printStackTrace();
        }
        return fileTemporary;
    }

    @Override
    public Response deleteTempFileByKey(String key) {
        // TODO Auto-generated method stub

        Response response = null;
        try {
            response = deleteTempFileByKeyFunc(key);
        } catch (Exception e) {
            LOG.error(e.getMessage());
        }
        return response;
    }

    public Response deleteTempFileByKeyFunc(String key){

        Response response = null;
        FileTemporary fileTemporary = null;

        File file = null;
        file = checkExistsFile(key);


        if (file!=null && file.exists()) {
            try {
                fileTemporary = getFileTemporaryOne(key);
                fileTemporaryRepository.delete(fileTemporary);
                response = Response.status(Response.Status.OK).entity("success to delete file").build();
            } catch (Exception e) {
                e.printStackTrace();
                response = Response.status(Response.Status.INTERNAL_SERVER_ERROR).entity(e.getMessage()).build();
            }
        }else{
            response = Response.status(Response.Status.INTERNAL_SERVER_ERROR).entity("Not found the file").build();
        }
        return response;
    }

    public File checkExistsFile(String key){

        FileTemporary fileTemporary = null;
        String tempDirectory = filePathProperties.getFileTemp();
        Long countResults =0L;
        String fileDate = null;
        String filename = null;
        String fileFullPath = null;
        boolean fileisExists = false;
        try {
            fileTemporary = getFileTemporaryOne(key);
            if(fileTemporary != null){
                fileDate = fileTemporary.getFileDate();
                filename = fileTemporary.getName();
                fileFullPath = tempDirectory+fileDate+"_"+filename;
                LOG.info("File Full Path: "+fileFullPath);
                File file = new File(fileFullPath);
                fileisExists = checkFileIsExists(file);
                if(fileisExists) {
                    return file;
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }


    public boolean checkFileIsExists(File file){
        if(file.exists()){
            return true;
        }else{
            return false;
        }
    }
}
