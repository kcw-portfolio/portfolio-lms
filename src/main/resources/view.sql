--프로그램 장학금 요약 view 테이블 삭제(jpa 자동 생성 테이블)
DROP VIEW IF EXISTS public.program_award_summary_view ;

--프로그램 장학금 요약 view 테이블 삭제(jpa 자동 생성 테이블)
DROP VIEW IF EXISTS public.program_award_summary_view ;

 

  CREATE OR REPLACE VIEW public.program_award_summary_view
   AS
 SELECT 
    (ROW_NUMBER() OVER()) AS seq,
	p.seq program_view_program_seq,
    p.id program_view_id,
    p.name program_view_name,
    p.name_en program_view_name_en,    
    p.annual_seq program_view_annual_seq,
	a.name program_view_annual_name,
	p.university_seq program_view_university_seq,
	u.id program_view_university_code,
	u.name program_view_university_name,
	p.course_seq program_view_course_seq,
	c.id program_view_course_code,
	c.name program_view_course_name,
	--p.department_seq program_view_department_seq,
	--d.name program_view_department_name,
	--d.kind program_view_department_kind_code,
	--p.name program_view_department_kind_name,
	p.schedule_start_date,
	p.schedule_end_date,
	to_char(p.schedule_start_date, 'yyyy-MM-dd') || '~' || to_char(p.schedule_end_date, 'yyyy-MM-dd') program_period,
	p.program_code program_view_program_code,
	p.program_status program_view_program_status_code,
	cc_program_status.name program_view_program_status_name,
	p.apply_date program_view_apply_date,
	p.staff_seq program_view_staff_seq,
	s.name program_view_staff_name,	
	p.approve_date program_view_aprove_date,
	p.approve_staff_seq program_view_approve_staff_seq,
	s2.name program_view_approve_staff_name,
	p.approve_description program_view_approve_description,
	p.receipt_date program_view_receipt_date,
	p.receipt_date_seq program_view_receipt_date_seq,
	to_char(p.receipt_date, 'yyMMdd') || LPAD(p.receipt_date_seq::text, 3, '0') program_view_receipt_date_seq_string,
	p.receipt_staff_seq program_view_receipt_staff_seq,
	s3.name program_view_receipt_staff_name,
	p.receipt_description program_view_receipt_description,	
	p.member_count,
	p.relation_name,
	p.program_cooperation_seq,
	CASE WHEN p.cooperation_name IS NOT NULL AND p.cooperation_name <> '' THEN p.cooperation_name
	     ELSE cc_program_cooperation.name 
	END cooperation_name,
    p.program_classification_seq,
    cc_program_classification.name program_classification_name,
    p.business_program_seq,
    cc_businessprogram.name business_program_name,		
    cc_program_business.seq program_business_seq,
	cc_program_business.id program_business_id,
    cc_program_business.name program_business_name,
	cc_program_top.seq program_top_seq,
	cc_program_top.id program_top_id,
    cc_program_top.name program_top_name,
	cc_program_bottom.seq program_bottom_seq,
	cc_program_bottom.id program_bottom_id,
    cc_program_bottom.name program_bottom_name,	
	cc_program_top.id || cc_program_bottom.id program_tom_and_bottom_id,
	p.etc_participant,
	0 statisfaction_count,
	0 report_count,
	p.note program_view_note, 
	p.use_class program_view_use_class,
	p.inserted program_view_inserted,
	p.inserted_id program_view_inserted_id,
	p.inserted_ip program_view_inserted_ip,
	p.updated program_view_updated,
	p.updated_id program_view_updated_id,
	p.updated_ip program_view_updated_ip,	
	bpd.budget_plan_seq,	
	bpd.seq AS budgetplandetail_seq,
	bpd.program_budget_seq AS program_budget_seq,
	CASE WHEN y.classification = 0 THEN cc_program_budget.name 
	     WHEN y.classification = 1 THEN '장학금'
		 ELSE '' END AS program_budget_name,
	y.total_amount,
	--bpd.budget_amount AS program_budget_amount,	
	CASE WHEN y.classification = 0 THEN bpd.budget_amount
 	     WHEN y.classification = 1 THEN (select bpd.budget_amount 
			  from budgetplandetail bpd, budgetplan bp 
              where bpd.budget_plan_seq = bp.seq
			  and program_budget_seq = 205 and p.annual_seq = bp.annual_seq AND p.university_seq = bp.university_seq AND p.course_seq = bp.course_seq) 
    	ELSE 0 
	END AS program_budget_amount,
	y.program_report_seq,
	y.report_type,
	CASE WHEN y.classification =1 THEN '장학금' 
	     ELSE CASE WHEN y.degree IS NOT NULL AND y.report_type =0 THEN '중간' || y.degree || '차'
		           WHEN y.degree IS NOT NULL AND y.report_type =1 THEN '최종'
		           ELSE '' END
	END report_type_name,
	y.degree degree,
	y.program_content,	
	coalesce(y.seq,0,y.seq) detail_seq,
	coalesce(y.detail_no,0,y.detail_no) detail_no,
	coalesce(y.name, '', y.name) detail_name,	
	y.type AS detail_type,
	y.type_name AS detail_type_name,
	y.organization AS award_apply_organization,
    y.apply_name AS award_apply_name,
    y.apply_phone AS award_apply_phone,
    y.award_apply_status,	
	y.award_apply_status_name,	
    y.university_name AS award_apply_detail_university_name,
    y.course_name AS award_apply_detail_course_name,
    y.department_name AS award_apply_detail_department_name,
    y.student_name AS award_apply_detail_student_name,
    y.student_no AS award_apply_detail_student_no,
    y.phone AS award_apply_detail_phone,
    y.email AS award_apply_detail_email,
    y.bank AS award_apply_detail_bank,
    y.account AS award_apply_detail_account,
	CASE WHEN y.classification IS NOT NULL THEN y.gub
	     ELSE 'program'	          
	END gub,
	CASE WHEN y.gub IS NULL OR y.gub='' THEN '프로그램'
	     WHEN y.gub = 'program' THEN '프로그램'
	     WHEN y.gub = 'award' THEN '장학금'
	     ELSE ''
	END gub_name,
	CASE WHEN y.classification IS NOT NULL THEN y.classification
	     ELSE 0 
	END classification,    	
	CASE WHEN y.classification IS NOT NULL THEN y.classificationName
	     ELSE '' 
	END classification_name,			
	y.budget_seq,
	y.budget_name,
	--y.total_count,
	CASE WHEN y.classification = 1 THEN y.total_count
		 ELSE (select count(pa.seq) 
		       from programapply pa
			   where pa.program_seq = p.seq 
			   and (pa.apply_kind=0 or pa.apply_kind=1)) 
    END AS total_count,
	y.amount,
	y.data_cnt program_view_data
