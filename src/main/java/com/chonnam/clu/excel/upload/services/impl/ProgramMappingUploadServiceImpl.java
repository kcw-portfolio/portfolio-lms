package com.chonnam.clu.excel.upload.services.impl;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.apache.poi.openxml4j.opc.OPCPackage;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.chonnam.clu.excel.upload.dto.ProgramMappingUploadDto;
import com.chonnam.clu.excel.upload.models.ProgramMappingUpload;
import com.chonnam.clu.excel.upload.models.ProgramMappingUploadLog;
import com.chonnam.clu.excel.upload.repositories.ProgramMappingUploadLogRepository;
import com.chonnam.clu.excel.upload.repositories.ProgramMappingUploadRepository;
import com.chonnam.clu.excel.upload.services.ProgramMappingUploadService;
import com.chonnam.clu.program.models.CommonCode;
import com.chonnam.clu.program.repositories.CommonCodeRepository;
import com.chonnam.clu.utils.SearchParam;
import com.chonnam.clu.utils.UpdateUtil;


@Service
public class ProgramMappingUploadServiceImpl implements ProgramMappingUploadService {
	
	private final Logger LOG = LogManager.getLogger(ProgramMappingUploadServiceImpl.class);

	@Autowired
	private ProgramMappingUploadRepository programMappingUploadRepository;
	
	@Autowired
	private ProgramMappingUploadLogRepository programMappingUploadLogRepository;
	
	@Autowired
	private CommonCodeRepository commonCodeRepository;

	@Override
	public <T> T findAll(SearchParam searchParam, Map<String, String> parameters) {
		T t = programMappingUploadRepository.findAll(searchParam, parameters);
		return t;
	}

	@Override
	public ProgramMappingUploadDto getOneBySeq(Long seq) {
		ProgramMappingUpload programMappingUpload =  programMappingUploadRepository.getOne(seq);
		ProgramMappingUploadDto dto = null;
		
		if (programMappingUpload != null) {
			dto = new ProgramMappingUploadDto(programMappingUpload.getSeq(), programMappingUpload.getOldUniversitySeq(),
					programMappingUpload.getOldUniversityCode(), programMappingUpload.getOldUniversityName(),
					programMappingUpload.getOldCourseSeq(), programMappingUpload.getOldCourseCode(),
					programMappingUpload.getOldCourseName(), programMappingUpload.getOldYearMonth(),
					programMappingUpload.getOldNum(), programMappingUpload.getOldPeriod(),
					programMappingUpload.getOldProgramCode(), programMappingUpload.getOldProgramCodePeriod(),
					programMappingUpload.getOldProgramName(), programMappingUpload.getNewProgramName(),
					programMappingUpload.getNewUniversitySeq(), programMappingUpload.getNewUniversityCode(),
					programMappingUpload.getNewUniversityName(), programMappingUpload.getNewCourseSeq(),
					programMappingUpload.getNewCourseCode(), programMappingUpload.getNewCourseName(),
					programMappingUpload.getNewTopProgramSeq(), programMappingUpload.getNewTopProgramCode(),
					programMappingUpload.getNewTopProgramName(), programMappingUpload.getNewBottomProgramSeq(),
					programMappingUpload.getNewBottomProgramCode(), programMappingUpload.getNewBottomProgramName(),
					programMappingUpload.getNewYearMonth(), programMappingUpload.getNewYearMonthDate(),
					programMappingUpload.getNewProgramSeq(), programMappingUpload.getNewNum(),
					programMappingUpload.getNewProgramCode());
		}

		return dto;
	}


