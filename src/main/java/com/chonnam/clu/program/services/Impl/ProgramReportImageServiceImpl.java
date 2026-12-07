package com.chonnam.clu.program.services.Impl;

import com.chonnam.clu.config.FilePathProperties;
import com.chonnam.clu.file.models.ImageFile;
import com.chonnam.clu.file.services.ImageFileService;
import com.chonnam.clu.file.utils.FileUtil;
import com.chonnam.clu.program.dto.ProgramReportImageDto;
import com.chonnam.clu.program.models.ProgramReportImage;
import com.chonnam.clu.program.repositories.ProgramReportImageRepository;
import com.chonnam.clu.program.services.ProgramReportImageService;
import org.apache.commons.io.FilenameUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import javax.transaction.Transactional;
import javax.ws.rs.core.Response;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.net.MalformedURLException;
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
public class ProgramReportImageServiceImpl implements ProgramReportImageService {

    @Autowired
    private FilePathProperties filePathProperties;

    @Autowired
    private ProgramReportImageRepository programReportImageRepository;


    private static Logger LOG = LogManager.getLogger(ProgramReportImageServiceImpl.class);


    @Override
    public ProgramReportImage insert(ProgramReportImageDto.req imageData) {
        String imageFileDirectory = filePathProperties.getBoardImageFile();
        ProgramReportImage programReportImage = null;

            try {
                programReportImage = imageData.parseFileInfo(imageFileDirectory);
                programReportImage = programReportImageRepository.save(programReportImage);
                InputStream is = imageData.getFile().getInputStream();
                Path savePath = imageData.getFileStorageLocation().resolve(imageData.getUploadFileName());
                Files.copy(is, savePath, StandardCopyOption.REPLACE_EXISTING);
            } catch (IOException e) {
                e.printStackTrace();
                programReportImage.rollBackUploadState();
            }
//        }
        return programReportImage;
    }

    @Override
    public void update(Long seq, MultipartFile multipartFile) {
        String imageFileDirectory = filePathProperties.getBoardImageFile();
        ProgramReportImage programReportImage = null;
        programReportImage = programReportImageRepository.findById(seq).orElse(null);

    }

    @Transactional
    @Override
    public Resource download(Long seq) {
        Resource resource = null;
        try {
            ProgramReportImage imageFile = programReportImageRepository.getOne(seq);
            resource = getDownloadResource(imageFile);
        } catch (MalformedURLException e) {
            e.printStackTrace();
        }
        return resource;
    }

    @Override
    public ResponseEntity<?> deleteImageFileBySeq(Long seq) {
        return null;
    }


    protected Resource getDownloadResource(ProgramReportImage file) throws MalformedURLException {
        Path fileSourceLocation = Paths.get(file.getFileFolderPath() + "/")
                .toAbsolutePath().normalize();
        String fileName = file.getFileDate() + "_" + file.getName();
        LOG.info("fileName : " + fileName);
        Path filePath = fileSourceLocation.resolve(fileName).normalize();
        Resource resource = new UrlResource(filePath.toUri());
        LOG.info("filepathuri : " + filePath.toUri().toString());
        return resource;
    }

    @Transactional
    @Override
    public boolean delete(Long seq) {
        programReportImageRepository.deleteById(seq);
        return true;
    }
}
