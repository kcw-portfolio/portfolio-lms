package com.chonnam.clu.budget.repositories.Impl;

import java.util.List;
import java.util.Map;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.chonnam.clu.budget.repositories.custom.BudgetRepositoryCustom;
import com.chonnam.clu.utils.SearchParam;

public class BudgetRepositoryImpl implements BudgetRepositoryCustom {

	private final Logger LOG = LogManager.getLogger(BudgetRepositoryImpl.class);
	
	@PersistenceContext
	private EntityManager em;

	
	public <T> T findBudgetStatisticsByUniversity(SearchParam searchParam, Map<String, String> parameters){
		
		T t = null;
		
		String sqlCommonJoin ="";		//공통 조인 쿼리
		String conditionSql ="";		//조건 쿼리
		String sql ="";					//전체 쿼리
		String sqlGubProgramBudget ="";	//프로그램 비목별 쿼리
		String sqlGubCourse ="";		//트랙별 합계 쿼리
		String sqlGubUniversity ="";	//대학별 합계 쿼리
		String sqlGubAnnual ="";		//연차별 합계 쿼리
		String sqlGubTotal ="";			//총합계 쿼리
		
		//각 union all 별 공통 조인 쿼리
		sqlCommonJoin ="        from budgetplandetail bpd \n";
		sqlCommonJoin +="	  LEFT OUTER JOIN budgetplan bp ON bpd.budget_plan_seq = bp.seq \n";
		sqlCommonJoin +="     LEFT OUTER JOIN annual a ON bp.annual_seq=a.seq \n";	
		sqlCommonJoin +="     LEFT OUTER JOIN program p ON bpd.seq = p.budgetplandetail_seq \n";		
		sqlCommonJoin +="     LEFT OUTER JOIN \n";		
		//sqlCommonJoin +="        ( select pr.program_seq, prc.budget_seq program_report_budget_seq, sum(prc.amount * 1000) program_report_budget_amount \n";		
		sqlCommonJoin +="        ( select pr.program_seq, prc.budget_seq program_report_budget_seq, sum(prc.amount) program_report_budget_amount \n";		
		sqlCommonJoin +="          from programreportcost prc, programreport pr \n";		
		sqlCommonJoin +="          where prc.programreport_seq=pr.seq  \n";		
		sqlCommonJoin +="          group by pr.program_seq, prc.budget_seq   \n";		
		sqlCommonJoin +="        ) prc	ON p.seq = prc.program_seq  \n";		
		sqlCommonJoin +="     LEFT OUTER JOIN   \n";		
		sqlCommonJoin +="        ( select aad.awardapply_seq, aa.budgetplandetail_seq, sum(aad.amount) awardapply_total_amount  \n";		
		sqlCommonJoin +="          from awardapplydetail aad, awardapply aa    \n";		
		sqlCommonJoin +="          where aad.awardapply_seq=aa.seq   \n";		
		sqlCommonJoin +="          group by aad.awardapply_seq, aa.budgetplandetail_seq  \n";		
		sqlCommonJoin +="        ) aad ON bpd.seq = aad.budgetplandetail_seq    \n";		
		sqlCommonJoin +="        LEFT OUTER JOIN university u ON bp.university_seq=u.seq   \n";		
		sqlCommonJoin +="        LEFT OUTER JOIN course c ON bp.course_seq = c.seq  \n";		
		sqlCommonJoin +="        LEFT OUTER JOIN commoncode cc ON bpd.program_budget_seq = cc.seq  \n";		
		sqlCommonJoin +="        LEFT OUTER JOIN commoncode cc2 ON prc.program_report_budget_seq = cc2.seq  \n";	
			
		//접수 완료인 것만 
		conditionSql +=" where bp.status = 1 ";
		if(parameters.get("annual") != null) {
			conditionSql +=" and bp.annual_seq = " + parameters.get("annual") +" \n" ;
		}
		
		if(parameters.get("university") != null) {
			conditionSql +=" and bp.university_seq = " + parameters.get("university")+" \n" ;
		}
		
		if(parameters.get("course") != null) {
			conditionSql +=" and bp.course_seq = " + parameters.get("course") +" \n" ;
		}		

		if(parameters.get("name") != null) {
			conditionSql +=" and p.name like '%" + parameters.get("name") + "%'" +" \n" ;
		}	
		
		if(parameters.get("programcode") != null) {
			conditionSql +=" and p.program_code like '%" + parameters.get("programcode") + "%'"+" \n" ;
		}

		if(parameters.get("programbudget") != null) {
			conditionSql +=" and bpd.program_budget_seq = " + parameters.get("programbudget")+" \n" ;
		}		
		
		sql = "\n select  (ROW_NUMBER() OVER()) AS program_budget_view_seq, x.gub, x.annual_seq, x. annual_name, x.university_seq, x.university_id,  x.university_name \n";
		sql +="             , x.course_seq,  x.course_id, x.course_name \n";
		sql +="             , x.seq program_seq, x.name program_name, x.program_code \n";
		sql +="             , COALESCE(x.classification,99999) classification \n";
		sql +="             , COALESCE(x.program_budget_seq,99999) program_budget_seq, COALESCE(x.program_budget_name,'') program_budget_name, x.program_budget_amount \n";
		sql +="             , COALESCE(x.program_report_budget_seq,99999) program_report_budget_seq, COALESCE(x.program_report_budget_name,'') program_report_budget_name, x.amount \n";
		sql +="             , (x.program_budget_amount-x.amount) remain \n";
		sql +="             , CASE WHEN x.program_budget_amount = 0 THEN 0.0 ELSE ROUND(x.amount\\:\\:numeric / x.program_budget_amount\\:\\:numeric *100 ,1) END use_rate \n";
		sql +="        from \n";
		sql +="        ( \n";
		
		//개별쿼리
		sqlGubProgramBudget +="        select 0 gub, bp.annual_seq, a.name annual_name  \n";
		sqlGubProgramBudget +="              , bp.university_seq, u.id university_id,  u.name university_name   \n";
		sqlGubProgramBudget +="              , 999999 course_seq, '' course_id, '' course_name \n";
		sqlGubProgramBudget +="              , 999999 seq, '' \"name\", '' program_code \n";
		sqlGubProgramBudget +="              , bpd.classification \n";		
		sqlGubProgramBudget +="              , bpd.program_budget_seq, cc.name program_budget_name \n";
		sqlGubProgramBudget +="              , COALESCE(sum(bpd.budget_amount),0) program_budget_amount \n";
		sqlGubProgramBudget +="              , 999999 program_report_budget_seq, '' program_report_budget_name \n";
		sqlGubProgramBudget +="              , (CASE WHEN bpd.classification = 0 THEN COALESCE(sum(prc.program_report_budget_amount),0) \n";
		sqlGubProgramBudget +="                      ELSE COALESCE(sum(aad.awardapply_total_amount),0) \n";
		sqlGubProgramBudget +="                 END )\\:\\:Integer amount  \n";
		sqlGubProgramBudget +=sqlCommonJoin;			
		sqlGubProgramBudget +=conditionSql;
		sqlGubProgramBudget +="        group by bp.annual_seq, a.name \n";
		sqlGubProgramBudget +="               , bp.university_seq, u.id,  u.name \n";
		//sqlGubProgramBudget +="               , bp.course_seq, c.id,  c.name \n";
		sqlGubProgramBudget +="               , bpd.classification , bpd.program_budget_seq, cc.name \n";
		LOG.debug("\n Gub 0 query ==============================================\n ");
		LOG.debug(sqlGubProgramBudget.replace("\\:\\:", "::"));
		
		//연차-대학교-트랙별 합계
		//sql +=" union all \n ";
		sqlGubCourse +="     select 3 gub, bp.annual_seq, a.name annual_name  \n";
		sqlGubCourse +="              , bp.university_seq, u.id university_id, u.name university_name   \n";
		//sqlGubCourse +="              , 999999 course_seq, '' course_id, '' course_name \n";
		sqlGubCourse +="              , bp.course_seq,  c.id course_id, '트랙 소계' course_name   \n";
		sqlGubCourse +="              , 999999 seq, '' \"name\", '' program_code \n";
		sqlGubCourse +="              , 999999 classification \n";		
		sqlGubCourse +="              , 999999 program_budget_seq, '' program_budget_name \n";
		sqlGubCourse +="              , COALESCE(sum(bpd.budget_amount),0) program_budget_amount \n";
		sqlGubCourse +="              , 999999 program_report_budget_seq, '' program_report_budget_name \n";
		sqlGubCourse +="              , (COALESCE(sum(prc.program_report_budget_amount),0) + COALESCE(sum(aad.awardapply_total_amount),0))\\:\\:BigInt amount \n";
		//sqlGubCourse +="              , (COALESCE(prc.program_report_budget_amount,0) + COALESCE(aad.awardapply_total_amount,0))\\:\\:BigInt amount \n";
		//sqlGubCourse +="              , (COALESCE(sum(prc.program_report_budget_amount),0) + COALESCE(MAX(aad.awardapply_total_amount),0))\\:\\:BigInt amount \n";
		sqlGubCourse +=sqlCommonJoin;				
		sqlGubCourse +=conditionSql;
		sqlGubCourse +="        group by bp.annual_seq, a.name \n";
		sqlGubCourse +="               , bp.university_seq, u.id,  u.name \n";
		sqlGubCourse +="               , bp.course_seq, c.id,  c.name \n";
		//sqlGubCourse +="               , bpd.classification , bpd.program_budget_seq, cc.name
		LOG.debug("\n Gub 3 query ==============================================\n ");
		LOG.debug(sqlGubCourse.replace("\\:\\:", "::"));
		
		//연차-대학교별 합계
		//sql +=" union all \n ";
		sqlGubUniversity +="     select 5 gub, bp.annual_seq, a.name annual_name  \n";
		sqlGubUniversity +="              , bp.university_seq, u.id university_id, u.name university_name   \n";
		sqlGubUniversity +="              , 999999 course_seq, '' course_id, '' course_name \n";
		sqlGubUniversity +="              , 999999 seq, '' \"name\", '' program_code \n";
		sqlGubUniversity +="              , 999999 classification \n";		
		sqlGubUniversity +="              , 999999 program_budget_seq, '' program_budget_name \n";
		sqlGubUniversity +="              , COALESCE(sum(bpd.budget_amount),0) program_budget_amount \n";
		sqlGubUniversity +="              , 999999 program_report_budget_seq, '' program_report_budget_name \n";
		sqlGubUniversity +="              , (COALESCE(sum(prc.program_report_budget_amount),0) + COALESCE(sum(aad.awardapply_total_amount),0))\\:\\:BigInt amount \n";
		//sqlGubUniversity +="              , (COALESCE(prc.program_report_budget_amount,0) + COALESCE(aad.awardapply_total_amount,0))\\:\\:BigInt amount \n";
		//sqlGubUniversity +="              , (COALESCE(sum(prc.program_report_budget_amount),0) + COALESCE(MAX(aad.awardapply_total_amount),0))\\:\\:BigInt amount \n";
		sqlGubUniversity +=sqlCommonJoin;
		sqlGubUniversity +=conditionSql;
		sqlGubUniversity +="        group by bp.annual_seq, a.name \n";
		sqlGubUniversity +="               , bp.university_seq, u.id,  u.name \n";
		//sqlGubUniversity +="               , bp.course_seq, c.id,  c.name \n";
		//sqlGubUniversity +="               , bpd.classification , bpd.program_budget_seq, cc.name \n";
		LOG.debug("\n Gub 5 query ==============================================\n ");
		LOG.debug(sqlGubUniversity.replace("\\:\\:", "::"));
		
		//연차별 합계
		//sql +=" union all \n ";
		sqlGubAnnual +="     select 7 gub, bp.annual_seq, a.name annual_name  \n";
		sqlGubAnnual +="              , 999999 university_seq, '' university_id,  '힣힣힣' university_name   \n";
		sqlGubAnnual +="              , 999999 course_seq, '' course_id, '' course_name \n";
		sqlGubAnnual +="              , 999999 seq, '' \"name\", '' program_code \n";
		sqlGubAnnual +="              , 999999 classification \n";		
		sqlGubAnnual +="              , 999999 program_budget_seq, '' program_budget_name \n";
		sqlGubAnnual +="              , COALESCE(sum(bpd.budget_amount),0) program_budget_amount \n";
		sqlGubAnnual +="              , 999999 program_report_budget_seq, '' program_report_budget_name \n";
		sqlGubAnnual +="              , (COALESCE(sum(prc.program_report_budget_amount),0) + COALESCE(sum(aad.awardapply_total_amount),0))\\:\\:BigInt amount \n";
		//sqlGubAnnual +="              , (COALESCE(prc.program_report_budget_amount,0) + COALESCE(aad.awardapply_total_amount,0))\\:\\:BigInt amount \n";
		//sqlGubAnnual +="              , (COALESCE(sum(prc.program_report_budget_amount),0) + COALESCE(MAX(aad.awardapply_total_amount),0))\\:\\:BigInt amount \n";
		sqlGubAnnual +=sqlCommonJoin;						
		sqlGubAnnual +=conditionSql;
		sqlGubAnnual +="        group by bp.annual_seq, a.name \n";
		//sqlGubAnnual +="               , bp.university_seq, u.id,  u.name \n";
		//sqlGubAnnual +="               , bp.course_seq, c.id,  c.name \n";
		//sqlGubAnnual +="               , bpd.classification , bpd.program_budget_seq, cc.name \n";
		LOG.debug("\n Gub 7 query ==============================================\n ");
		LOG.debug(sqlGubAnnual.replace("\\:\\:", "::"));
		
		//총합계
		//총합계
		//sql +=" union all \n ";
		sqlGubTotal +="      select 9 gub, 999999 annual_seq, '총합계' annual_name \n";
		sqlGubTotal +="           , 999999 university_seq, '' university_id,  '힣힣힣' university_name  \n";
		sqlGubTotal +="           , 999999 course_seq,  '' course_id, '' course_name  \n";
		sqlGubTotal +="           , 999999 seq, '' \"name\", '' program_code  \n";
		sqlGubTotal +="           , 999999 classification	   \n";
		sqlGubTotal +="           , 999999 program_budget_seq, '' program_budget_name  \n";
		sqlGubTotal +="           , COALESCE(sum(bpd.budget_amount),0) program_budget_amount \n";
		sqlGubTotal +="           , 999999 program_report_budget_seq, '' program_report_budget_name  \n";
		sqlGubTotal +="           , (COALESCE(sum(prc.program_report_budget_amount),0) + COALESCE(sum(aad.awardapply_total_amount),0))\\:\\:BigInt amount \n";
		//sqlGubTotal +="           , (COALESCE(prc.program_report_budget_amount,0) + COALESCE(aad.awardapply_total_amount,0))\\:\\:BigInt amount \n";
		//sqlGubTotal +="           , (COALESCE(sum(prc.program_report_budget_amount),0) + COALESCE(MAX(aad.awardapply_total_amount),0))\\:\\:BigInt amount \n";
		sqlGubTotal +=sqlCommonJoin;
		sqlGubTotal +=conditionSql;
		//sqlGubTotal +="        group by bp.annual_seq, a.name \n";
		//sqlGubTotal +="               , bp.university_seq, u.id,  u.name \n";
		//sqlGubTotal +="               , bp.course_seq, c.id,  c.name \n";
		//sqlGubTotal +="               , bpd.classification , bpd.program_budget_seq, cc.name \n";
		LOG.debug("\n Gub 9 query ==============================================\n ");
		LOG.debug(sqlGubTotal.replace("\\:\\:", "::"));
		
		sql +=sqlGubProgramBudget;
		sql +=" union all \n ";
		sql +=sqlGubCourse;
		sql +=" union all \n ";
		sql +=sqlGubUniversity;
		sql +=" union all \n ";
		sql +=sqlGubAnnual;
		sql +=" union all \n ";
		sql +=sqlGubTotal;
				
		sql +=" ) x  \n";
		sql +=" where 1=1  \n";
		
		/*
		if(parameters.get("annual") != null) {
			sql +=" and x.annual_seq = " + parameters.get("annual") +" \n" ;
		}
		
		if(parameters.get("university") != null) {
			sql +=" and x.university_seq = " + parameters.get("university")+" \n" ;
		}
		
		if(parameters.get("course") != null) {
			sql +=" and x.course_seq = " + parameters.get("course") +" \n" ;
		}		
		*/

		/*
		if(parameters.get("name") != null) {
			sql +=" and x.name like '%" + parameters.get("name") + "%'" +" \n" ;
		}	
		
		if(parameters.get("programcode") != null) {
			sql +=" and x.program_code like '%" + parameters.get("programcode") + "%'"+" \n" ;
		}

		if(parameters.get("programbudget") != null) {
			sql +=" and x.program_budget_seq = " + parameters.get("programbudget")+" \n" ;
		}	
		*/
		
		sql +=" order by x.annual_seq, x.university_name, x.course_seq, x.course_name, x.name, x.classification, x.program_report_budget_name  \n ";
		LOG.debug("\n findBudgetStatisticsByUniversity sql ==============================================\n ");
		LOG.debug(sql.replace("\\:\\:", "::"));
				
	    Query nativeQuery = em.createNativeQuery(sql);

	    List<Object[]> resultList = nativeQuery.getResultList();
	    
	    t=(T) resultList;
	    
	    return t;
		

	}
	