	@Override
	public ProgramMappingUploadDto insert(ProgramMappingUpload programMappingUpload) {
		programMappingUpload = programMappingUploadRepository.save(programMappingUpload);
		programMappingUploadRepository.refresh(programMappingUpload);
		ProgramMappingUploadDto dto = new ProgramMappingUploadDto(programMappingUpload.getSeq(),
				programMappingUpload.getOldUniversitySeq(), programMappingUpload.getOldUniversityCode(),
				programMappingUpload.getOldUniversityName(), programMappingUpload.getOldCourseSeq(),
				programMappingUpload.getOldCourseCode(), programMappingUpload.getOldCourseName(),
				programMappingUpload.getOldYearMonth(), programMappingUpload.getOldNum(), programMappingUpload.getOldPeriod(),
				programMappingUpload.getOldProgramCode(), programMappingUpload.getOldProgramCodePeriod(),
				programMappingUpload.getOldProgramName(), programMappingUpload.getNewProgramName(),
				programMappingUpload.getNewUniversitySeq(), programMappingUpload.getNewUniversityCode(),
				programMappingUpload.getNewUniversityName(), programMappingUpload.getNewCourseSeq(),
				programMappingUpload.getNewCourseCode(), programMappingUpload.getNewCourseName(),
				programMappingUpload.getNewTopProgramSeq(), programMappingUpload.getNewTopProgramCode(),
				programMappingUpload.getNewTopProgramName(), programMappingUpload.getNewBottomProgramSeq(),
				programMappingUpload.getNewBottomProgramCode(), programMappingUpload.getNewBottomProgramName(),
				programMappingUpload.getNewYearMonth(), programMappingUpload.getNewYearMonthDate(),
				programMappingUpload.getNewProgramSeq(), programMappingUpload.getNewNum(), programMappingUpload.getNewProgramCode());
		return dto;
	}

	
	@Override
	public ProgramMappingUploadDto update(ProgramMappingUpload programMappingUpload) {
		UpdateUtil updateUtil = new UpdateUtil();
		// dynamic update start
		ProgramMappingUpload existing = programMappingUploadRepository.getOne(programMappingUpload.getSeq());
		updateUtil.copyNonNullProperties(programMappingUpload, existing);
		// dynamic update end
		programMappingUpload =  programMappingUploadRepository.save(existing);
		programMappingUploadRepository.refresh(programMappingUpload);
		ProgramMappingUploadDto dto = new ProgramMappingUploadDto(programMappingUpload.getSeq(),
				programMappingUpload.getOldUniversitySeq(), programMappingUpload.getOldUniversityCode(),
				programMappingUpload.getOldUniversityName(), programMappingUpload.getOldCourseSeq(),
				programMappingUpload.getOldCourseCode(), programMappingUpload.getOldCourseName(),
				programMappingUpload.getOldYearMonth(), programMappingUpload.getOldNum(), programMappingUpload.getOldPeriod(),
				programMappingUpload.getOldProgramCode(), programMappingUpload.getOldProgramCodePeriod(),
				programMappingUpload.getOldProgramName(), programMappingUpload.getNewProgramName(),
				programMappingUpload.getNewUniversitySeq(), programMappingUpload.getNewUniversityCode(),
				programMappingUpload.getNewUniversityName(), programMappingUpload.getNewCourseSeq(),
				programMappingUpload.getNewCourseCode(), programMappingUpload.getNewCourseName(),
				programMappingUpload.getNewTopProgramSeq(), programMappingUpload.getNewTopProgramCode(),
				programMappingUpload.getNewTopProgramName(), programMappingUpload.getNewBottomProgramSeq(),
				programMappingUpload.getNewBottomProgramCode(), programMappingUpload.getNewBottomProgramName(),
				programMappingUpload.getNewYearMonth(), programMappingUpload.getNewYearMonthDate(),
				programMappingUpload.getNewProgramSeq(), programMappingUpload.getNewNum(), programMappingUpload.getNewProgramCode());
		return dto;
	}

	
	@Override
	public void delete(List<Long> seqList) {
		programMappingUploadRepository.delete(seqList);
	}

