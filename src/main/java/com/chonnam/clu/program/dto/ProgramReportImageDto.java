package com.chonnam.clu.program.dto;

import com.chonnam.clu.file.utils.FileUtil;
import com.chonnam.clu.program.models.ProgramReport;
import com.chonnam.clu.program.models.ProgramReportImage;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.apache.commons.io.FilenameUtils;
import org.springframework.web.multipart.MultipartFile;

import javax.persistence.Access;
import java.io.File;
import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.UUID;


public class ProgramReportImageDto {


    @Getter
    @NoArgsConstructor(access = AccessLevel.PROTECTED)
    public static class req{

        private int kind;
        private MultipartFile file;
        private String description;
        private ProgramReport programReport;
        private String boardId;
        private Path fileStorageLocation;
        private String uploadFileName;

        @Builder
        public req(int kind,String description,ProgramReport programReport,String boardId,MultipartFile file){
            this.kind = kind;
            this.description= description;
            this.programReport = programReport;
            this.boardId = boardId;
            this.file = file;
        }

        public void setFile(MultipartFile file) {
            this.file = file;
        }

        public ProgramReportImage parseFileInfo(String imageFileDirectory) throws IOException {

            String mimeType = this.file.getContentType();
            String originFileName = this.file.getOriginalFilename();
            if (originFileName.contains("\\")) {
                originFileName = FileUtil.getFileNameFromFileFullPath(originFileName);
            }
            UUID uuid = UUID.randomUUID();
            Long unixTime = System.currentTimeMillis();
            String uploadFileName = unixTime.toString() + "_" + originFileName;
            saveUploadFileName(uploadFileName);
            Date date = new Date();
            SimpleDateFormat format = new SimpleDateFormat("yyyy/MM");
            String yearMonth = format.format(date);
            String path = imageFileDirectory + "/" + this.boardId + "/" + yearMonth;
            Path fileStorageLocation = Paths.get(path + "/").toAbsolutePath().normalize();
            saveFileLocation(fileStorageLocation);
            File f = new File(path);
            if (!f.exists()) {
                f.mkdirs();
            }

            return ProgramReportImage.builder().
                        category(this.boardId).
                        id(unixTime.toString()+"_"+uuid.toString()).
                        key(uuid.toString()).
                        paramName(this.file.getName()).
                        fileFolderPath(path).
                        name(originFileName).
                        ext(FilenameUtils.getExtension(originFileName)).
                        fullPath(path+"/"+uploadFileName).
                        mimeType(mimeType).
                        fileDate(unixTime.toString()).
                        size(this.file.getBytes().length).
                        uploaded(1).
                        kind(this.kind).
                        description(this.description).
                        programReport(this.programReport).build();

        }

        private void saveFileLocation(Path fileStorageLocation){
            this.fileStorageLocation = fileStorageLocation;
        }
        private void saveUploadFileName(String uploadFileName){
            this.uploadFileName = uploadFileName;
        }

    }
}
