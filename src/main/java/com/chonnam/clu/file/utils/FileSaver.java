package com.chonnam.clu.file.utils;

import com.chonnam.clu.excel.inf.Writer;
import com.chonnam.clu.excel.utils.Path;
import com.chonnam.clu.excel.utils.StreamingWriter;
import com.chonnam.clu.program.dto.ProgramReportView;
import com.chonnam.clu.program.models.Program;
import lombok.Getter;
import org.apache.poi.ss.usermodel.Workbook;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

import static java.util.Objects.nonNull;

@Getter
public class FileSaver {

    private File file;
    private StreamingWriter written;
    private String path;

    public FileSaver(StreamingWriter written) {
        this.written = written;
    }

    public void write(Path path) {

        File file = new File(path.getPath());
        FileOutputStream fos = null;

        try {
            fos = new FileOutputStream(file);
            written.getWorkbook().write(fos);

        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            streamOpenThenClose(written.getWorkbook());
            streamOpenThenClose(fos);
        }
    }

    public void streamOpenThenClose(FileOutputStream outputStream) {
        try {
            if (nonNull(outputStream)) {
                outputStream.close();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void streamOpenThenClose(Workbook workbook) {

        try {
            if (nonNull(workbook)) {
                workbook.close();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

}