	@Override
	public ResponseEntity<?> uploadExcelFile(MultipartFile excelFile) {
		List<ProgramMappingUploadDto> list = new ArrayList<ProgramMappingUploadDto>();
		String rtnMessage = null;
		Integer normalCount = 0;			//정상 등록 건수
    	Integer abnormalCount = 0;			//비정상 처리 건수
        try {
            OPCPackage opcPackage = OPCPackage.open(excelFile.getInputStream());
            XSSFWorkbook workbook = new XSSFWorkbook(opcPackage);
            
            // 첫번째 시트 불러오기
            XSSFSheet sheet = workbook.getSheetAt(0);
            
            
            //이전 로그 데이터 사용여부(0:사용안함) 처리
            programMappingUploadLogRepository.updateAll();
            for(int i=1; i<sheet.getLastRowNum()+1; i++) {

            	ProgramMappingUpload programMappingUpload = null;
            	ProgramMappingUploadLog programMappingUploadLog = null;
            	ProgramMappingUploadDto dto = null;
            	String message = null;
            	XSSFRow row = null;
            	XSSFCell cell = null;
            	
            	String newProgramCode = null;
            	try {
            		programMappingUpload = new ProgramMappingUpload();
            		programMappingUploadLog = new ProgramMappingUploadLog();
	                row = sheet.getRow(i);
	                
	                // 행이 존재하기 않으면 패스
	                if(null == row) {
	                    continue;
	                }                
	                 
	                
	                //0-seq
	                /*
	                cell = row.getCell(0);
	                if(cell != null) {
	                	programMappingUpload.setSeq((long) cell.getNumericCellValue());
	                	programMappingUploadLog.setProgramMappingUploadSeq(programMappingUpload.getSeq());	                	
	                }
	                */
	                
	                //11-구-접수번호-기간코드없음 - 값
	                cell = row.getCell(11);
	                if(cell != null) {
	                	programMappingUpload.setOldProgramCode(cell.getStringCellValue());
	                	programMappingUploadLog.setOldProgramCode(programMappingUpload.getOldProgramCode());
	                }
	                
	                //12-신-접수번호-값
	                cell = row.getCell(12);
	                if(cell != null) {
	                	programMappingUpload.setNewProgramCode(cell.getStringCellValue());
	                	programMappingUploadLog.setNewProgramCode(programMappingUpload.getNewProgramCode());
	                }
	                    
	                                
	                //13-구-접수번호-기간코드포함
	                cell = row.getCell(13);
	                if(cell != null) {
	                	programMappingUpload.setOldProgramCodePeriod(cell.getStringCellValue());
	                	programMappingUploadLog.setOldProgramCodePeriod(programMappingUpload.getOldProgramCodePeriod());
	                }
	                       
	                
	                //1-구-대학교 코드
	                cell = row.getCell(1);
	                if(cell != null) {
	                	programMappingUpload.setOldUniversityCode(cell.getStringCellValue());    
	                	programMappingUploadLog.setOldUniversityCode(programMappingUpload.getOldUniversityCode());
	                }
	                
	                //2-구-대학교명
	                cell = row.getCell(2);
	                if(cell != null) {
	                	programMappingUpload.setOldUniversityName(cell.getStringCellValue());
	                	programMappingUploadLog.setOldUniversityName(programMappingUpload.getOldUniversityName());
	                }
	                
	                //3-구-대학교Seq
	                cell = row.getCell(3);
	                if(cell != null) {
	                	programMappingUpload.setOldUniversitySeq((long) cell.getNumericCellValue());
	                	programMappingUploadLog.setOldUniversitySeq(programMappingUpload.getOldUniversitySeq());
	                }
	                
	                //4-구-트랙코드
	                cell = row.getCell(4);
	                if(cell != null) {
	                	programMappingUpload.setOldCourseCode(cell.getStringCellValue()); 
	                	programMappingUploadLog.setOldCourseCode(programMappingUpload.getOldCourseCode());
	                }
	                
	                //5-구-트랙명
	                cell = row.getCell(5);
	                if(cell != null) {
	                	programMappingUpload.setOldCourseName(cell.getStringCellValue()); 
	                	programMappingUploadLog.setOldCourseName(programMappingUpload.getOldCourseName());
	                }
	                
	                //6-구-트랙Seq
	                cell = row.getCell(6);
	                if(cell != null) {
	                		
	                	if(cell.getCellType() == CellType.STRING) {
	                		programMappingUpload.setOldCourseSeq(cell.getStringCellValue());
	                	} else if(cell.getCellType() == CellType.NUMERIC) {	 
	                		programMappingUpload.setOldCourseSeq(String.valueOf(cell.getNumericCellValue()));	                		
	                	} else if(cell.getCellType() == CellType.FORMULA) {
	                		cell.setCellType(CellType.STRING);
	                		programMappingUpload.setOldCourseSeq(cell.getStringCellValue());
	                	}	                	
	                	programMappingUploadLog.setOldCourseSeq(programMappingUpload.getOldCourseSeq());	                	
	                }
	                
	                //7-구-년월
	                cell = row.getCell(7);
	                if(cell != null) {
	                	programMappingUpload.setOldYearMonth(String.valueOf(cell.getNumericCellValue()));
	                	programMappingUploadLog.setOldYearMonth(programMappingUpload.getOldYearMonth());
	                }
	                
	                //8-구-순서
	                cell = row.getCell(8);
	                if(cell != null) {
	                	programMappingUpload.setOldNum(cell.getStringCellValue());
	                	programMappingUploadLog.setOldNum(programMappingUpload.getOldNum());
	                }
	                
	                //9-구-기간
	                cell = row.getCell(9);
	                if(cell != null) {
	                	programMappingUpload.setOldPeriod(String.valueOf(cell.getNumericCellValue()));
	                	programMappingUploadLog.setOldPeriod(programMappingUpload.getOldPeriod());
	                }
	                
	                         
	                //14-구-프로그램명
	                cell = row.getCell(14);
	                if(cell != null) {
	                	programMappingUpload.setOldProgramName(cell.getStringCellValue());
	                	programMappingUploadLog.setOldProgramName(programMappingUpload.getOldProgramName());
	                }
	                
	                //15-신-프로그램명
	                cell = row.getCell(15);
	                if(cell != null) {
	                	programMappingUpload.setNewProgramName(cell.getStringCellValue());
	                	programMappingUploadLog.setNewProgramName(programMappingUpload.getNewProgramName());
	                }
	                
	                //16-신-대학교 코드
	                cell = row.getCell(16);
	                if(cell != null) {
	                	programMappingUpload.setNewUniversityCode(cell.getStringCellValue());    
	                	programMappingUploadLog.setNewUniversityCode(programMappingUpload.getNewUniversityCode());
	                }
	                
	                //17-신-대학교명
	                cell = row.getCell(17);
	                if(cell != null) {
	                	programMappingUpload.setNewUniversityName(cell.getStringCellValue());
	                	programMappingUploadLog.setNewUniversityName(programMappingUpload.getNewUniversityName());
	                }
	                
	                //18-신-대학교Seq
	                cell = row.getCell(18);
	                if(cell != null) {
	                	programMappingUpload.setNewUniversitySeq((long) cell.getNumericCellValue());
	                	programMappingUploadLog.setNewUniversitySeq(programMappingUpload.getNewUniversitySeq());
	                }
	                
	                //19-신-트랙코드
	                cell = row.getCell(19);
	                if(cell != null) {
	                	programMappingUpload.setNewCourseCode(cell.getStringCellValue()); 
	                	programMappingUploadLog.setNewCourseCode(programMappingUpload.getNewCourseCode());
	                }
	                
	                //20-신-트랙명
	                cell = row.getCell(20);
	                if(cell != null) {
	                	programMappingUpload.setNewCourseName(cell.getStringCellValue()); 
	                	programMappingUploadLog.setNewCourseName(programMappingUpload.getNewCourseName());
	                }
	                
	                //21-신-트랙Seq
	                cell = row.getCell(21);
	                if(cell != null) {
	                	
	                	if(cell.getCellType() == CellType.NUMERIC) {	 
	                		programMappingUpload.setNewCourseSeq(String.valueOf(cell.getNumericCellValue()));	                		
	                	} else if(cell.getCellType() == CellType.STRING) {
	                		programMappingUpload.setNewCourseSeq(cell.getStringCellValue());
	                	} else if(cell.getCellType() == CellType.FORMULA) {
	                		cell.setCellType(CellType.STRING);
	                		programMappingUpload.setNewCourseSeq(cell.getStringCellValue());
	                	}
	                	
	                	programMappingUploadLog.setNewCourseSeq(programMappingUpload.getNewCourseSeq());
	                }
	                
	                //22-신-프로그램상코드
	                String newTopProgramCode = "";
	                Long newTopProgramSeq = null;
	                cell = row.getCell(22);
	                if(cell != null) {
	                	//프로그램 상 코드
	                	newTopProgramCode = cell.getStringCellValue();
	                	programMappingUpload.setNewTopProgramCode(newTopProgramCode);
	                	programMappingUploadLog.setNewTopProgramCode(programMappingUpload.getNewTopProgramCode());
	                	
	                	CommonCode commonCodeTopProgram = commonCodeRepository.findByProgramTopId(newTopProgramCode);	                
		                if(commonCodeTopProgram != null) {
		                	//프로그램 상 이름
		                	programMappingUpload.setNewTopProgramName(commonCodeTopProgram.getName());
		                	programMappingUploadLog.setNewTopProgramName(programMappingUpload.getNewTopProgramName());
		                	
		                	//프로그램 상 Seq
		                	newTopProgramSeq=commonCodeTopProgram.getSeq();
		                	programMappingUpload.setNewTopProgramSeq(newTopProgramSeq);
		                	programMappingUploadLog.setNewTopProgramSeq(programMappingUpload.getNewTopProgramSeq());
		                }
	                }
	                
	                //25-신-프로그램하코드
	                cell = row.getCell(25);
	                String newBottomProgramCode = "";	                
	                if(cell != null) {
	                	String classCode ="1";			//프로그램
	                	String middleCode ="p003";		//프로그램 하 코드
	                	//프로그램 하 코드
	                	newBottomProgramCode = String.valueOf((long)cell.getNumericCellValue());
	                	programMappingUpload.setNewBottomProgramCode(newBottomProgramCode);
	                	programMappingUploadLog.setNewBottomProgramCode(programMappingUpload.getNewBottomProgramCode());
	                	
	                	CommonCode commonCodeBottomProgram = commonCodeRepository.findByProgramParentSeqAndId(classCode, middleCode, newTopProgramSeq,newBottomProgramCode );	                
		                if(commonCodeBottomProgram != null) {
		                	//프로그램 하 이름
		                	programMappingUpload.setNewBottomProgramName(commonCodeBottomProgram.getName());
		                	programMappingUploadLog.setNewBottomProgramName(programMappingUpload.getNewBottomProgramName());
		                	
		                	//프로그램 하 Seq
		                	programMappingUpload.setNewBottomProgramSeq(commonCodeBottomProgram.getSeq());
		                	programMappingUploadLog.setNewBottomProgramSeq(programMappingUpload.getNewBottomProgramSeq());
		                }      
	                	 
	                }
	                
	                //28-신-년월일_원본
	                cell = row.getCell(28);
	                if(cell != null) {
	                	programMappingUpload.setNewYearMonth(String.valueOf(cell.getNumericCellValue()));
	                	programMappingUploadLog.setNewYearMonth(programMappingUpload.getNewYearMonth());
	                }
	                
	                //29-신-년월일_수정
	                cell = row.getCell(29);
	                if(cell != null) {
	                	programMappingUpload.setNewYearMonthDate(cell.getStringCellValue());
	                	programMappingUploadLog.setNewYearMonthDate(programMappingUpload.getNewYearMonthDate());
	                }
	                
	                //30-신-접수순서
	                cell = row.getCell(30);
	                if(cell != null) {
	                	programMappingUpload.setNewNum((long) cell.getNumericCellValue());
	                	programMappingUploadLog.setNewNum(programMappingUpload.getNewNum());
	                }
	                
	                //31-신-프로그램 코드
	                cell = row.getCell(31);
	                if(cell != null) {	
	                	newProgramCode = cell.getStringCellValue();
	                	if(newProgramCode == null || "".equals(newProgramCode)) {
	                		Integer errorCode =101;
	                		message="programmapping excel upload error newProgramCode is null row(" + i +")" + " col(31) ";//  + e.getMessage();
	                		
	                		programMappingUploadLog.setErrorCode(errorCode);            			
	                		programMappingUploadLog.setErrorMessage(message);
	                		LOG.error(message);
	                		
	                		programMappingUploadLogRepository.save(programMappingUploadLog);
	                		programMappingUploadLogRepository.refresh(programMappingUploadLog);
	                		abnormalCount++;
	                		continue;
	                	 
	                	} else {
	                		
	                		//동일 신 프로그램 코드 체크	                		
	                		if(programMappingUploadRepository.findByNewProgramCode(newProgramCode) != null){	   
	                			Integer errorCode =102;
	                			message="programmapping excel upload error newProgramCode is duplicated row(" + i +")" + " col(31) ";//  + e.getMessage();
	                			
	                			programMappingUploadLog.setErrorCode(errorCode);            			
	                			programMappingUploadLog.setErrorMessage(message);
	                			LOG.error(message);	                			
	                			programMappingUploadLogRepository.save(programMappingUploadLog);
	                			programMappingUploadLogRepository.refresh(programMappingUploadLog);
	                			abnormalCount++;
	                			continue;
	                		}

	                	}
	                	//동일 신 프로그램 코드 존재 여부 체크 
	                	programMappingUpload.setNewProgramCode(cell.getStringCellValue());
	                	programMappingUploadLog.setNewProgramCode(programMappingUpload.getNewProgramCode());
	                }
	                
	                programMappingUpload = programMappingUploadRepository.save(programMappingUpload);
	        		programMappingUploadRepository.refresh(programMappingUpload);
	        		normalCount++;
	        		
					dto = new ProgramMappingUploadDto(programMappingUpload.getSeq(),
							programMappingUpload.getOldUniversitySeq(), programMappingUpload.getOldUniversityCode(),
							programMappingUpload.getOldUniversityName(), programMappingUpload.getOldCourseSeq(),
							programMappingUpload.getOldCourseCode(), programMappingUpload.getOldCourseName(),
							programMappingUpload.getOldYearMonth(), programMappingUpload.getOldNum(), programMappingUpload.getOldPeriod(),
							programMappingUpload.getOldProgramCode(), programMappingUpload.getOldProgramCodePeriod(),
							programMappingUpload.getOldProgramName(), programMappingUpload.getNewProgramName(),
							programMappingUpload.getNewUniversitySeq(), programMappingUpload.getNewUniversityCode(),
							programMappingUpload.getNewUniversityName(), programMappingUpload.getNewCourseSeq(),
							programMappingUpload.getNewCourseCode(), programMappingUpload.getNewCourseName(),
							programMappingUpload.getNewTopProgramSeq(), programMappingUpload.getNewTopProgramCode(),
							programMappingUpload.getNewTopProgramName(), programMappingUpload.getNewBottomProgramSeq(),
							programMappingUpload.getNewBottomProgramCode(), programMappingUpload.getNewBottomProgramName(),
							programMappingUpload.getNewYearMonth(), programMappingUpload.getNewYearMonthDate(),
							programMappingUpload.getNewProgramSeq(), programMappingUpload.getNewNum(), programMappingUpload.getNewProgramCode());
					list.add(dto);
				
            	} catch (Exception e) {
            		LOG.debug("getProgramMappingSeq : " + programMappingUploadLog.getProgramMappingUploadSeq());
            		Integer errorCode =999;
            		
            		if(e.getMessage()!=null) {            			
            			switch (e.getMessage()) {
            			case "Cannot get a NUMERIC value from a STRING cell":
            				errorCode =103;
            				break;
            				
            			case "Cannot get a STRING value from a NUMERIC cell":
            				errorCode =104;
            				break;
            				
            			default:
            				errorCode =999;
            				break;
            			}
            		}
            		message="programmapping excel upload error row(" + i +")" + " col(" + cell != null && cell.getColumnIndex() < 0 ? "" : cell.getColumnIndex() +") ";//  + e.getMessage();
            		
            		programMappingUploadLog.setErrorCode(errorCode);            			
            		programMappingUploadLog.setErrorMessage(message);
            		programMappingUploadLogRepository.save(programMappingUploadLog);
            	    e.printStackTrace();
                    LOG.error(message);
                    abnormalCount++;
				}
                
            }
        } catch (Exception e) {
            e.printStackTrace();
            LOG.error("programmapping excel upload error : " + e.getMessage());
        }
        LOG.info("programmapping excel upload end <<<<<<<<<<<<<<<<<<<<< ");
        //return list;
        rtnMessage = "정상 등록 건  : " + normalCount + ", 비정상 등록 건 : " + abnormalCount;
        return ResponseEntity.ok().contentType(MediaType.APPLICATION_JSON)
				.body(rtnMessage);        
	}

