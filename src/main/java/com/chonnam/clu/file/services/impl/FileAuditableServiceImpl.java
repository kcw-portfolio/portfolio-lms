package com.chonnam.clu.file.services.impl;

import com.chonnam.clu.config.FilePathProperties;
import com.chonnam.clu.file.models.FileAuditable;
import com.chonnam.clu.file.models.NoticeFile;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.io.File;
import java.net.MalformedURLException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.text.SimpleDateFormat;
import java.util.Date;

public class FileAuditableServiceImpl<T extends FileAuditable> {

    private static final Logger LOG = LogManager.getLogger(FileAuditableServiceImpl.class);
    
    @Autowired
    FilePathProperties filePathProperties;

    protected Resource getDownloadResource(T file, String key) throws MalformedURLException {
        LOG.info("key" + key);
        Path fileSourceLocation = Paths.get(file.getFileFolderPath() + "/")
                .toAbsolutePath().normalize();
        String fileName = file.getFileDate() + "_" + file.getFileName();
        LOG.info("fileName : " + fileName);
        // Path filePath = fileSourceLocation.resolve(fileName).normalize();
        Path filePath = fileSourceLocation.resolve(fileName).normalize();
        Resource resource = new UrlResource(filePath.toUri());
        LOG.info("filepathuri : " + filePath.toUri().toString());
        return resource;
    }

    protected T fileNullCheck(T file){
        T t = null;
        if (file == null) {
            LOG.info("file is null");
        } else {
            t = file;
            LOG.info("file id : " + file.getId());
        }
        return t;
    }

    protected void fileCopy(T rtnFileTemporary, String year) throws Exception {

        String sourcePath = filePathProperties.getFileTemp() + "/" + year;
        String path = filePathProperties.getFileUpload() + "/" + year;

        Path fileStorageLocation1 = Paths.get(path + "/").toAbsolutePath().normalize();
        Path fileSourceLocation1 = Paths.get(sourcePath + "/").toAbsolutePath().normalize();
        String saveName = rtnFileTemporary.getFileDate() + "_" + rtnFileTemporary.getFileName();

        File f = new File(path);
        if (!f.exists()) {
            f.mkdirs();
        }
        Path sourceLocation1 = fileSourceLocation1.resolve(rtnFileTemporary.getId());
        Path targetLocation1 = fileStorageLocation1.resolve(saveName);
        Files.copy(sourceLocation1, targetLocation1, StandardCopyOption.REPLACE_EXISTING);
        LOG.info("file copy success.................");
    }

    protected boolean checkFileIsExists(File file) {
        if (file.exists()) {
            return true;
        } else {
            return false;
        }
    }
}
