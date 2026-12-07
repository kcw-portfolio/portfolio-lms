package com.chonnam.clu.satisfaction.services.impl;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.codehaus.jettison.json.JSONArray;
import org.codehaus.jettison.json.JSONException;
import org.codehaus.jettison.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chonnam.clu.program.dto.ProgramDto;
import com.chonnam.clu.program.models.Program;
import com.chonnam.clu.program.models.ProgramApply;
import com.chonnam.clu.program.repositories.ProgramApplyRepository;
import com.chonnam.clu.program.repositories.ProgramRepository;
import com.chonnam.clu.program.repositories.Impl.ProgramRepositoryImpl;
import com.chonnam.clu.satisfaction.dto.SatisfactionStatisticsDetail;
import com.chonnam.clu.satisfaction.dto.SatisfactionStatisticsDto;
import com.chonnam.clu.satisfaction.dto.SatisfactionStatisticsStudentDetail;
import com.chonnam.clu.satisfaction.models.Satisfaction;
import com.chonnam.clu.satisfaction.models.SatisfactionDetail;
import com.chonnam.clu.satisfaction.models.SatisfactionTemplateDetail;
import com.chonnam.clu.satisfaction.repositories.SatisfactionDetailRepository;
import com.chonnam.clu.satisfaction.repositories.SatisfactionRepository;
import com.chonnam.clu.satisfaction.services.SatisfactionService;
import com.chonnam.clu.utils.JsonUtil;
import com.chonnam.clu.utils.ResultDataOriginTable;
import com.chonnam.clu.utils.SatisfactionUtils;
import com.chonnam.clu.utils.SearchParam;
import com.chonnam.clu.utils.UpdateUtil;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

@Service
public class SatisfactionServiceImpl implements SatisfactionService {

    @Autowired
    SatisfactionRepository satisfactionRepository;
    @Autowired
    ProgramApplyRepository programApplyRepository;
    
    @Autowired
    ProgramRepository programRepository;
    
    @Autowired
    ProgramRepositoryImpl programRepositoryImpl;
    
    @Autowired
    SatisfactionDetailRepository satisfactionDetailRepository;
    ObjectMapper mapper = new ObjectMapper();
    UpdateUtil updateUtil = new UpdateUtil();


	private final Logger LOG = LogManager.getLogger(SatisfactionServiceImpl.class);
	
    @Override
    public <T> T findAll(Map<String, String> parameters) {
        return (T) satisfactionRepository.findAllWithSearchParam(parameters, Satisfaction.class);
    }

    @Override
    public Satisfaction save(Satisfaction satisfaction) {
        Satisfaction findSatisfaction = null;
        List<SatisfactionDetail> temp = satisfaction.getSatisfactionDetails();
        if (satisfaction.getSeq() != null) {
            findSatisfaction = satisfactionRepository.findBySeq(satisfaction.getSeq());

            // 업데이트 불필요 항목 null 처리
            satisfaction.setTitle(null);
            satisfaction.setSubTitle(null);
            satisfaction.setSatisfactionTitle(null);
            satisfaction.setRegretTitle(null);
            satisfaction.setSatisfactionDetails(null);
            updateUtil.copyNonNullProperties(satisfaction, findSatisfaction);
            Long seq = satisfactionRepository.save(findSatisfaction).getSeq();
            satisfactionDetailRepository.saveAll(getSaveSatisfactionDetails(temp));
            return findSatisfaction;
        }
        return null;
    }

