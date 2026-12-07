package com.chonnam.clu.file.models.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class ImageFileDto {
    Integer uploaded;
    String fileName;
    String url;
    UploadErrorDto error;
}

