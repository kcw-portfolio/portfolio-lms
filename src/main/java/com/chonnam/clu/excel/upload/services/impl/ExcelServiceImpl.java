package com.chonnam.clu.excel.upload.services.impl;

import java.io.File;
import java.util.List;
import java.util.Map;

import com.chonnam.clu.excel.upload.services.ExcelService;
import com.chonnam.clu.excel.utils.ExcelRead;
import com.chonnam.clu.excel.utils.ExcelReadOption;

public class ExcelServiceImpl implements ExcelService {

	@Override
	public void excelUpload(File destFile)  {
		ExcelReadOption excelReadOption = new ExcelReadOption();
		excelReadOption.setFilePath(destFile.getAbsolutePath());
		excelReadOption.setOutputColumns("A", "B", "C", "D", "E", "F");
		excelReadOption.setStartRow(2);

		List<Map<String, String>> excelContent = ExcelRead.read(excelReadOption);

		for (Map<String, String> article : excelContent) {
			System.out.println(article.get("A"));
			System.out.println(article.get("B"));
			System.out.println(article.get("C"));
			System.out.println(article.get("D"));
			System.out.println(article.get("E"));
			System.out.println(article.get("F"));

		}
		
	}

//	@Override
//	public void excelUpload(File destFile) throws Exception {
//		ExcelReadOption excelReadOption = new ExcelReadOption();
//		excelReadOption.setFilePath(destFile.getAbsolutePath());
//		excelReadOption.setOutputColumns("A", "B", "C", "D", "E", "F");
//		excelReadOption.setStartRow(2);
//
//		List<Map<String, String>> excelContent = ExcelRead.read(excelReadOption);
//
//		for (Map<String, String> article : excelContent) {
//			System.out.println(article.get("A"));
//			System.out.println(article.get("B"));
//			System.out.println(article.get("C"));
//			System.out.println(article.get("D"));
//			System.out.println(article.get("E"));
//			System.out.println(article.get("F"));
//
//		}
//	}
}