FROM program p
     LEFT JOIN annual a ON p.annual_seq = a.seq
	 LEFT JOIN university u ON p.university_seq = u.seq
	 LEFT JOIN course c ON p.course_seq = c.seq	 
	 LEFT JOIN (select seq, name, id from commoncode where class_code='1' and middle_code='p006' and detail_code<>'******' ) cc_program_status ON p.program_status = cc_program_status.id::Integer
	 LEFT JOIN staff s ON p.staff_seq = s.seq
	 LEFT JOIN staff s2 ON p.approve_staff_seq = s2.seq	 
	 LEFT JOIN staff s3 ON p.receipt_staff_seq = s3.seq	 
     LEFT JOIN budgetplandetail bpd ON p.budgetplandetail_seq = bpd.seq
     LEFT JOIN budgetplan bp ON bp.seq = bpd.budget_plan_seq  --AND bp.status=1
	 LEFT JOIN commoncode cc_program_budget ON bpd.program_budget_seq = cc_program_budget.seq
	 LEFT JOIN commoncode cc_program_cooperation ON p.program_cooperation_seq = cc_program_cooperation.seq
	 LEFT JOIN commoncode cc_program_classification ON p.program_classification_seq = cc_program_classification.seq
	 LEFT JOIN commoncode cc_businessprogram ON p.business_program_seq = cc_businessprogram.seq
	 LEFT JOIN commoncode cc_program_bottom ON p.program_parent_seq = cc_program_bottom.seq
	 LEFT JOIN commoncode cc_program_top ON cc_program_bottom.parent_common_seq = cc_program_top.seq
	 LEFT JOIN commoncode cc_program_business ON cc_program_top.parent_common_seq = cc_program_business.seq
     LEFT JOIN ( 
		SELECT  'program'::text AS gub,
		    prc.seq,
		    (ROW_NUMBER() OVER(PARTITION BY prc.programreport_seq ORDER BY prc.seq )) AS detail_no,
            prc.name,
		    0 "type",
		    '' type_name,
            pr.program_seq,
            pr.seq program_report_seq,
		    pr.report_type,
		    pr.degree,
		    pr.program_content,
		    0 classification,
		    '비장학금' classificationName,
		    prc.budget_seq,
		    cc.name budget_name,
		    (select sum(prc1.amount) from programreportcost prc1 where prc1.programreport_seq =pr.seq ) total_amount,
		   (select count(*) 
			from programapply pa, program p1 
			where pa.program_seq = p1.seq 
			and (pa.apply_kind=0 or pa.apply_kind=1) 
			and p1.seq=p2.seq) total_count,
            --(prc.amount * 1000) amount,
            prc.amount amount,
            (select   count(prf.seq) 		
 			from programreportfile prf
 			where prf.program_report_seq = pr.seq) data_cnt,
		    '' 
            '' organization,
            '' apply_name,
            '' apply_phone,
            0 award_apply_status, 
		    '' award_apply_status_name, 
            '' university_name,
            '' course_name,
            '' department_name,
            '' student_name,
            '' student_no,
            '' phone,
            '' email,
            '' bank,
            '' account		    
           FROM programreportcost prc
		   LEFT OUTER JOIN programreport pr ON pr.seq=prc.programreport_seq
		 LEFT OUTER JOIN program p2 ON pr.program_seq=p2.seq
		   LEFT OUTER JOIN commoncode cc ON prc.budget_seq = cc.seq		 		   
      UNION ALL
		  SELECT 
		    'award'::text AS gub,
		    MAX(aa.seq) seq,
		    (ROW_NUMBER() OVER(PARTITION BY aa.program_seq)) AS detail_no,
            MAX(aa.name) "name",                
		    MAX(aa.type) "type",    
		    MAX(cc3.name) type_name,
            aa.program_seq,	
		    0 program_report_seq,
		    99 report_type,
		    99 degree,
		    '' program_content,
		    1 classification,
		    '장학금' classificationName,
		    0 budget_seq,
		    '장학금' budget_name,
		 	(select sum(aad1.amount) 
			from awardapplydetail aad1, awardapply aa1 
			where aad1.awardapply_seq = aa1.seq
			and aa1.status = 5 and aa1.program_seq =aa.program_seq ) total_amount, 
			count(aad.*) total_count,
			--(select count(*) from awardapplydetail aad1, awardapply aa1 where aad1.awardapply_seq = aa1.seq and aa1.seq=aa.seq ) total_count2,
			sum(aad.amount) amount,
			--(select sum(amount) from awardapplydetail aad1, awardapply aa1 where aad1.awardapply_seq = aa1.seq and aa1.seq=aa.seq ) amount2,
			(select count(aaf.seq) 			
 			from award_applyfile aaf, awardapply aa2
 			where aaf.awardapply_seq=aa2.seq
			and aa2.program_seq = aa.program_seq 			
			) data_cnt,
            MAX(aa.organization) organization,
            MAX(aa.apply_name) apply_name,
            MAX(aa.apply_phone) apply_phone,
            MAX(aa.status) award_apply_status, 
		    MAX(cc.name) award_apply_status_name, 
            '' university_name,
            '' course_name,
            '' department_name,
            '' student_name,
            '' student_no,
            '' phone,
            '' email,
            '' bank,
            '' account
           FROM awardapply aa
		   LEFT OUTER JOIN awardapplydetail aad ON aa.seq = aad.awardapply_seq
		   LEFT JOIN (select seq, name, id from commoncode where class_code='1' and middle_code='p006' and detail_code<>'******' ) cc ON aa.status = cc.id::Integer
		   LEFT JOIN (select seq, name, id from commoncode where class_code='1' and middle_code='0014' and detail_code<>'******' ) cc3 ON aa.type = cc3.id::Integer
		   GROUP BY aa.program_seq
		   --GROUP BY aa.seq, aa.name, aa.program_seq,aa.organization,aa.apply_name,aa.apply_phone,aa.status, cc.name
		 ORDER BY program_seq, report_type, degree, classification, budget_name			   
			   ) y 
	ON p.seq = y.program_seq;
	
	
