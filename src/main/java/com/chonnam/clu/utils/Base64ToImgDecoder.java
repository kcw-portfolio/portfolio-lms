package com.chonnam.clu.utils;

import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.UUID;

import javax.imageio.ImageIO;
import javax.xml.bind.DatatypeConverter;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.chonnam.clu.config.FilePathProperties;


public class Base64ToImgDecoder {
	
	
	
	private final Logger LOG = LogManager.getLogger(Base64ToImgDecoder.class);
	
	public /*static*/String decoder(FilePathProperties filePathProperties, String base64/*, String target*/, boolean flag) {

		String data = base64.split(",")[1];
		byte[] imageBytes = DatatypeConverter.parseBase64Binary(data);
		
		String path = null;
		UUID uuid = UUID.randomUUID();
		Long unixTime = System.currentTimeMillis();
		String saveName = null;

		try {
			Date date = new Date();
			SimpleDateFormat format = new SimpleDateFormat("yyyy");
			String year = format.format(date);
			String path2 = filePathProperties.getExcelDownload()+File.separator+"pic"+File.separator+year+File.separator;
			String path3 = filePathProperties.getExcelDownload()+File.separator+"sign"+File.separator+year+File.separator;
//			LOG.info("path2 : " + path2);
			if(flag) {
//				path = "C:/photo"+"/"+year+"/pic";
				path = path2;
			} else {
//				path = "C:/photo"+"/"+year+"/sign";
				path = path3;
			}
//			String saveName = univName+"_"+studentNum+".png";
			saveName = uuid.toString()+"_"+unixTime.toString()+".png";
			String fullPath = path + "/" + saveName;
			LOG.debug("fullpath : " + fullPath);			
			File f = new File(path);
			
			if(!f.exists()) {
				f.mkdirs();
			}

			BufferedImage bufImg = ImageIO.read(new ByteArrayInputStream(imageBytes));
			ImageIO.write(bufImg, "png", new File(fullPath));
			
			
			
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return null;
		}
		return saveName;
	}

}
