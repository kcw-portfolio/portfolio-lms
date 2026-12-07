package com.chonnam.clu.excel.utils;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;

public abstract class Path {
    private String path;

    public String getPath(){
        return path;
    }

    public Path(String path){
        this.path = path;
    }

}