ALTER TABLE public.program_award_summary_view
    OWNER TO postgres;
    
    
/******************************************************************************/

--프로그램 레포트별 요약,   장학금 요약 view 테이블 삭제(jpa 자동 생성 테이블)
DROP VIEW IF EXISTS public.program_report_award_summary_view ;

--프로그램 레포트별 요약,  장학금 요약 view 테이블 삭제(jpa 자동 생성 테이블)
DROP VIEW IF EXISTS public.program_report_award_summary_view ;



CREATE OR REPLACE VIEW public.program_report_award_summary_view
 AS
 SELECT 
    (ROW_NUMBER() OVER()) AS seq,
	p.seq program_view_program_seq,
    p.id program_view_id,
    p.name program_view_name,
    p.name_en program_view_name_en,    
    p.annual_seq program_view_annual_seq,
	a.name program_view_annual_name,
	p.university_seq program_view_university_seq,
	u.id program_view_university_code,
	u.name program_view_university_name,
	p.course_seq program_view_course_seq,
	c.id program_view_course_code,
	c.name program_view_course_name,
	--p.department_seq program_view_department_seq,
	--d.name program_view_department_name,
	--d.kind program_view_department_kind_code,
	--p.name program_view_department_kind_name,
	p.schedule_start_date,
	p.schedule_end_date,
	to_char(p.schedule_start_date, 'yyyy-MM-dd') || '~' || to_char(p.schedule_end_date, 'yyyy-MM-dd') program_period,
	p.program_code program_view_program_code,
	p.program_status program_view_program_status_code,
	cc_program_status.name program_view_program_status_name,
	p.apply_date program_view_apply_date,
	p.staff_seq program_view_staff_seq,
	s.name program_view_staff_name,	
	p.approve_date program_view_aprove_date,
	p.approve_staff_seq program_view_approve_staff_seq,
	s2.name program_view_approve_staff_name,
	p.approve_description program_view_approve_description,
	p.receipt_date program_view_receipt_date,
	p.receipt_date_seq program_view_receipt_date_seq,
	to_char(p.receipt_date, 'yyMMdd') || LPAD(p.receipt_date_seq::text, 3, '0') program_view_receipt_date_seq_string,
	p.receipt_staff_seq program_view_receipt_staff_seq,
	s3.name program_view_receipt_staff_name,
	p.receipt_description program_view_receipt_description,	
	p.member_count,
	p.relation_name,
	p.program_cooperation_seq,
	CASE WHEN p.cooperation_name IS NOT NULL AND p.cooperation_name <> '' THEN p.cooperation_name
	     ELSE cc_program_cooperation.name 
	END cooperation_name,
    p.program_classification_seq,
    cc_program_classification.name program_classification_name,
    p.business_program_seq,
    cc_businessprogram.name business_program_name,		
    cc_program_business.seq program_business_seq,
	cc_program_business.id program_business_id,
    cc_program_business.name program_business_name,
	cc_program_top.seq program_top_seq,
	cc_program_top.id program_top_id,
    cc_program_top.name program_top_name,
	cc_program_bottom.seq program_bottom_seq,
	cc_program_bottom.id program_bottom_id,
    cc_program_bottom.name program_bottom_name,	
	cc_program_top.id || cc_program_bottom.id program_tom_and_bottom_id,
	p.etc_participant,
	0 statisfaction_count,
	0 report_count,
	p.note program_view_note, 
	p.use_class program_view_use_class,
	p.inserted program_view_inserted,
	p.inserted_id program_view_inserted_id,
	p.inserted_ip program_view_inserted_ip,
	p.updated program_view_updated,
	p.updated_id program_view_updated_id,
	p.updated_ip program_view_updated_ip,	
	bpd.budget_plan_seq,	
	bpd.seq AS budgetplandetail_seq,
	bpd.program_budget_seq AS program_budget_seq,
	CASE WHEN y.classification = 0 THEN cc_program_budget.name 
	     WHEN y.classification = 1 THEN '장학금'
		 ELSE '' END AS program_budget_name,	
	y.total_amount,
	--bpd.budget_amount AS program_budget_amount,
	CASE WHEN y.classification = 0 THEN bpd.budget_amount
 	     WHEN y.classification = 1 THEN (select bpd.budget_amount 
			  from budgetplandetail bpd, budgetplan bp 
              where bpd.budget_plan_seq = bp.seq
			  and program_budget_seq = 205 and p.annual_seq = bp.annual_seq AND p.university_seq = bp.university_seq AND p.course_seq = bp.course_seq) 
    	ELSE 0 
	END AS program_budget_amount,
	y.program_report_seq,
	y.report_type,
	CASE WHEN y.classification =1 THEN '장학금' 
	     ELSE CASE WHEN y.degree IS NOT NULL AND y.report_type =0 THEN '중간' || y.degree || '차'
		           WHEN y.degree IS NOT NULL AND y.report_type =1 THEN '최종'
		           ELSE '' END
	END report_type_name,
	y.degree degree,
	y.program_content,	
	coalesce(y.seq,0,y.seq) detail_seq,
	coalesce(y.detail_no,0,y.detail_no) detail_no,
	coalesce(y.name, '', y.name) detail_name,	
	y.type AS detail_type,
	y.type_name AS detail_type_name,
	y.organization AS award_apply_organization,
    y.apply_name AS award_apply_name,
    y.apply_phone AS award_apply_phone,
    y.award_apply_status,	
	y.award_apply_status_name,	
    y.university_name AS award_apply_detail_university_name,
    y.course_name AS award_apply_detail_course_name,
    y.department_name AS award_apply_detail_department_name,
    y.student_name AS award_apply_detail_student_name,
    y.student_no AS award_apply_detail_student_no,
    y.phone AS award_apply_detail_phone,
    y.email AS award_apply_detail_email,
    y.bank AS award_apply_detail_bank,
    y.account AS award_apply_detail_account,
	CASE WHEN y.classification IS NOT NULL THEN y.gub
	     ELSE 'program'	          
	END gub,
	CASE WHEN y.gub IS NULL OR y.gub='' THEN '프로그램'
	     WHEN y.gub = 'program' THEN '프로그램'
	     WHEN y.gub = 'award' THEN '장학금'
	     ELSE ''
	END gub_name,
	CASE WHEN y.classification IS NOT NULL THEN y.classification
	     ELSE 0 
	END classification,    	
	CASE WHEN y.classification IS NOT NULL THEN y.classificationName
	     ELSE '' 
	END classification_name,			
	y.budget_seq,
	y.budget_name,
	--y.total_count,
	CASE WHEN y.classification = 1 THEN y.total_count
		 ELSE (select count(pa.seq) 
		       from programapply pa
			   where pa.program_seq = p.seq 
			   and (pa.apply_kind=0 or pa.apply_kind=1)) 
    END AS total_count,
	y.amount,
	y.data_cnt program_view_data