	@Override
	public ProgramMappingUploadDto findByNewProgramCode(String newProgramCode) {
		ProgramMappingUpload programMappingUpload =  programMappingUploadRepository.findByNewProgramCode(newProgramCode);
		ProgramMappingUploadDto dto = null;
		
		if(programMappingUpload!=null) {			
			dto = new ProgramMappingUploadDto(programMappingUpload.getSeq(),
					programMappingUpload.getOldUniversitySeq(), programMappingUpload.getOldUniversityCode(),
					programMappingUpload.getOldUniversityName(), programMappingUpload.getOldCourseSeq(),
					programMappingUpload.getOldCourseCode(), programMappingUpload.getOldCourseName(),
					programMappingUpload.getOldYearMonth(), programMappingUpload.getOldNum(), programMappingUpload.getOldPeriod(),
					programMappingUpload.getOldProgramCode(), programMappingUpload.getOldProgramCodePeriod(),
					programMappingUpload.getOldProgramName(), programMappingUpload.getNewProgramName(),
					programMappingUpload.getNewUniversitySeq(), programMappingUpload.getNewUniversityCode(),
					programMappingUpload.getNewUniversityName(), programMappingUpload.getNewCourseSeq(),
					programMappingUpload.getNewCourseCode(), programMappingUpload.getNewCourseName(),
					programMappingUpload.getNewTopProgramSeq(), programMappingUpload.getNewTopProgramCode(),
					programMappingUpload.getNewTopProgramName(), programMappingUpload.getNewBottomProgramSeq(),
					programMappingUpload.getNewBottomProgramCode(), programMappingUpload.getNewBottomProgramName(),
					programMappingUpload.getNewYearMonth(), programMappingUpload.getNewYearMonthDate(),
					programMappingUpload.getNewProgramSeq(), programMappingUpload.getNewNum(), programMappingUpload.getNewProgramCode());
		}
		
		return dto;
	}

}
