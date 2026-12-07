package com.chonnam.clu.file.services.impl;

import com.chonnam.clu.config.FilePathProperties;
import com.chonnam.clu.file.models.FileTemporary;
import com.chonnam.clu.file.models.ImageFile;
import com.chonnam.clu.file.models.NoticeFile;
import com.chonnam.clu.file.repositories.ImageFileRepository;
import com.chonnam.clu.file.services.ImageFileService;
import com.chonnam.clu.file.utils.FileUtil;
import org.apache.commons.io.FilenameUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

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
import java.util.Date;
import java.util.UUID;

@Service
public class ImageFileServiceImpl implements ImageFileService {

    private static final Logger LOG = LogManager.getLogger(ImageFileServiceImpl.class);
    @Autowired
    ImageFileRepository imageFileRepository;
    @Autowired
    private FilePathProperties filePathProperties;

    @Override
    public ImageFile insert(String boardId, MultipartFile[] files) {
        String imageFileDirectory = filePathProperties.getBoardImageFile();
        ImageFile imageFile = new ImageFile();
        for (MultipartFile multipartFile : files) {
            try {
                Response response = null;
                String mimeType = multipartFile.getContentType();
                String originFileName = multipartFile.getOriginalFilename();                
                if (originFileName.contains(File.separator)) {
					originFileName = FileUtil.getFileNameFromFileFullPath(originFileName);
                }
                UUID uuid = UUID.randomUUID();
                Long unixTime = System.currentTimeMillis();
                String uploadFileName = unixTime.toString() + "_" + originFileName;
                Date date = new Date();
                SimpleDateFormat format = new SimpleDateFormat("yyyy/MM");
                String yearMonth = format.format(date);
                String path = imageFileDirectory +File.separator + boardId + File.separator + yearMonth;
                Path fileStorageLocation = Paths.get(path + File.separator).toAbsolutePath().normalize();
                File f = new File(path);
                if (!f.exists()) {
                    f.mkdirs();
                }
                imageFile = new ImageFile(boardId, unixTime.toString() + "_" + uuid.toString(), uuid.toString(), multipartFile.getName(), path,
                        originFileName, FilenameUtils.getExtension(originFileName),
                        path + File.separator + uploadFileName, mimeType, unixTime.toString(), multipartFile.getBytes().length, 1);
                try {
                imageFile = imageFileRepository.save(imageFile);
                InputStream is = multipartFile.getInputStream();
                    Path savePath = fileStorageLocation.resolve(uploadFileName);
                    Files.copy(is, savePath, StandardCopyOption.REPLACE_EXISTING);
                } catch (IOException e) {
                    imageFile.setUploaded(0);
                    imageFile.setError(e.getMessage());
                    e.printStackTrace();
                }
            } catch (Exception e) {
                imageFile.setUploaded(0);
                imageFile.setError(e.getMessage());
                e.printStackTrace();
            }
            break;
        }
        return imageFile;
    }

    @Override
    public Resource download(Long seq) {
        Resource resource = null;
        try {
            ImageFile imageFile = imageFileRepository.getOne(seq);
             resource = getDownloadResource(imageFile);
        } catch (MalformedURLException e) {
            e.printStackTrace();
        }
        return resource;
    }

    @Override
    public ResponseEntity<?> deleteImageFileBySeq(Long seq) {
        ResponseEntity<?> result = null;
        try {
            result = deleteFileByKeyFunc(seq, true);
        } catch (Exception e) {
            e.printStackTrace();
            return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
        }
        return result;
    }

    protected Resource getDownloadResource(ImageFile file) throws MalformedURLException {
        Path fileSourceLocation = Paths.get(file.getFileFolderPath() + "/")
                .toAbsolutePath().normalize();
        String fileName = file.getFileDate() + "_" + file.getName();
        LOG.debug("fileName : " + fileName);
        // Path filePath = fileSourceLocation.resolve(fileName).normalize();
        Path filePath = fileSourceLocation.resolve(fileName).normalize();
        Resource resource = new UrlResource(filePath.toUri());
        LOG.debug("filepathuri : " + filePath.toUri().toString());
        return resource;
    }

    private ResponseEntity<?> deleteFileByKeyFunc(Long seq, boolean flag) {

        File chkfile = null;
        ImageFile file = null;

        ResponseEntity<?> result = null;
        chkfile = checkExistsFile(seq);

        if (chkfile != null && chkfile.exists()) {
            try {
                chkfile.delete();
                if (flag) {
                    file = imageFileRepository.getOne(seq);
                    imageFileRepository.delete(file);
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

    private File checkExistsFile(Long seq) {

        ImageFile file = null;
        File chkfile = null;
        String fileFullPath = null;
        boolean fileisExists = false;
        try {
            file = imageFileRepository.getOne(seq);
            if (file != null) {
                fileFullPath = file.getFullPath();
                LOG.info("fileFullPath : " + fileFullPath);
                chkfile = new File(fileFullPath);
                fileisExists = checkFileIsExists(chkfile);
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

    protected boolean checkFileIsExists(File file) {
        if (file.exists()) {
            return true;
        } else {
            return false;
        }
    }
}