FROM program p
     LEFT JOIN annual a ON p.annual_seq = a.seq
	 LEFT JOIN university u ON p.university_seq = u.seq
	 LEFT JOIN course c ON p.course_seq = c.seq	 
	 LEFT JOIN (select seq, name, id from commoncode where class_code='1' and middle_code='p006' and detail_code<>'******' ) cc_program_status ON p.program_status = cc_program_status.id::Integer
	 LEFT JOIN staff s ON p.staff_seq = s.seq
	 LEFT JOIN staff s2 ON p.approve_staff_seq = s2.seq	 
	 LEFT JOIN staff s3 ON p.receipt_staff_seq = s3.seq	 
     LEFT JOIN budgetplandetail bpd ON p.budgetplandetail_seq = bpd.seq
     LEFT JOIN budgetplan bp ON bp.seq = bpd.budget_plan_seq  --AND bp.status=1
	 LEFT JOIN commoncode cc_program_budget ON bpd.program_budget_seq = cc_program_budget.seq
	 LEFT JOIN commoncode cc_program_cooperation ON p.program_cooperation_seq = cc_program_cooperation.seq
	 LEFT JOIN commoncode cc_program_classification ON p.program_classification_seq = cc_program_classification.seq
	 LEFT JOIN commoncode cc_businessprogram ON p.business_program_seq = cc_businessprogram.seq
	 LEFT JOIN commoncode cc_program_bottom ON p.program_parent_seq = cc_program_bottom.seq
	 LEFT JOIN commoncode cc_program_top ON cc_program_bottom.parent_common_seq = cc_program_top.seq
	 LEFT JOIN commoncode cc_program_business ON cc_program_top.parent_common_seq = cc_program_business.seq
     LEFT JOIN ( 
		SELECT  'program'::text AS gub,
			MAX(prc.seq) seq,
		    (ROW_NUMBER() OVER(PARTITION BY pr.program_seq, pr.seq )) AS detail_no,
			MAX(prc.name) "name",              
		    0 "type",
		    '' type_name,
            pr.program_seq,
            pr.seq program_report_seq,
		    pr.report_type,
		    pr.degree,
		    pr.program_content,
		    0 classification,
		    '비장학금' classificationName,
		    1 budget_seq,
		    '비장학금 합계' budget_name,
		    (select sum(prc1.amount) from programreportcost prc1 where prc1.programreport_seq =pr.seq ) total_amount,
			/*
		    (select count(*) 
			from programapply pa, program p1 
			where pa.program_seq = p1.seq 
			and pa.program_seq=p1.seq and (pa.apply_kind=0 or pa.apply_kind=1) 
			and p1.seq=p2.seq) total_count,
			*/            
			(select count(*) 
			from programapply pa, program p1 
			where pa.program_seq = p1.seq 
			and (pa.apply_kind=0 or pa.apply_kind=1) 
			) total_count,
			--(sum(prc.amount) * 1000) amount,
            sum(prc.amount) amount,
            (select   count(prf.seq) 		
 			from programreportfile prf
 			where prf.program_report_seq = pr.seq) data_cnt,
		    '' 
            '' organization,
            '' apply_name,
            '' apply_phone,
            0 award_apply_status, 
		    '' award_apply_status_name, 
            '' university_name,
            '' course_name,
            '' department_name,
            '' student_name,
            '' student_no,
            '' phone,
            '' email,
            '' bank,
            '' account		    
           FROM programreportcost prc
		   LEFT OUTER JOIN programreport pr ON pr.seq=prc.programreport_seq
		   LEFT OUTER JOIN program p2 ON pr.program_seq=p2.seq
		   LEFT OUTER JOIN commoncode cc ON prc.budget_seq = cc.seq		
		   GROUP BY pr.program_seq, pr.seq, pr.report_type, pr.degree, pr.program_content	 		   
      UNION ALL
		  SELECT 
		    'award'::text AS gub,
		    MAX(aa.seq) seq,
		    (ROW_NUMBER() OVER(PARTITION BY aa.program_seq)) AS detail_no,
            MAX(aa.name) "name",                
		    MAX(aa.type) "type",    
		    MAX(cc3.name) type_name,
            aa.program_seq,	
		    0 program_report_seq,
		    99 report_type,
		    99 degree,
		    '' program_content,
		    1 classification,
		    '장학금' classificationName,
		    0 budget_seq,
		    '장학금' budget_name,
		    (select sum(aad1.amount) 
			from awardapplydetail aad1, awardapply aa1 
			where aad1.awardapply_seq = aa1.seq
			and aa1.status = 5 and aa1.program_seq =aa.program_seq ) total_amount, 
			count(aad.*) total_count,
			--(select count(*) from awardapplydetail aad1, awardapply aa1 where aad1.awardapply_seq = aa1.seq and aa1.seq=aa.seq ) total_count2,
			sum(aad.amount) amount,
			--(select sum(amount) from awardapplydetail aad1, awardapply aa1 where aad1.awardapply_seq = aa1.seq and aa1.seq=aa.seq ) amount2,
			(select count(aaf.seq) 			
 			from award_applyfile aaf, awardapply aa2
 			where aaf.awardapply_seq=aa2.seq
			and aa2.program_seq = aa.program_seq 			
			) data_cnt,
            MAX(aa.organization) organization,
            MAX(aa.apply_name) apply_name,
            MAX(aa.apply_phone) apply_phone,
            MAX(aa.status) award_apply_status, 
		    MAX(cc.name) award_apply_status_name, 
            '' university_name,
            '' course_name,
            '' department_name,
            '' student_name,
            '' student_no,
            '' phone,
            '' email,
            '' bank,
            '' account
           FROM awardapply aa
		   LEFT OUTER JOIN awardapplydetail aad ON aa.seq = aad.awardapply_seq
		   LEFT JOIN (select seq, name, id from commoncode where class_code='1' and middle_code='p006' and detail_code<>'******' ) cc ON aa.status = cc.id::Integer
		   LEFT JOIN (select seq, name, id from commoncode where class_code='1' and middle_code='0014' and detail_code<>'******' ) cc3 ON aa.type = cc3.id::Integer
		   GROUP BY aa.program_seq
		   --GROUP BY aa.seq, aa.name, aa.program_seq,aa.organization,aa.apply_name,aa.apply_phone,aa.status, cc.name
		 ORDER BY program_seq, report_type, degree, classification, budget_name			   
			   ) y 
	ON p.seq = y.program_seq;
	
	
	
	