    @Override
    public Satisfaction findOneByProgramApplySeq(Long seq) {
        Satisfaction satisfaction = null;
        List<Satisfaction> satisfactionList = satisfactionRepository.findByProgramApplySeq(seq);
        if (satisfactionList.size() > 0) {
            satisfaction = satisfactionList.get(0);
        } else {
            try {
                ProgramApply programApply = programApplyRepository.findBySeq(seq);
                satisfaction = jsonToSatisfaction(programApply);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return satisfaction;
    }
    
    @Override
    public List<Satisfaction> findListByStudentSeq(Long studentSeq) {
    	return satisfactionRepository.findListByStudentSeq(studentSeq);
        /*
        List<Satisfaction> rtnSatisfactionList = new ArrayList<Satisfaction>();
        try {
        	for (Satisfaction satisfaction2 : satisfactionList) {
        		ProgramApply programApply = programApplyRepository.findBySeq(satisfaction2.getProgramApply().getSeq());
        		rtnSatisfactionList = satisfactionRepository.findByProgramApplySeq(programApply.getSeq());
    		}
            
        } catch (Exception e) {
            e.printStackTrace();
        }
        return rtnSatisfactionList;
        */
    }
    
    @Override
    public List<Satisfaction> findListByProgramSeq(Long programSeq) {
    	return satisfactionRepository.findListByProgramSeq(programSeq);
        
    }
    
    @Override
    public Satisfaction findListByProgramSeqAndStudentSeq(Long programSeq, Long studentSeq) {
        return satisfactionRepository.findListByProgramSeqAndStudentSeq(programSeq, studentSeq);
    }
   
   
    //만족도 통계 목록 프로그램 전체 조회
    @Override
    public <T> T  findStatistics(SearchParam searchParam, Map<String, String> parameters) {
    	List<SatisfactionStatisticsDto> list = new ArrayList<SatisfactionStatisticsDto>();
        //프로그램 검색 조건 처리       
        List<ProgramDto> programDtoList = null;
        ResultDataOriginTable rdt = null;
        T t = null;
        if(searchParam.getLimit() != null) {
        	rdt= (ResultDataOriginTable) programRepositoryImpl.findAll(searchParam, parameters);
        	programDtoList = (List<ProgramDto>) rdt.getData();
        } else {        	
        	programDtoList= (List<ProgramDto>) programRepositoryImpl.findAll(searchParam, parameters);
        }
        
		for (ProgramDto programDto : programDtoList) {
			List<SatisfactionStatisticsDetail> satisfactionStatisticsDetailList = new ArrayList<SatisfactionStatisticsDetail>();
			List<SatisfactionStatisticsStudentDetail> satisfactionStatisticsStudentDetailList = new ArrayList<SatisfactionStatisticsStudentDetail>();
			//프로그램별 문항별 점수 통계 시작---------------------------
			List<Object[]> findStatisticsObjectList = null;
			findStatisticsObjectList = satisfactionRepository
					.findStatisticsDetailByProgramSeq(programDto.getSeq());
			SatisfactionStatisticsDetail satisfactionStatisticsDetail = null;
			for (Object[] objects : findStatisticsObjectList) {
				satisfactionStatisticsDetail = new SatisfactionStatisticsDetail(
						objects[0].toString(),
						Long.parseLong(objects[1].toString()),						
						Integer.parseInt(objects[2].toString()),
						objects[3].toString(),
						Integer.parseInt(objects[4].toString()),
						Integer.parseInt(objects[5].toString()),
						Integer.parseInt(objects[6].toString()),						
						Integer.parseInt(objects[7].toString()),
						Integer.parseInt(objects[8].toString()),						
						Integer.parseInt(objects[9].toString()),
						Integer.parseInt(objects[10].toString()),						
						Integer.parseInt(objects[11].toString()),
						Integer.parseInt(objects[12].toString()),						
						Integer.parseInt(objects[13].toString()),
						Integer.parseInt(objects[14].toString()),
						Double.parseDouble(objects[15].toString()));
				
				satisfactionStatisticsDetailList.add(satisfactionStatisticsDetail);
			}
			//프로그램별 문항별 점수 통계 종료---------------------------
			
			//프로그램별 각학생별 평균점수 시작---------------------------
			List<Object[]> findStatisticsStudnetObjectList = null;
			findStatisticsStudnetObjectList = satisfactionRepository
					.findStatisticsStudentDetailByProgramSeq(programDto.getSeq(), null);
			
			for (Object[] objects : findStatisticsStudnetObjectList) {
				SatisfactionStatisticsStudentDetail satisfactionStatisticsStudentDetail = null;
				try {					
					satisfactionStatisticsStudentDetail = new SatisfactionStatisticsStudentDetail(
							objects[0].toString(),
							Long.parseLong(objects[1].toString()),						
							Long.parseLong(objects[2].toString()),
							objects[3].toString(),
							objects[4].toString(),
							objects[5] == null ? ""  : objects[5].toString().substring(0, 10),
							Integer.parseInt(objects[6].toString()),
							Integer.parseInt(objects[7].toString()),
							Double.parseDouble(objects[8].toString()));
					
					satisfactionStatisticsStudentDetailList.add(satisfactionStatisticsStudentDetail);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
			//프로그램별 각학생별 평균점수 종료---------------------------
			
			SatisfactionStatisticsDto dto = new SatisfactionStatisticsDto(programDto.getAnnual().getSeq(),
					programDto.getAnnual().getName(), programDto.getUniversity().getSeq(),
					programDto.getUniversity().getId(), programDto.getUniversity().getName(),
					programDto.getCourse().getSeq(), programDto.getCourse().getId(), programDto.getCourse().getName(),
					programDto.getSeq(), programDto.getName(), programDto.getProgramCode(),
					programDto.getProgramStatus(), programDto.getProgramStatusName(), programDto.getMemberCount(),
					programDto.getApplyCount(), programDto.getSatisfactionCount(),
					programDto.getApplyCount() - programDto.getSatisfactionCount(),
					programDto.getSatisfactionTotalPoint(),
					programDto.getSatisfactionCount() <= 0 ? 0
							: (double) (programDto.getSatisfactionTotalPoint() / (programDto.getSatisfactionCount()
									* SatisfactionUtils.getSatisfationListCount(programDto.getTemplateSatisfaction()))),
					programDto.getTemplateSatisfactionStartDate(), programDto.getTemplateSatisfactionEndDate(), 
					programDto.getTemplateSatisfaction(),
					satisfactionStatisticsDetailList, satisfactionStatisticsStudentDetailList);
			list.add(dto);
		}
        
		if (searchParam.getLimit() != null) {
			rdt.setData(list);
			t = (T) rdt;
		} else {
			t = (T) list;
		}
		
        return t;
        
    }    
    
    @Override
    public SatisfactionStatisticsDto  findStatisticsByProgramSeq(Long programSeq) {
    	List<SatisfactionStatisticsDto> list = new ArrayList<SatisfactionStatisticsDto>();
        List<Object[]> findStatisticsList = new ArrayList<>();
        //프로그램 검색 조건 처리
        Program program = programRepository.findBySeq(programSeq);
        SatisfactionStatisticsDto dto = null; 
		if (program != null) {
			List<SatisfactionStatisticsDetail> satisfactionStatisticsDetailList = new ArrayList<SatisfactionStatisticsDetail>();
			List<SatisfactionStatisticsStudentDetail> satisfactionStatisticsStudentDetailList = new ArrayList<SatisfactionStatisticsStudentDetail>();
			//프로그램별 문항별 점수 통계 시작---------------------------
			List<Object[]> findStatisticsObjectList = null;
			findStatisticsObjectList = satisfactionRepository
					.findStatisticsDetailByProgramSeq(programSeq);
			SatisfactionStatisticsDetail satisfactionStatisticsDetail = null;
			for (Object[] objects : findStatisticsObjectList) {
				satisfactionStatisticsDetail = new SatisfactionStatisticsDetail(
						objects[0].toString(),
						Long.parseLong(objects[1].toString()),						
						Integer.parseInt(objects[2].toString()),
						objects[3].toString(),
						Integer.parseInt(objects[4].toString()),
						Integer.parseInt(objects[5].toString()),
						Integer.parseInt(objects[6].toString()),						
						Integer.parseInt(objects[7].toString()),
						Integer.parseInt(objects[8].toString()),						
						Integer.parseInt(objects[9].toString()),
						Integer.parseInt(objects[10].toString()),						
						Integer.parseInt(objects[11].toString()),
						Integer.parseInt(objects[12].toString()),						
						Integer.parseInt(objects[13].toString()),
						Integer.parseInt(objects[14].toString()),
						Double.parseDouble(objects[15].toString()));
				satisfactionStatisticsDetailList.add(satisfactionStatisticsDetail);
			}
			//프로그램별 문항별 점수 통계 종료---------------------------	
				
			//프로그램별 각학생별 평균점수 시작---------------------------
			List<Object[]> findStatisticsStudnetObjectList = null;
			findStatisticsStudnetObjectList = satisfactionRepository
					.findStatisticsStudentDetailByProgramSeq(program.getSeq(), null);
			
			for (Object[] objects : findStatisticsStudnetObjectList) {
				SatisfactionStatisticsStudentDetail satisfactionStatisticsStudentDetail = null;
				try {					
					satisfactionStatisticsStudentDetail = new SatisfactionStatisticsStudentDetail(
							objects[0].toString(),
							Long.parseLong(objects[1].toString()),						
							Long.parseLong(objects[2].toString()),
							objects[3].toString(),
							objects[4].toString(),
							objects[5] == null ? ""  : objects[5].toString().substring(0, 10),						
							Integer.parseInt(objects[6].toString()),
							Integer.parseInt(objects[7].toString()),
							Double.parseDouble(objects[8].toString()));
					
					satisfactionStatisticsStudentDetailList.add(satisfactionStatisticsStudentDetail);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
			//프로그램별 각학생별 평균점수 종료---------------------------
			
			dto = new SatisfactionStatisticsDto(program.getAnnual().getSeq(), program.getAnnual().getName(),
					program.getUniversity().getSeq(), program.getUniversity().getId(),
					program.getUniversity().getName(), program.getCourse().getSeq(), program.getCourse().getId(),
					program.getCourse().getName(), program.getSeq(), program.getName(), program.getProgramCode(),
					program.getProgramStatus(), program.getProgramStatusName(), program.getMemberCount(),
					program.getApplyCount(), program.getSatisfactionCount(),
					program.getApplyCount() - program.getSatisfactionCount(), program.getSatisfactionTotalPoint(),
					program.getSatisfactionCount() <= 0 ? 0
							: (double) (program.getSatisfactionTotalPoint() / (program.getSatisfactionCount()
									* SatisfactionUtils.getSatisfationListCount(program.getTemplateSatisfaction()))),
					program.getTemplateSatisfactionStartDate(), program.getTemplateSatisfactionEndDate(),
					program.getTemplateSatisfaction(), satisfactionStatisticsDetailList, satisfactionStatisticsStudentDetailList);

		}
        
        return dto;
        
    }   

    
    @Override
    public SatisfactionStatisticsStudentDetail  findStatisticsByProgramSeqAndStudentSeq(Long programSeq, Long studentSeq) {
    	List<SatisfactionStatisticsStudentDetail> satisfactionStatisticsStudentDetailList = new ArrayList<SatisfactionStatisticsStudentDetail>();
		//프로그램별 문항별 점수 통계 시작---------------------------
    	List<Object[]> findStatisticsStudnetObjectList = null;
		findStatisticsStudnetObjectList = satisfactionRepository
				.findStatisticsStudentDetailByProgramSeq(programSeq, studentSeq);
		
		SatisfactionStatisticsStudentDetail satisfactionStatisticsStudentDetail = null;
		for (Object[] objects : findStatisticsStudnetObjectList) {
			try {					
				satisfactionStatisticsStudentDetail = new SatisfactionStatisticsStudentDetail(
						objects[0].toString(),
						Long.parseLong(objects[1].toString()),						
						Long.parseLong(objects[2].toString()),
						objects[3].toString(),
						objects[4].toString(),
						objects[5] == null ? ""  : objects[5].toString().substring(0, 10),						
						Integer.parseInt(objects[6].toString()),
						Integer.parseInt(objects[7].toString()),
						Double.parseDouble(objects[8].toString()));
				
				satisfactionStatisticsStudentDetailList.add(satisfactionStatisticsStudentDetail);
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
		
		return satisfactionStatisticsStudentDetail;
    }
    
    private Satisfaction jsonToSatisfaction(ProgramApply programApply) throws JsonProcessingException {
        Satisfaction satisfaction = null;
        String template = programApply.getProgram().getTemplateSatisfaction();
        if (template == null || template.equalsIgnoreCase("")) {
            return null;
        }
        template = template.replace("satisfactionTemplateDetails",
                "satisfactionDetails");
        satisfaction = mapper.readValue(template, Satisfaction.class);
        satisfaction.setProgramApply(programApply);
        satisfaction = satisfactionFirstSave(satisfaction);
        return satisfaction;
    }

    private Satisfaction satisfactionFirstSave(Satisfaction satisfaction) {
        satisfaction.setSeq(null);
        Long seq = satisfactionRepository.save(satisfaction).getSeq();
        satisfactionDetailRepository.saveAll(satisfactionDetailFirstSave(satisfaction, seq));
        return satisfactionRepository.findBySeq(seq);
    }

    private List<SatisfactionDetail> satisfactionDetailFirstSave(Satisfaction satisfaction, Long seq) {
        List<SatisfactionDetail> satisfactionDetails = satisfaction.getSatisfactionDetails();
        List<SatisfactionDetail> findSatisfactionDetails = new ArrayList<>();
        for (int i = 0; i < satisfactionDetails.size(); i++) {
            SatisfactionDetail findSatisfactionDetail = null;
            findSatisfactionDetail = satisfactionDetails.get(i);
            findSatisfactionDetail.setSeq(null);
            findSatisfactionDetail.setSatisfaction(new Satisfaction(seq));
            findSatisfactionDetails.add(findSatisfactionDetail);
        }
        return findSatisfactionDetails;
    }

    private List<SatisfactionDetail> getSaveSatisfactionDetails(List<SatisfactionDetail> satisfactionDetails) {
        List<SatisfactionDetail> findSatisfactionDetails = new ArrayList<>();
        for (int i = 0; i < satisfactionDetails.size(); i++) {
            SatisfactionDetail findSatisfactionDetail = null;
            if (satisfactionDetails.get(i).getSeq() != null) {
                satisfactionDetails.get(i).setContent(null);
                findSatisfactionDetail = satisfactionDetailRepository.findById(satisfactionDetails.get(i).getSeq()).get();
                updateUtil.copyNonNullProperties(satisfactionDetails.get(i), findSatisfactionDetail);
            }
            findSatisfactionDetails.add(findSatisfactionDetail);
        }
        return findSatisfactionDetails;
    }

}
