package com.chonnam.clu.file.repositories.Impl;

import java.lang.annotation.Annotation;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;
import javax.persistence.TypedQuery;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.chonnam.clu.file.models.FileAuditable;
import com.chonnam.clu.file.repositories.FileAuditableCustomRepository;
import com.chonnam.clu.utils.MetaData;
import com.chonnam.clu.utils.Pager;
import com.chonnam.clu.utils.PagerInfo;
import com.chonnam.clu.utils.QueryBuilder;
import com.chonnam.clu.utils.ResultDataOriginTable;
import com.chonnam.clu.utils.SearchParam;

public class FileAuditableRepositoryImpl<T extends FileAuditable> implements FileAuditableCustomRepository<T> {

    private final Logger LOG = LogManager.getLogger(FileAuditableRepositoryImpl.class);

    @PersistenceContext
    private EntityManager em;

    @Override
    public <U> U findAll(SearchParam searchParam, Long boardSeq, Class<T> fileAuditableExtendsClass) {
        U u = null;
        try {
            u = getAll(searchParam, boardSeq, fileAuditableExtendsClass);
        } catch (IllegalAccessException e) {
            e.printStackTrace();
        } catch (InstantiationException e) {
            e.printStackTrace();
        }
        return u;
    }

    public <U> U getAll(SearchParam searchParam, Long boardSeq, Class<T> fileAuditableClass) throws IllegalAccessException, InstantiationException {

        ResultDataOriginTable rdt = new ResultDataOriginTable();
//		Article article = new Article();
        T fileAuditable = fileAuditableClass.newInstance();
        MetaData meta = new MetaData();
        Long total = null;

        U u = null;

        List<Pager> columns = new ArrayList<Pager>();
        Field[] fields = fileAuditable.getClass().getDeclaredFields();
        for(Field field : fields) {
            Annotation[] annotations = field.getAnnotations();
            for (Annotation annotation : annotations) {
                if(annotation.annotationType().equals(PagerInfo.class)) {
                    Pager pager = new Pager(((PagerInfo)annotation).name(), ((PagerInfo)annotation).type(), ((PagerInfo)annotation).searchable(), ((PagerInfo)annotation).orderable());
                    columns.add(pager);
                }
            }
        }
        List<T> list = new ArrayList<>();
        String defaultOrderStr = null;

        try {
            Map<String, Object> andMap = new HashMap<String, Object>();
            Map<String, Object> orMap = new HashMap<String, Object>();
            defaultOrderStr = null;
            LOG.info(" fileAuditableClass.getSimpleName() : " + fileAuditableClass.getSimpleName() );
            LOG.info(" fileAuditableClass.getName() : " + fileAuditableClass.getName() );
            
            switch (fileAuditableClass.getSimpleName()) {
			case "NoticeFile":
				
				andMap.put("notice.seq" + QueryBuilder.SPLIT_KEY + QueryBuilder.EQUAL, boardSeq);
				break;

			case "PDSPrivateFile":
				
				andMap.put("pDSPrivate.seq" + QueryBuilder.SPLIT_KEY + QueryBuilder.EQUAL, boardSeq);
				break;
				
			case "PDSPublicFile":
				
				andMap.put("pDSPublic.seq" + QueryBuilder.SPLIT_KEY + QueryBuilder.EQUAL, boardSeq);
				break;
				
			case "ProgramOnlineFile":
					
					andMap.put("program.seq" + QueryBuilder.SPLIT_KEY + QueryBuilder.EQUAL, boardSeq);
					break;
					
			case "ProgramPlanFile":
				
				andMap.put("program.seq" + QueryBuilder.SPLIT_KEY + QueryBuilder.EQUAL, boardSeq);
				break;
				
			case "AwardApplyFile":
				
				andMap.put("awardApply.seq" + QueryBuilder.SPLIT_KEY + QueryBuilder.EQUAL, boardSeq);
				break;
				
			case "ProgramChangePlanFile":
				
				andMap.put("programChange.seq" + QueryBuilder.SPLIT_KEY + QueryBuilder.EQUAL, boardSeq);
				break;
				
			case "ProgramReportFile":
				
				andMap.put("programReport.seq" + QueryBuilder.SPLIT_KEY + QueryBuilder.EQUAL, boardSeq);
				break;
				
			case "ProgramReportResultFile":
				// 확인필요
				andMap.put("programReport.seq" + QueryBuilder.SPLIT_KEY + QueryBuilder.EQUAL, boardSeq);
				break;

            case "ReportFile":
                andMap.put("report.seq" + QueryBuilder.SPLIT_KEY + QueryBuilder.EQUAL, boardSeq);
                break;
              
            case "ProgramChangeFile":
                LOG.info("board.seq: "+boardSeq);
            	andMap.put("programChange.seq"+QueryBuilder.SPLIT_KEY+QueryBuilder.EQUAL,boardSeq);
                break;
			default:
				break;
			}
			
            
            TypedQuery<T> q = em.createQuery(QueryBuilder.getList(em, fileAuditableClass, searchParam, andMap, orMap));
            if (searchParam.getLimit() != null) { // for paging
                int offset = (Integer.parseInt(searchParam.getPage()) - 1) * Integer.parseInt(searchParam.getLimit());
                q.setFirstResult(offset).setMaxResults(Integer.parseInt(searchParam.getLimit()));
            } else { // got not paging
                q.setFirstResult(0);
            }
            list = q.getResultList();


            Query queryCount = em.createQuery(QueryBuilder.getCount(em, fileAuditableClass, searchParam, andMap, orMap));
            total = (Long)queryCount.getSingleResult();

        } catch (Exception e) {
            e.printStackTrace();
        }
        finally {
            em.close();
        }
//		rdt.setTotal(total);
        rdt.setTotal(Long.valueOf(list.size()));
        rdt.setData(list);

        if (searchParam.getLimit() != null) {
            u = (U) rdt;
        } else {
            u = (U) list;
        }

        return u;
    }
}