ALTER TABLE public.program_report_award_summary_view
    OWNER TO postgres;
    
/******************************************************************************/    

--프로그램 view 테이블 삭제(jpa 자동 생성 테이블)
DROP TABLE IF EXISTS public.program_view ;


--프로그램 view 삭제
DROP VIEW IF EXISTS public.program_view ;

--프로그램 view 생성
CREATE OR REPLACE VIEW public.program_view
 AS
 SELECT 
    (ROW_NUMBER() OVER()) AS seq,
	p.seq program_view_program_seq,
    p.id program_view_id,
    p.name program_view_name,
    p.name_en program_view_name_en,    
    p.annual_seq program_view_annual_seq,
	a.name program_view_annual_name,
	p.university_seq program_view_university_seq,
	u.id program_view_university_code,
	u.name program_view_university_name,
	p.course_seq program_view_course_seq,
	c.id program_view_course_code,
	c.name program_view_course_name,
	--p.department_seq program_view_department_seq,
	--d.name program_view_department_name,
	--d.kind program_view_department_kind_code,
	--p.name program_view_department_kind_name,
	p.schedule_start_date,
	p.schedule_end_date,
	to_char(p.schedule_start_date, 'yyyy-MM-dd') || '~' || to_char(p.schedule_end_date, 'yyyy-MM-dd') program_period,
	p.program_code program_view_program_code,
	p.program_status program_view_program_status_code,
	cc_program_status.name program_view_program_status_name,
	p.apply_date program_view_apply_date,
	p.staff_seq program_view_staff_seq,
	s.name program_view_staff_name,	
	p.approve_date program_view_aprove_date,
	p.approve_staff_seq program_view_approve_staff_seq,
	s2.name program_view_approve_staff_name,
	p.approve_description program_view_approve_description,
	p.receipt_date program_view_receipt_date,
	p.receipt_date_seq program_view_receipt_date_seq,
	to_char(p.receipt_date, 'yyMMdd') || LPAD(p.receipt_date_seq::text, 3, '0') program_view_receipt_date_seq_string,
	p.receipt_staff_seq program_view_receipt_staff_seq,
	s3.name program_view_receipt_staff_name,
	p.receipt_description program_view_receipt_description,	
	p.member_count,
	p.relation_name,
	p.program_cooperation_seq,
	CASE WHEN p.cooperation_name IS NOT NULL AND p.cooperation_name <> '' THEN p.cooperation_name
	     ELSE cc_program_cooperation.name 
	END cooperation_name,
    p.program_classification_seq,
    cc_program_classification.name program_classification_name,
    p.business_program_seq,
    cc_businessprogram.name business_program_name,		
    cc_program_business.seq program_business_seq,
	cc_program_business.id program_business_id,
    cc_program_business.name program_business_name,
	cc_program_top.seq program_top_seq,
	cc_program_top.id program_top_id,
    cc_program_top.name program_top_name,
	cc_program_bottom.seq program_bottom_seq,
	cc_program_bottom.id program_bottom_id,
    cc_program_bottom.name program_bottom_name,		
	cc_program_top.id || cc_program_bottom.id program_tom_and_bottom_id,
	p.etc_participant,
	0 statisfaction_count,
	0 report_count,
	p.note program_view_note, 
	p.use_class program_view_use_class,
	p.inserted program_view_inserted,
	p.inserted_id program_view_inserted_id,
	p.inserted_ip program_view_inserted_ip,
	p.updated program_view_updated,
	p.updated_id program_view_updated_id,
	p.updated_ip program_view_updated_ip,	
	bpd.budget_plan_seq,	
	bpd.seq AS budgetplandetail_seq,
	bpd.program_budget_seq AS program_budget_seq,
	CASE WHEN y.classification = 0 THEN cc_program_budget.name 
	     WHEN y.classification = 1 THEN '장학금'
		 ELSE '' END AS program_budget_name,	
    y.total_amount,
	--bpd.budget_amount AS program_budget_amount,
	CASE WHEN y.classification = 0 THEN bpd.budget_amount
 	     WHEN y.classification = 1 THEN (select bpd.budget_amount 
			  from budgetplandetail bpd, budgetplan bp 
              where bpd.budget_plan_seq = bp.seq
			  and program_budget_seq = 205 and p.annual_seq = bp.annual_seq AND p.university_seq = bp.university_seq AND p.course_seq = bp.course_seq) 
    	ELSE 0 
	END AS program_budget_amount,
	y.program_report_seq,
	y.report_type,
	CASE WHEN y.classification =1 THEN '장학금' 
	     ELSE CASE WHEN y.degree IS NOT NULL AND y.report_type =0 THEN '중간' || y.degree || '차'
		           WHEN y.degree IS NOT NULL AND y.report_type =1 THEN '최종'
		           ELSE '' END
	END report_type_name,
	CASE WHEN y.degree IS NOT NULL THEN y.degree
	     ELSE 0
	END degree,	
	y.program_content,
	coalesce(y.seq,0,y.seq) detail_seq,
	coalesce(y.detail_no,0,y.detail_no) detail_no,
	coalesce(y.name, '', y.name) detail_name,	
	y.type AS detail_type,
	y.type_name AS detail_type_name,	
	y.organization AS award_apply_organization,
    y.apply_name AS award_apply_name,
    y.apply_phone AS award_apply_phone,
    y.award_apply_status,	
	y.award_apply_status_name,	
    y.university_name AS award_apply_detail_university_name,
    y.course_name AS award_apply_detail_course_name,
    y.department_name AS award_apply_detail_department_name,
    y.student_name AS award_apply_detail_student_name,
    y.student_no AS award_apply_detail_student_no,
    y.phone AS award_apply_detail_phone,
    y.email AS award_apply_detail_email,
    y.bank AS award_apply_detail_bank,
    y.account AS award_apply_detail_account,
	CASE WHEN y.classification IS NOT NULL THEN y.gub
	     ELSE 'program'	          
	END gub,
	CASE WHEN y.gub IS NULL OR y.gub='' THEN '프로그램'
	     WHEN y.gub = 'program' THEN '프로그램'
	     WHEN y.gub = 'award' THEN '장학금'
	     ELSE ''
	END gub_name,
	CASE WHEN y.classification IS NOT NULL THEN y.classification
	     ELSE 0 
	END classification,    	
	CASE WHEN y.classification IS NOT NULL THEN y.classificationName
	     ELSE '' 
	END classification_name,
	y.budget_seq,
	y.budget_name,
	--y.total_count,
	CASE WHEN y.classification = 1 THEN y.total_count
		 ELSE (select count(pa.seq) 
		       from programapply pa
			   where pa.program_seq = p.seq 
			   and (pa.apply_kind=0 or pa.apply_kind=1)) 
    END AS total_count,
	y.amount,
	y.data_cnt program_view_data