	public <T> T findBudgetStatisticsByCourse(SearchParam searchParam, Map<String, String> parameters){
	
		
		T t = null;
		
		String sqlCommonJoin ="";		//공통 조인 쿼리
		String conditionSql ="";		//조건 쿼리
		String sql ="";					//전체 쿼리
		String sqlGubProgramBudget ="";	//프로그램 비목별 쿼리
		String sqlGubCourse ="";		//트랙별 합계 쿼리
		String sqlGubUniversity ="";	//대학별 합계 쿼리
		String sqlGubAnnual ="";		//연차별 합계 쿼리
		String sqlGubTotal ="";			//총합계 쿼리
		
		//각 union all 별 공통 조인 쿼리
		sqlCommonJoin ="        from budgetplandetail bpd \n";
		sqlCommonJoin +="	  LEFT OUTER JOIN budgetplan bp ON bpd.budget_plan_seq = bp.seq \n";
		sqlCommonJoin +="     LEFT OUTER JOIN annual a ON bp.annual_seq=a.seq \n";	
		sqlCommonJoin +="     LEFT OUTER JOIN program p ON bpd.seq = p.budgetplandetail_seq \n";		
		sqlCommonJoin +="     LEFT OUTER JOIN \n";		
		//sqlCommonJoin +="        ( select pr.program_seq, prc.budget_seq program_report_budget_seq, sum(prc.amount * 1000) program_report_budget_amount \n";		
		sqlCommonJoin +="        ( select pr.program_seq, prc.budget_seq program_report_budget_seq, sum(prc.amount) program_report_budget_amount \n";		
		sqlCommonJoin +="          from programreportcost prc, programreport pr \n";		
		sqlCommonJoin +="          where prc.programreport_seq=pr.seq  \n";		
		sqlCommonJoin +="          group by pr.program_seq, prc.budget_seq   \n";		
		sqlCommonJoin +="        ) prc	ON p.seq = prc.program_seq  \n";		
		sqlCommonJoin +="     LEFT OUTER JOIN   \n";		
		sqlCommonJoin +="        ( select aad.awardapply_seq, aa.budgetplandetail_seq, sum(aad.amount) awardapply_total_amount  \n";		
		sqlCommonJoin +="          from awardapplydetail aad, awardapply aa    \n";		
		sqlCommonJoin +="          where aad.awardapply_seq=aa.seq   \n";		
		sqlCommonJoin +="          group by aad.awardapply_seq, aa.budgetplandetail_seq  \n";		
		sqlCommonJoin +="        ) aad ON bpd.seq = aad.budgetplandetail_seq    \n";		
		sqlCommonJoin +="        LEFT OUTER JOIN university u ON bp.university_seq=u.seq   \n";		
		sqlCommonJoin +="        LEFT OUTER JOIN course c ON bp.course_seq = c.seq  \n";		
		sqlCommonJoin +="        LEFT OUTER JOIN commoncode cc ON bpd.program_budget_seq = cc.seq  \n";		
		sqlCommonJoin +="        LEFT OUTER JOIN commoncode cc2 ON prc.program_report_budget_seq = cc2.seq  \n";	
			
		//접수 완료인 것만
		conditionSql +=" where bp.status = 1 ";
		
		if(parameters.get("annual") != null) {
			conditionSql +=" and bp.annual_seq = " + parameters.get("annual") +" \n" ;
		}
		
		if(parameters.get("university") != null) {
			conditionSql +=" and bp.university_seq = " + parameters.get("university")+" \n" ;
		}
		
		if(parameters.get("course") != null) {
			conditionSql +=" and bp.course_seq = " + parameters.get("course") +" \n" ;
		}		

		if(parameters.get("name") != null) {
			conditionSql +=" and p.name like '%" + parameters.get("name") + "%'" +" \n" ;
		}	
		
		if(parameters.get("programcode") != null) {
			conditionSql +=" and p.program_code like '%" + parameters.get("programcode") + "%'"+" \n" ;
		}

		if(parameters.get("programbudget") != null) {
			conditionSql +=" and bpd.program_budget_seq = " + parameters.get("programbudget")+" \n" ;
		}		
		
		sql = "\n select  (ROW_NUMBER() OVER()) AS program_budget_view_seq, x.gub, x.annual_seq, x. annual_name, x.university_seq, x.university_id,  x.university_name \n";
		sql +="             , x.course_seq,  x.course_id, x.course_name \n";
		sql +="             , x.seq program_seq, x.name program_name, x.program_code \n";
		sql +="             , COALESCE(x.classification,99999) classification \n";
		sql +="             , COALESCE(x.program_budget_seq,99999) program_budget_seq, COALESCE(x.program_budget_name,'') program_budget_name, x.program_budget_amount \n";
		sql +="             , COALESCE(x.program_report_budget_seq,99999) program_report_budget_seq, COALESCE(x.program_report_budget_name,'') program_report_budget_name, x.amount \n";
		sql +="             , (x.program_budget_amount-x.amount) remain \n";
		sql +="             , CASE WHEN x.program_budget_amount = 0 THEN 0.0 ELSE ROUND(x.amount\\:\\:numeric / x.program_budget_amount\\:\\:numeric *100 ,1) END use_rate \n";
		sql +="        from \n";
		sql +="        ( \n";
		
		//개별쿼리
		sqlGubProgramBudget +="        select 0 gub, bp.annual_seq, a.name annual_name  \n";
		sqlGubProgramBudget +="              , bp.university_seq, u.id university_id,  u.name university_name   \n";
		sqlGubProgramBudget +="              , bp.course_seq, c.id course_id, c.name course_name \n";
		sqlGubProgramBudget +="              , 999999 seq, '' \"name\", '' program_code \n";
		sqlGubProgramBudget +="              , bpd.classification \n";		
		sqlGubProgramBudget +="              , bpd.program_budget_seq, cc.name program_budget_name \n";
		sqlGubProgramBudget +="              , COALESCE(sum(bpd.budget_amount),0) program_budget_amount \n";
		sqlGubProgramBudget +="              , 999999 program_report_budget_seq, '' program_report_budget_name \n";
		sqlGubProgramBudget +="              , (CASE WHEN bpd.classification = 0 THEN COALESCE(sum(prc.program_report_budget_amount),0) \n";
		sqlGubProgramBudget +="                      ELSE COALESCE(sum(aad.awardapply_total_amount),0) \n";
		sqlGubProgramBudget +="                 END )\\:\\:BigInt amount  \n";
		sqlGubProgramBudget +=sqlCommonJoin;			
		sqlGubProgramBudget +=conditionSql;
		sqlGubProgramBudget +="        group by bp.annual_seq, a.name \n";
		sqlGubProgramBudget +="               , bp.university_seq, u.id,  u.name \n";
		sqlGubProgramBudget +="               , bp.course_seq, c.id,  c.name \n";
		sqlGubProgramBudget +="               , bpd.classification , bpd.program_budget_seq, cc.name \n";			
		LOG.debug(" Gub 0 query : \n" + sqlGubProgramBudget.replace("\\:\\:", "::"));
		
		//연차-대학교-트랙별 합계
		//sql +=" union all \n ";
		sqlGubCourse +="     select 3 gub, bp.annual_seq, a.name annual_name  \n";
		sqlGubCourse +="              , bp.university_seq, u.id university_id, u.name university_name   \n";
		//sqlGubCourse +="              , 999999 course_seq, '' course_id, '' course_name \n";
		sqlGubCourse +="              , bp.course_seq,  c.id course_id, '트랙 소계' course_name   \n";
		sqlGubCourse +="              , 999999 seq, '' \"name\", '' program_code \n";
		sqlGubCourse +="              , 999999 classification \n";		
		sqlGubCourse +="              , 999999 program_budget_seq, '' program_budget_name \n";
		sqlGubCourse +="              , COALESCE(sum(bpd.budget_amount),0) program_budget_amount \n";
		sqlGubCourse +="              , 999999 program_report_budget_seq, '' program_report_budget_name \n";		
		sqlGubCourse +="              , (COALESCE(sum(prc.program_report_budget_amount),0) + COALESCE(sum(aad.awardapply_total_amount),0))\\:\\:BigInt amount \n";
		//sqlGubCourse +="              , ((CASE WHEN bpd.classification = 0 THEN COALESCE(sum(prc.program_report_budget_amount),0) \n";
		//sqlGubCourse +="                      ELSE 0 \n";
		//sqlGubCourse +="                 END ) +  \n";
		//sqlGubCourse +="                (CASE WHEN bpd.classification = 1 THEN COALESCE(sum(prc.program_report_budget_amount),0) \n";
		//sqlGubCourse +="                      ELSE 0 \n";
		//sqlGubCourse +="                END ))\\:\\:BigInt amount  \n";
		sqlGubCourse +=sqlCommonJoin;				
		sqlGubCourse +=conditionSql;
		sqlGubCourse +="        group by bp.annual_seq, a.name \n";
		sqlGubCourse +="               , bp.university_seq, u.id,  u.name \n";
		sqlGubCourse +="               , bp.course_seq, c.id,  c.name \n";
		//sqlGubCourse +="               , bpd.classification ";
		//sqlGubCourse +="               , bpd.program_budget_seq, cc.name ";
		
		LOG.debug(" Gub 3 query : \n" + sqlGubCourse.replace("\\:\\:", "::"));
		
		//연차-대학교별 합계
		//sql +=" union all \n ";
		sqlGubUniversity +="     select 5 gub, bp.annual_seq, a.name annual_name  \n";
		sqlGubUniversity +="              , bp.university_seq, u.id university_id, u.name university_name   \n";
		sqlGubUniversity +="              , 999999 course_seq, '' course_id, '' course_name \n";
		sqlGubUniversity +="              , 999999 seq, '' \"name\", '' program_code \n";
		sqlGubUniversity +="              , 999999 classification \n";		
		sqlGubUniversity +="              , 999999 program_budget_seq, '' program_budget_name \n";
		sqlGubUniversity +="              , COALESCE(sum(bpd.budget_amount),0) program_budget_amount \n";
		sqlGubUniversity +="              , 999999 program_report_budget_seq, '' program_report_budget_name \n";
		sqlGubUniversity +="           , (COALESCE(sum(prc.program_report_budget_amount),0) + COALESCE(sum(aad.awardapply_total_amount),0))\\:\\:BigInt amount \n";
		sqlGubUniversity +=sqlCommonJoin;
		sqlGubUniversity +=conditionSql;
		sqlGubUniversity +="        group by bp.annual_seq, a.name \n";
		sqlGubUniversity +="               , bp.university_seq, u.id,  u.name \n";
		//sqlGubUniversity +="               , bp.course_seq, c.id,  c.name \n";
		//sqlGubUniversity +="               , bpd.classification , bpd.program_budget_seq, cc.name \n";
		LOG.debug(" Gub 5 query : \n" + sqlGubUniversity.replace("\\:\\:", "::"));
		
		//연차별 합계
		//sql +=" union all \n ";
		sqlGubAnnual +="     select 7 gub, bp.annual_seq, a.name annual_name  \n";
		sqlGubAnnual +="              , 999999 university_seq, '' university_id,  '힣힣힣' university_name   \n";
		sqlGubAnnual +="              , 999999 course_seq, '' course_id, '' course_name \n";
		sqlGubAnnual +="              , 999999 seq, '' \"name\", '' program_code \n";
		sqlGubAnnual +="              , 999999 classification \n";		
		sqlGubAnnual +="              , 999999 program_budget_seq, '' program_budget_name \n";
		sqlGubAnnual +="              , COALESCE(sum(bpd.budget_amount),0) program_budget_amount \n";
		sqlGubAnnual +="              , 999999 program_report_budget_seq, '' program_report_budget_name \n";
		sqlGubAnnual +="              , (COALESCE(sum(prc.program_report_budget_amount),0) + COALESCE(sum(aad.awardapply_total_amount),0))\\:\\:BigInt amount \n";
		sqlGubAnnual +=sqlCommonJoin;						
		sqlGubAnnual +=conditionSql;
		sqlGubAnnual +="        group by bp.annual_seq, a.name \n";
		//sqlGubAnnual +="               , bp.university_seq, u.id,  u.name \n";
		//sqlGubAnnual +="               , bp.course_seq, c.id,  c.name \n";
		//sqlGubAnnual +="               , bpd.classification , bpd.program_budget_seq, cc.name \n";						 
		LOG.debug(" Gub 7 query : \n" + sqlGubAnnual.replace("\\:\\:", "::"));
		
		//총합계
		//총합계
		//sql +=" union all \n ";
		sqlGubTotal +="      select 9 gub, 999999 annual_seq, '총합계' annual_name \n";
		sqlGubTotal +="           , 999999 university_seq, '' university_id,  '힣힣힣' university_name  \n";
		sqlGubTotal +="           , 999999 course_seq,  '' course_id, '' course_name  \n";
		sqlGubTotal +="           , 999999 seq, '' \"name\", '' program_code  \n";
		sqlGubTotal +="           , 999999 classification	   \n";
		sqlGubTotal +="           , 999999 program_budget_seq, '' program_budget_name  \n";
		sqlGubTotal +="           , COALESCE(sum(bpd.budget_amount),0) program_budget_amount \n";
		sqlGubTotal +="           , 999999 program_report_budget_seq, '' program_report_budget_name  \n";
		sqlGubTotal +="           , (COALESCE(sum(prc.program_report_budget_amount),0) + COALESCE(sum(aad.awardapply_total_amount),0))\\:\\:BigInt amount \n";
		sqlGubTotal +=sqlCommonJoin;
		sqlGubTotal +=conditionSql;
		//sqlGubTotal +="        group by bp.annual_seq, a.name \n";
		//sqlGubTotal +="               , bp.university_seq, u.id,  u.name \n";
		//sqlGubTotal +="               , bp.course_seq, c.id,  c.name \n";
		//sqlGubTotal +="               , bpd.classification , bpd.program_budget_seq, cc.name \n";		
		LOG.debug(" Gub 9 query : \n" + sqlGubTotal.replace("\\:\\:", "::"));
		
		sql +=sqlGubProgramBudget;
		sql +=" union all \n ";
		sql +=sqlGubCourse;
		sql +=" union all \n ";
		sql +=sqlGubUniversity;
		sql +=" union all \n ";
		sql +=sqlGubAnnual;
		sql +=" union all \n ";
		sql +=sqlGubTotal;
				
		sql +=" ) x  \n";
		sql +=" where 1=1  \n";
		
		/*
		if(parameters.get("annual") != null) {
			sql +=" and x.annual_seq = " + parameters.get("annual") +" \n" ;
		}
		
		if(parameters.get("university") != null) {
			sql +=" and x.university_seq = " + parameters.get("university")+" \n" ;
		}
		
		if(parameters.get("course") != null) {
			sql +=" and x.course_seq = " + parameters.get("course") +" \n" ;
		}		
		*/
		
		/*
		if(parameters.get("name") != null) {
			sql +=" and x.name like '%" + parameters.get("name") + "%'" +" \n" ;
		}	
		
		if(parameters.get("programcode") != null) {
			sql +=" and x.program_code like '%" + parameters.get("programcode") + "%'"+" \n" ;
		}

		if(parameters.get("programbudget") != null) {
			sql +=" and x.program_budget_seq = " + parameters.get("programbudget")+" \n" ;
		}	
		*/
		
		sql +=" order by x.annual_seq, x.university_name, x.course_seq, x.course_name, x.name, x.classification, x.program_report_budget_name  \n ";
		
		LOG.debug("findBudgetStatisticsByCourse sql :  " + sql.replace("\\:\\:", "::"));
				
	    Query nativeQuery = em.createNativeQuery(sql);

	    List<Object[]> resultList = nativeQuery.getResultList();
	    
	    t=(T) resultList;
	    
	    return t;
		
	}
	
