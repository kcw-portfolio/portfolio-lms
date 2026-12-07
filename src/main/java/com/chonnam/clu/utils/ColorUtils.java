package com.chonnam.clu.utils;

import java.awt.Color;
import java.math.BigInteger;

import org.apache.poi.hssf.record.PaletteRecord;
import org.apache.poi.hssf.usermodel.HSSFPalette;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.hssf.util.HSSFColor.HSSFColorPredefined;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ColorUtils {

	public static short[] toRgb(PaletteRecord palette, short index) {
		// Handle the special AUTOMATIC case
		if (index == HSSFColor.HSSFColorPredefined.AUTOMATIC.getIndex()) {
			return HSSFColor.HSSFColorPredefined.AUTOMATIC.getColor().getTriplet();
		}
		byte[] b = palette.getColor(index);
		return (b == null) ? null : new short[] { (short) (b[0] & 0xff), (short) (b[1] & 0xff), (short) (b[2] & 0xff) };
	}

	public static HSSFColor getRgbToHSSFColor(int r,int g,int b ) {
		HSSFWorkbook workbook = new HSSFWorkbook();
		HSSFPalette palette = workbook.getCustomPalette();
		return palette.findSimilarColor(r, g, b);
	}
	
	public static HSSFColor buildHSSFColor(int redColor, int greenColor, int blueColor) {
		HSSFWorkbook workbook = new HSSFWorkbook();
		HSSFPalette palette = workbook.getCustomPalette();
		byte r = BigInteger.valueOf(redColor).byteValue();
		byte g = BigInteger.valueOf(greenColor).byteValue();
		byte b = BigInteger.valueOf(blueColor).byteValue();
		HSSFColor targetColor = palette.findColor(r, g, b);
		if (targetColor == null) {
			palette.setColorAtIndex(HSSFColorPredefined.LAVENDER.getIndex(), r, g, b);
			targetColor = palette.getColor(HSSFColorPredefined.LAVENDER.getIndex());
		}
		return targetColor;
	}
}