FROM program p
     LEFT JOIN annual a ON p.annual_seq = a.seq
	 LEFT JOIN university u ON p.university_seq = u.seq
	 LEFT JOIN course c ON p.course_seq = c.seq	 
	 LEFT JOIN (select seq, name, id from commoncode where class_code='1' and middle_code='p006' and detail_code<>'******' ) cc_program_status ON p.program_status = cc_program_status.id::Integer
	 LEFT JOIN staff s ON p.staff_seq = s.seq
	 LEFT JOIN staff s2 ON p.approve_staff_seq = s2.seq	 
	 LEFT JOIN staff s3 ON p.receipt_staff_seq = s3.seq	 
     LEFT JOIN budgetplandetail bpd ON p.budgetplandetail_seq = bpd.seq
     LEFT JOIN budgetplan bp ON bp.seq = bpd.budget_plan_seq --AND bp.status=1
	 LEFT JOIN commoncode cc_program_budget ON bpd.program_budget_seq = cc_program_budget.seq
	 LEFT JOIN commoncode cc_program_cooperation ON p.program_cooperation_seq = cc_program_cooperation.seq
	 LEFT JOIN commoncode cc_program_classification ON p.program_classification_seq = cc_program_classification.seq
	 LEFT JOIN commoncode cc_businessprogram ON p.business_program_seq = cc_businessprogram.seq
	 LEFT JOIN commoncode cc_program_bottom ON p.program_parent_seq = cc_program_bottom.seq
	 LEFT JOIN commoncode cc_program_top ON cc_program_bottom.parent_common_seq = cc_program_top.seq
	 LEFT JOIN commoncode cc_program_business ON cc_program_top.parent_common_seq = cc_program_business.seq
     LEFT JOIN ( 
		SELECT  'program'::text AS gub,
		    prc.seq,
    		(ROW_NUMBER() OVER(PARTITION BY prc.programreport_seq ORDER BY prc.seq )) AS detail_no,            
            prc.name,
		 	0 "type",
		    '' type_name,
            pr.program_seq,
            pr.seq program_report_seq,
		    pr.report_type,
		    pr.degree,
		    pr.program_content,
		    0 classification,
		    '비장학금' classificationName,
		    prc.budget_seq,
		    cc.name budget_name,
		    (select sum(prc1.amount) from programreportcost prc1 where prc1.programreport_seq =pr.seq ) total_amount,
		   (select count(*) 
			from programapply pa, program p1 
			where pa.program_seq = p1.seq 
			and (pa.apply_kind=0 or pa.apply_kind=1) 
			and p1.seq=p2.seq) total_count,
            --(prc.amount * 1000) amount,
            prc.amount amount,
		    (select   count(prf.seq) 		
 			from programreportfile prf
 			where prf.program_report_seq = pr.seq) data_cnt,
            '' organization,
            '' apply_name,
            '' apply_phone,
            0 award_apply_status, 
		    '' award_apply_status_name, 
            '' university_name,
            '' course_name,
            '' department_name,
            '' student_name,
            '' student_no,
            '' phone,
            '' email,
            '' bank,
            '' account            
           FROM programreportcost prc
		 LEFT OUTER JOIN programreport pr ON pr.seq=prc.programreport_seq
		 LEFT OUTER JOIN program p2 ON pr.program_seq=p2.seq
		 LEFT OUTER JOIN commoncode cc ON prc.budget_seq = cc.seq		 		   
      UNION ALL
		  SELECT 
		    'award'::text AS gub,
		    aa.seq,
		    (ROW_NUMBER() OVER(PARTITION BY aa.program_seq ORDER BY aa.seq)) AS detail_no,
            aa.name,   
		    aa.type,
		    cc.name type_name,
            aa.program_seq,	
		    0 program_report_seq,
		    99 report_type,
		    99 degree,
		    '' program_content,
		    aad.classification,
		    '장학금' classificationName,
		    0 budget_seq,
		    '장학금' budget_name,
		    (select sum(aad1.amount) 
			from awardapplydetail aad1, awardapply aa1 
			where aad1.awardapply_seq = aa1.seq
			and aa1.status = 5 and aa1.program_seq =aa.program_seq ) total_amount, 
		    --0 total_count,
		   (select count(*) 
			from awardapplydetail aad1, awardapply aa1 where aad1.awardapply_seq = aa1.seq and aa1.seq=aa.seq ) total_count,
            aad.amount,
            (select count(aaf.seq) 			
 			from award_applyfile aaf
 			where aaf.awardapply_seq = aa.seq 			
			) data_cnt,
            aa.organization,
            aa.apply_name,
            aa.apply_phone,
            aa.status award_apply_status, 
		    cc.name award_apply_status_name, 
            aad.university_name,
            aad.course_name,
            aad.department_name,
            aad.student_name,
            aad.student_no,
            aad.phone,
            aad.email,
            aad.bank,
            aad.account
           FROM awardapply aa
		 LEFT OUTER JOIN awardapplydetail aad ON aa.seq = aad.awardapply_seq
		 LEFT JOIN (select seq, name, id from commoncode where class_code='1' and middle_code='p006' and detail_code<>'******' ) cc ON aa.status = cc.id::Integer
		 LEFT JOIN (select seq, name, id from commoncode where class_code='1' and middle_code='0014' and detail_code<>'******' ) cc3 ON aa.type = cc3.id::Integer
		 ORDER BY program_seq, report_type, degree, classification, budget_name			   
			   ) y 
	ON p.seq = y.program_seq;


ALTER TABLE public.program_view
    OWNER TO postgres;
    

/******************************************************************************/    
    
--프로그램, 장학금여부별 요약 view 테이블 삭제(jpa 자동 생성 테이블)
DROP VIEW IF EXISTS public.program_all_summary_view ;