	public <T> T findBudgetStatisticsByProgram(SearchParam searchParam, Map<String, String> parameters){
		
		T t = null;
		
		String conditionSql ="";
		
		if(parameters.get("annual") != null) {
			conditionSql +=" and p.annual_seq = " + parameters.get("annual") +" \n" ;
		}
		
		if(parameters.get("university") != null) {
			conditionSql +=" and p.university_seq = " + parameters.get("university")+" \n" ;
		}
		
		if(parameters.get("course") != null) {
			conditionSql +=" and p.course_seq = " + parameters.get("course") +" \n" ;
		}		

		if(parameters.get("name") != null) {
			conditionSql +=" and p.name like '%" + parameters.get("name") + "%'" +" \n" ;
		}	
		
		if(parameters.get("programcode") != null) {
			conditionSql +=" and p.program_code like '%" + parameters.get("programcode") + "%'"+" \n" ;
		}

		if(parameters.get("programbudget") != null) {
			conditionSql +=" and bpd.program_budget_seq = " + parameters.get("programbudget")+" \n" ;
		}	
		

		String sql = "\n select (ROW_NUMBER() OVER()) AS program_budget_view_seq, x.gub, x.annual_seq, x. annual_name, x.university_seq, x.university_id,  x.university_name \n";
		sql +="             , x.course_seq,  x.course_id, x.course_name \n";
		sql +="             , x.seq program_seq, x.name program_name,  x.program_code \n";
		sql +="             , COALESCE(x.classification,99999) classification \n";
		sql +="             , COALESCE(x.program_budget_seq,99999) program_budget_seq, COALESCE(x.program_budget_name,'') program_budget_name, x.program_budget_amount \n";
		sql +="             , COALESCE(x.program_report_budget_seq,99999) program_report_budget_seq, COALESCE(x.program_report_budget_name,'') program_report_budget_name,  x.amount \n";
		sql +="        from \n";
		
		//개별쿼리
		sql +="        ( select 0 gub, p.annual_seq, a.name annual_name  \n";
		sql +="              , p.university_seq, u.id university_id,  u.name university_name   \n";
		sql +="              , p.course_seq,  c.id course_id, c.name course_name \n";
		sql +="              , p.seq, p.name, p.program_code \n";
		sql +="              , bpd.classification \n";		
		sql +="              , bpd.program_budget_seq, cc.name program_budget_name \n";
		sql +="              , 0 program_budget_amount \n";
		sql +="              , prc.program_report_budget_seq, cc2.name program_report_budget_name \n";
		sql +="              , COALESCE(prc.program_report_budget_amount,0)\\:\\:BigInt amount \n";
		sql +="        from program p, annual a, budgetplandetail bpd \n";		
		//sql +="        , ( select pr.program_seq, prc.budget_seq program_report_budget_seq, sum(prc.amount * 1000) program_report_budget_amount  \n";
		sql +="        , ( select pr.program_seq, prc.budget_seq program_report_budget_seq, sum(prc.amount) program_report_budget_amount  \n";
		sql +="          from programreportcost prc, programreport pr  \n";
		sql +="          where prc.programreport_seq=pr.seq \n";
		sql +="          group by pr.program_seq, prc.budget_seq \n";
		sql +="        ) prc \n";		
		sql +="        , university u, course c, commoncode cc, commoncode cc2 \n";
		sql +="        where 1=1 \n";
		sql +="        and p.annual_seq=a.seq  \n";
		sql +="        and p.budgetplandetail_seq=bpd.seq \n";
		sql +="        and p.seq = prc.program_seq	\n";		
		sql +="        and p.university_seq=u.seq \n";		
		sql +="        and p.course_seq = c.seq \n";
		sql +="        and bpd.program_budget_seq = cc.seq \n";
		sql +="        and prc.program_report_budget_seq = cc2.seq \n";				
		sql +=conditionSql;
				
		//연차-대학교-트랙별 합계
		sql +=" union all ";
		sql +="      select 3 gub, p.annual_seq, a.name annual_name   \n";
		sql +="           , p.university_seq, u.id university_id,  u.name university_name  \n";
		sql +="           , p.course_seq,  c.id course_id, '트랙 소계' course_name   \n";
		sql +="           , 999999 seq, '힣힣힣' \"name\", '' program_code    \n";
		sql +="           , 999999 classification	     \n";
		sql +="           , 999999 program_budget_seq, '' program_budget_name  \n";
		sql +="           , 0 program_budget_amount \n";
		sql +="           , 999999 program_report_budget_seq, '' program_report_budget_name  \n";
		sql +="           , sum(prc.program_report_budget_amount)\\:\\:BigInt amount  \n";
		sql +="        from program p, annual a, budgetplandetail bpd \n";		
		//sql +="        , ( select pr.program_seq, prc.budget_seq program_report_budget_seq, sum(prc.amount * 1000) program_report_budget_amount  \n";
		sql +="        , ( select pr.program_seq, prc.budget_seq program_report_budget_seq, sum(prc.amount) program_report_budget_amount  \n";
		sql +="          from programreportcost prc, programreport pr  \n";
		sql +="          where prc.programreport_seq=pr.seq \n";
		sql +="          group by pr.program_seq, prc.budget_seq \n";
		sql +="        ) prc \n";		
		sql +="        , university u, course c, commoncode cc, commoncode cc2 \n";
		sql +="      where 1=1 \n";
		sql +="        and p.annual_seq=a.seq  \n";
		sql +="        and p.budgetplandetail_seq=bpd.seq \n";
		sql +="        and p.seq = prc.program_seq	\n";		
		sql +="        and p.university_seq=u.seq \n";		
		sql +="        and p.course_seq = c.seq \n";
		sql +="        and bpd.program_budget_seq = cc.seq \n";
		sql +="        and prc.program_report_budget_seq = cc2.seq \n";	
		sql +=conditionSql;
		sql +="        group by p.annual_seq, a.name \n";
		sql +="               , p.university_seq, u.id,  u.name \n";
		sql +="               , p.course_seq, c.id,  c.name \n";
		
		
		//연차-대학교별 합계
		sql +=" union all ";
		sql +="     select 5 gub, p.annual_seq, a.name annual_name  \n";
		sql +="          , p.university_seq, u.id university_id,  u.name university_name \n";
		sql +="          , 999999 course_seq,  '' course_id, '' course_name  \n";
		sql +="          , 999999 seq, '' \"name\", '' program_code  \n";
		sql +="          , 999999 classification	    \n";
		sql +="          , 999999 program_budget_seq, '' program_budget_name  \n";
		sql +="          , 0 program_budget_amount \n";
		sql +="          , 999999 program_report_budget_seq, '' program_report_budget_name \n";
		sql +="          , sum(prc.program_report_budget_amount)\\:\\:BigInt amount  \n";
		sql +="        from program p, annual a, budgetplandetail bpd \n";		
		//sql +="        , ( select pr.program_seq, prc.budget_seq program_report_budget_seq, sum(prc.amount * 1000) program_report_budget_amount  \n";
		sql +="        , ( select pr.program_seq, prc.budget_seq program_report_budget_seq, sum(prc.amount) program_report_budget_amount  \n";
		sql +="          from programreportcost prc, programreport pr  \n";
		sql +="          where prc.programreport_seq=pr.seq \n";
		sql +="          group by pr.program_seq, prc.budget_seq \n";
		sql +="        ) prc \n";		
		sql +="        , university u, course c, commoncode cc, commoncode cc2 \n";
		sql +="      where 1=1 \n";
		sql +="        and p.annual_seq=a.seq  \n";
		sql +="        and p.budgetplandetail_seq=bpd.seq \n";
		sql +="        and p.seq = prc.program_seq	\n";		
		sql +="        and p.university_seq=u.seq \n";		
		sql +="        and p.course_seq = c.seq \n";
		sql +="        and bpd.program_budget_seq = cc.seq \n";
		sql +="        and prc.program_report_budget_seq = cc2.seq \n";	
		sql +=conditionSql;		
		sql +="        group by p.annual_seq, a.name \n";
		sql +="               , p.university_seq, u.id,  u.name \n";
		//sql +="               , p.course_seq, c.id,  c.name \n";
		
		//연차별 합계
		sql +=" union all ";
		sql +="      select 7 gub, p.annual_seq, '연차 소계'  annual_name \n";
		sql +="           , 999999 university_seq, '연차 소계' university_id,  '힣힣힣' university_name  \n";
		sql +="           , 999999 course_seq,  'ZZ' course_id, '' course_name  \n";
		sql +="           , 999999 seq, '' \"name\", '' program_code  \n";
		sql +="           , 999999 classification	        \n";
		sql +="           , 999999 program_budget_seq, '' program_budget_name \n";
		sql +="           , 0 program_budget_amount \n";
		sql +="           , 999999 program_report_budget_seq, '' program_report_budget_name \n";
		sql +="           , sum(prc.program_report_budget_amount)\\:\\:BigInt amount  \n";
		sql +="        from program p, annual a, budgetplandetail bpd \n";		
		//sql +="        , ( select pr.program_seq, prc.budget_seq program_report_budget_seq, sum(prc.amount * 1000) program_report_budget_amount  \n";
		sql +="        , ( select pr.program_seq, prc.budget_seq program_report_budget_seq, sum(prc.amount) program_report_budget_amount  \n";
		sql +="          from programreportcost prc, programreport pr  \n";
		sql +="          where prc.programreport_seq=pr.seq \n";
		sql +="          group by pr.program_seq, prc.budget_seq \n";
		sql +="        ) prc \n";		
		sql +="        , university u, course c, commoncode cc, commoncode cc2 \n";
		sql +="      where 1=1 \n";
		sql +="        and p.annual_seq=a.seq  \n";
		sql +="        and p.budgetplandetail_seq=bpd.seq \n";
		sql +="        and p.seq = prc.program_seq	\n";		
		sql +="        and p.university_seq=u.seq \n";		
		sql +="        and p.course_seq = c.seq \n";
		sql +="        and bpd.program_budget_seq = cc.seq \n";
		sql +="        and prc.program_report_budget_seq = cc2.seq \n";	
		sql +=conditionSql;
		sql +="        group by p.annual_seq, a.name \n";
		//sql +="               , p.university_seq, u.id,  u.name \n";
		//sql +="               , p.course_seq, c.id,  c.name \n";
		 
		//총합계
		sql +=" union all ";
		sql +="      select 9 gub, 999999 annual_seq, '총합계' annual_name \n";
		sql +="           , 999999 university_seq, '' university_id,  '' university_name  \n";
		sql +="           , 999999 course_seq,  'ZZ' course_id, '' course_name  \n";
		sql +="           , 999999 seq, '' \"name\", '' program_code  \n";
		sql +="           , 999999 classification	   \n";
		sql +="           , 999999 program_budget_seq, '' program_budget_name  \n";
		sql +="              , 0 program_budget_amount \n";
		sql +="           , 999999 program_report_budget_seq, '' program_report_budget_name  \n";
		sql +="           , sum(prc.program_report_budget_amount)\\:\\:BigInt amount  \n";
		sql +="        from program p, annual a, budgetplandetail bpd \n";		
		//sql +="        , ( select pr.program_seq, prc.budget_seq program_report_budget_seq, sum(prc.amount * 1000) program_report_budget_amount  \n";
		sql +="        , ( select pr.program_seq, prc.budget_seq program_report_budget_seq, sum(prc.amount) program_report_budget_amount  \n";
		sql +="          from programreportcost prc, programreport pr  \n";
		sql +="          where prc.programreport_seq=pr.seq \n";
		sql +="          group by pr.program_seq, prc.budget_seq \n";
		sql +="        ) prc \n";		
		sql +="        , university u, course c, commoncode cc, commoncode cc2 \n";
		sql +="      where 1=1 \n";
		sql +="        and p.annual_seq=a.seq  \n";
		sql +="        and p.budgetplandetail_seq=bpd.seq \n";
		sql +="        and p.seq = prc.program_seq	\n";		
		sql +="        and p.university_seq=u.seq \n";		
		sql +="        and p.course_seq = c.seq \n";
		sql +="        and bpd.program_budget_seq = cc.seq \n";
		sql +="        and prc.program_report_budget_seq = cc2.seq \n";	
		sql +=conditionSql;

		sql +=" ) x  \n";
		sql +=" where 1=1  \n";

		sql +=" order by x.annual_seq, x.university_name, x.course_seq, x.name, x.classification, x.program_report_budget_name  \n ";
		
		LOG.debug("findBudgetStatisticsByProgram sql :  " + sql);
				
	    Query nativeQuery = em.createNativeQuery(sql);

	    List<Object[]> resultList = nativeQuery.getResultList();
	    
	    t=(T) resultList;
	    
	    return t;

	}
	

}
