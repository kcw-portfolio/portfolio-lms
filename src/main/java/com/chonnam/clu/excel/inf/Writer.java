package com.chonnam.clu.excel.inf;

import com.chonnam.clu.excel.utils.ExcelTarget;

import java.util.List;

public abstract class Writer<T extends ExcelTarget> {

    public abstract void write(List<T> t);
}