--프로그램, 장학금여부별 요약 view 테이블 삭제(jpa 자동 생성 테이블)
DROP VIEW IF EXISTS public.program_all_summary_view ;


CREATE OR REPLACE VIEW public.program_all_summary_view
 AS
 SELECT 
    (ROW_NUMBER() OVER()) AS seq,
	p.seq program_view_program_seq,
    p.id program_view_id,
    p.name program_view_name,
    p.name_en program_view_name_en,    
    p.annual_seq program_view_annual_seq,
	a.name program_view_annual_name,
	p.university_seq program_view_university_seq,
	u.id program_view_university_code,
	u.name program_view_university_name,
	p.course_seq program_view_course_seq,
	c.id program_view_course_code,
	c.name program_view_course_name,
	--p.department_seq program_view_department_seq,
	--d.name program_view_department_name,
	--d.kind program_view_department_kind_code,
	--p.name program_view_department_kind_name,
	p.schedule_start_date,
	p.schedule_end_date,
	to_char(p.schedule_start_date, 'yyyy-MM-dd') || '~' || to_char(p.schedule_end_date, 'yyyy-MM-dd') program_period,
	p.program_code program_view_program_code,
	p.program_status program_view_program_status_code,
	cc_program_status.name program_view_program_status_name,
	p.apply_date program_view_apply_date,
	p.staff_seq program_view_staff_seq,
	s.name program_view_staff_name,	
	p.approve_date program_view_aprove_date,
	p.approve_staff_seq program_view_approve_staff_seq,
	s2.name program_view_approve_staff_name,
	p.approve_description program_view_approve_description,
	p.receipt_date program_view_receipt_date,
	p.receipt_date_seq program_view_receipt_date_seq,
	to_char(p.receipt_date, 'yyMMdd') || LPAD(p.receipt_date_seq::text, 3, '0') program_view_receipt_date_seq_string,
	p.receipt_staff_seq program_view_receipt_staff_seq,
	s3.name program_view_receipt_staff_name,
	p.receipt_description program_view_receipt_description,	
	p.member_count,
	p.relation_name,
	p.program_cooperation_seq,
	CASE WHEN p.cooperation_name IS NOT NULL AND p.cooperation_name <> '' THEN p.cooperation_name
	     ELSE cc_program_cooperation.name 
	END cooperation_name,
    p.program_classification_seq,
    cc_program_classification.name program_classification_name,
    p.business_program_seq,
    cc_businessprogram.name business_program_name,		
    cc_program_business.seq program_business_seq,
	cc_program_business.id program_business_id,
    cc_program_business.name program_business_name,
	cc_program_top.seq program_top_seq,
	cc_program_top.id program_top_id,
    cc_program_top.name program_top_name,
	cc_program_bottom.seq program_bottom_seq,
	cc_program_bottom.id program_bottom_id,
    cc_program_bottom.name program_bottom_name,	
	cc_program_top.id || cc_program_bottom.id program_tom_and_bottom_id,
	p.etc_participant,
	0 statisfaction_count,
	0 report_count,
	p.note program_view_note, 
	p.use_class program_view_use_class,
	p.inserted program_view_inserted,
	p.inserted_id program_view_inserted_id,
	p.inserted_ip program_view_inserted_ip,
	p.updated program_view_updated,
	p.updated_id program_view_updated_id,
	p.updated_ip program_view_updated_ip,	
	bpd.budget_plan_seq,	
	bpd.seq AS budgetplandetail_seq,
	bpd.program_budget_seq AS program_budget_seq,
	 	CASE WHEN y.classification = 0 THEN cc_program_budget.name 
	     WHEN y.classification = 1 THEN '장학금'
		 ELSE '' END AS program_budget_name,	
    y.total_amount,
	--bpd.budget_amount AS program_budget_amount,
	CASE WHEN y.classification = 0 THEN bpd.budget_amount
 	     WHEN y.classification = 1 THEN (select bpd.budget_amount 
			  from budgetplandetail bpd, budgetplan bp 
              where bpd.budget_plan_seq = bp.seq
			  and program_budget_seq = 205 and p.annual_seq = bp.annual_seq AND p.university_seq = bp.university_seq AND p.course_seq = bp.course_seq) 
    	ELSE 0 
	END AS program_budget_amount,
	y.program_report_seq,
	y.report_type,
	CASE WHEN y.classification =1 THEN '장학금' 
	     ELSE CASE WHEN y.degree IS NOT NULL AND y.report_type =0 THEN '중간' || y.degree || '차'
		           WHEN y.degree IS NOT NULL AND y.report_type =1 THEN '최종'
		           ELSE '' END
	END report_type_name,
	y.degree degree,
	y.program_content,	
	coalesce(y.seq,0,y.seq) detail_seq,
	coalesce(y.detail_no,0,y.detail_no) detail_no,
	coalesce(y.name, '', y.name) detail_name,	
	y.type AS detail_type,
	y.type_name AS detail_type_name,
	y.organization AS award_apply_organization,
    y.apply_name AS award_apply_name,
    y.apply_phone AS award_apply_phone,
    y.award_apply_status,	
	y.award_apply_status_name,	
    y.university_name AS award_apply_detail_university_name,
    y.course_name AS award_apply_detail_course_name,
    y.department_name AS award_apply_detail_department_name,
    y.student_name AS award_apply_detail_student_name,
    y.student_no AS award_apply_detail_student_no,
    y.phone AS award_apply_detail_phone,
    y.email AS award_apply_detail_email,
    y.bank AS award_apply_detail_bank,
    y.account AS award_apply_detail_account,
	CASE WHEN y.classification IS NOT NULL THEN y.gub
	     ELSE 'program'	          
	END gub,
	CASE WHEN y.gub IS NULL OR y.gub='' THEN '프로그램'
	     WHEN y.gub = 'program' THEN '프로그램'
	     WHEN y.gub = 'award' THEN '장학금'
	     ELSE ''
	END gub_name,
	CASE WHEN y.classification IS NOT NULL THEN y.classification
	     ELSE 0 
	END classification,    	
	CASE WHEN y.classification IS NOT NULL THEN y.classificationName
	     ELSE '' 
	END classification_name,		
	y.budget_seq,
	y.budget_name,
	--y.total_count,
	CASE WHEN y.classification = 1 THEN y.total_count
		 ELSE (select count(pa.seq) 
		       from programapply pa
			   where pa.program_seq = p.seq 
			   and (pa.apply_kind=0 or pa.apply_kind=1)) 
    END AS total_count,
	y.amount,
	y.data_cnt program_view_data
