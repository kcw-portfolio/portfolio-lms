package com.chonnam.clu;

import java.io.File;
import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import com.chonnam.clu.config.FilePathProperties;
import com.chonnam.clu.mails.model.Account;
import com.chonnam.clu.mails.model.ServiceList;
import com.chonnam.clu.mails.model.TemplateTypeList;
import com.chonnam.clu.mails.repositories.AccountRepository;
import com.chonnam.clu.mails.repositories.ServiceListRepository;
import com.chonnam.clu.mails.repositories.TemplateTypeListRepository;
import com.chonnam.clu.program.models.Setting;
import com.chonnam.clu.program.services.SettingService;
import com.chonnam.clu.utils.FileUtils;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Component
public class InitRunner implements ApplicationRunner {

	@Autowired
    private final AccountRepository accountRepository;
    private final ServiceListRepository serviceListRepository;
    private final TemplateTypeListRepository templateTypeListRepository;
    
    @Autowired
    private final SettingService settingService;

	@Autowired
	private FilePathProperties propFilePath;
	
    private static Logger LOG = LogManager.getLogger(InitRunner.class);
    
    
    SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

    @Override
    public void run(ApplicationArguments args) throws Exception {
    	LOG.debug("InitRunner..................");
    	try {
    		/*
    		Setting setting  = settingService.findBySeq(1L);
    		if(setting == null || (setting != null && !Boolean.parseBoolean(setting.getAttribute1()))) {
    			adminCreate();
    			createServiceList();
    			createTemplateTypeList();
    			TTLScheduler();
    		} 
    		*/
    		
    		//파일경로 생성
    		FileUtils.makeDirectory(propFilePath.getExcelTemp());			//엑셀 임시경로
    		FileUtils.makeDirectory(propFilePath.getExcelDownload());		//엑셀 다운로드
    		FileUtils.makeDirectory(propFilePath.getFileTemp());			//파일 임시 경로
    		FileUtils.makeDirectory(propFilePath.getFileUpload());			//파일 업로드 경로
    		FileUtils.makeDirectory(propFilePath.getForms());				//양식 저장 경로
    		FileUtils.makeDirectory(propFilePath.getBoardImageFile());		//게시판 이미지 저장 경로
			
		} catch (Exception e) {
			e.printStackTrace();
			LOG.error("eror : " + e.getMessage());
		}
    }

    // this func. is using for test send Report to admin
    public void adminCreate() {
        Date time = new Date();

        Account data1 = new Account();

        data1.setId("postmaster@imrbiz.co.kr");
        data1.setService("standalone");
        data1.setPassword("imr8922");
        data1.setPort(25);
        data1.setInserted(Timestamp.valueOf(format.format(time)));
        data1.setUpdated(Timestamp.valueOf(format.format(time)));

        accountRepository.save(data1);

        Account data2 = new Account();

        data2.setId("yhs@imrbiz.co.kr");
        data2.setService("gmail");
        data2.setPassword("yhs784512");
        data2.setPort(465);
        data2.setInserted(Timestamp.valueOf(format.format(time)));
        data2.setUpdated(Timestamp.valueOf(format.format(time)));

        accountRepository.save(data2);

        Account data3 = new Account();

        data3.setId("test@test.com");
        data3.setService("gmail");
        data3.setPassword("1234");
        data3.setPort(465);
        data3.setInserted(Timestamp.valueOf(format.format(time)));
        data3.setUpdated(Timestamp.valueOf(format.format(time)));

        accountRepository.save(data3);
    }

    // service type data list save
    public void createServiceList() {
        ServiceList[] data = {
                new ServiceList("10000","gmail",null,100),
                new ServiceList("10001","hotmail","smtp-mail.outlook.com",20)
        };

        List<ServiceList> serviceLists  = Arrays.asList(data);
        serviceListRepository.saveAll(serviceLists);
    }

    // template type data list save
    public void createTemplateTypeList() {
        TemplateTypeList[] data = {
                new TemplateTypeList("10000", "report"),
                new TemplateTypeList("10001", "system")
        };

        List<TemplateTypeList> templateTypeLists = Arrays.asList(data);
        templateTypeListRepository.saveAll(templateTypeLists);
    }

    // send mail limit and usage amount initialized data save
    // cron = "초 분 시 일 월 요"
    @Scheduled(cron = "0 0 0 1/1 * ? ")
    public void TTLScheduler() {

        if(accountRepository ==null){
            LOG.info("it's null");
        }

        long seqcount = accountRepository.count();

        while (seqcount != 0) {
            Account UI = accountRepository.findBySeq(seqcount);
            UI.setLimit(100);
            UI.setUsage(0);
            accountRepository.save(UI);
            seqcount -= 1;
        }

        LOG.info("hello world~");
    }    
}