FROM program p
     LEFT JOIN annual a ON p.annual_seq = a.seq
	 LEFT JOIN university u ON p.university_seq = u.seq
	 LEFT JOIN course c ON p.course_seq = c.seq	 
	 LEFT JOIN (select seq, name, id from commoncode where class_code='1' and middle_code='p006' and detail_code<>'******' ) cc_program_status ON p.program_status = cc_program_status.id::Integer
	 LEFT JOIN staff s ON p.staff_seq = s.seq
	 LEFT JOIN staff s2 ON p.approve_staff_seq = s2.seq	 
	 LEFT JOIN staff s3 ON p.receipt_staff_seq = s3.seq	 
     LEFT JOIN budgetplandetail bpd ON p.budgetplandetail_seq = bpd.seq
     LEFT JOIN budgetplan bp ON bp.seq = bpd.budget_plan_seq  --AND bp.status=1
	 LEFT JOIN commoncode cc_program_budget ON bpd.program_budget_seq = cc_program_budget.seq
	 LEFT JOIN commoncode cc_program_cooperation ON p.program_cooperation_seq = cc_program_cooperation.seq
	 LEFT JOIN commoncode cc_program_classification ON p.program_classification_seq = cc_program_classification.seq
	 LEFT JOIN commoncode cc_businessprogram ON p.business_program_seq = cc_businessprogram.seq
	 LEFT JOIN commoncode cc_program_bottom ON p.program_parent_seq = cc_program_bottom.seq
	 LEFT JOIN commoncode cc_program_top ON cc_program_bottom.parent_common_seq = cc_program_top.seq
	 LEFT JOIN commoncode cc_program_business ON cc_program_top.parent_common_seq = cc_program_business.seq
     LEFT JOIN ( 
		SELECT  'program'::text AS gub,
			MAX(prc.seq) seq,
		    (ROW_NUMBER() OVER(PARTITION BY pr.program_seq)) AS detail_no,
			MAX(prc.name) "name",              
		    0 "type",
		    '' type_name,
            pr.program_seq,
            MAX(pr.seq) program_report_seq,
		    MAX(pr.report_type) report_type,
			MAX(pr.degree) degree,	
			MAX(pr.program_content) program_content,			    
		    0 classification,
		    '비장학금' classificationName,
		    1 budget_seq,
		    '비장학금 합계' budget_name,    
		    sum(prc.amount) total_amount,
			(select count(*) 
			from programapply pa, program p1 
			where pa.program_seq = p1.seq 
			and (pa.apply_kind=0 or pa.apply_kind=1) 
			) total_count,
			--(sum(prc.amount) * 1000) amount,
            sum(prc.amount) amount,
            ( select   count(prf.seq) 		
 			from programreportfile prf, programreport pr2
 			where prf.program_report_seq = pr2.seq
			and pr2.program_seq = pr.program_seq
		    ) data_cnt,
		    '' 
            '' organization,
            '' apply_name,
            '' apply_phone,
            0 award_apply_status, 
		    '' award_apply_status_name, 
            '' university_name,
            '' course_name,
            '' department_name,
            '' student_name,
            '' student_no,
            '' phone,
            '' email,
            '' bank,
            '' account		    
           FROM programreportcost prc
		   LEFT OUTER JOIN programreport pr ON pr.seq=prc.programreport_seq
		   LEFT OUTER JOIN program p2 ON pr.program_seq=p2.seq
		   LEFT OUTER JOIN commoncode cc ON prc.budget_seq = cc.seq		
		   GROUP BY pr.program_seq		   
      UNION ALL
		  SELECT 
		    'award'::text AS gub,
		    MAX(aa.seq) seq,
		    (ROW_NUMBER() OVER(PARTITION BY aa.program_seq)) AS detail_no,
            MAX(aa.name) "name",                
		    MAX(aa.type) "type",    
		    MAX(cc3.name) type_name,
            aa.program_seq,	
		    0 program_report_seq,
		    99 report_type,
		    99 degree,
		    '' program_content,
		    1 classification,
		    '장학금' classificationName,
		    0 budget_seq,
		    '장학금' budget_name,
		    (select sum(aad1.amount) 
			from awardapplydetail aad1, awardapply aa1 
			where aad1.awardapply_seq = aa1.seq
			and aa1.status = 5 and aa1.program_seq =aa.program_seq ) total_amount, 
			count(aad.*) total_count,
			--(select count(*) from awardapplydetail aad1, awardapply aa1 where aad1.awardapply_seq = aa1.seq and aa1.seq=aa.seq ) total_count2,
			sum(aad.amount) amount,
			--(select sum(amount) from awardapplydetail aad1, awardapply aa1 where aad1.awardapply_seq = aa1.seq and aa1.seq=aa.seq ) amount2,
			(select count(aaf.seq) 			
 			from award_applyfile aaf, awardapply aa2
 			where aaf.awardapply_seq=aa2.seq
			and aa2.program_seq = aa.program_seq 			
			) data_cnt,
            MAX(aa.organization) organization,
            MAX(aa.apply_name) apply_name,
            MAX(aa.apply_phone) apply_phone,
            MAX(aa.status) award_apply_status, 
		    MAX(cc.name) award_apply_status_name, 
            '' university_name,
            '' course_name,
            '' department_name,
            '' student_name,
            '' student_no,
            '' phone,
            '' email,
            '' bank,
            '' account
           FROM awardapply aa
		   LEFT OUTER JOIN awardapplydetail aad ON aa.seq = aad.awardapply_seq
		   LEFT JOIN (select seq, name, id from commoncode where class_code='1' and middle_code='p006' and detail_code<>'******' ) cc ON aa.status = cc.id::Integer
		   LEFT JOIN (select seq, name, id from commoncode where class_code='1' and middle_code='0014' and detail_code<>'******' ) cc3 ON aa.type = cc3.id::Integer
		   GROUP BY aa.program_seq
		   --GROUP BY aa.seq, aa.name, aa.program_seq,aa.organization,aa.apply_name,aa.apply_phone,aa.status, cc.name
		 ORDER BY program_seq, report_type, degree, classification, budget_name			   
			   ) y 
	ON p.seq = y.program_seq;
	
	
ALTER TABLE public.program_all_summary_view
    OWNER TO postgres;
    
    
    