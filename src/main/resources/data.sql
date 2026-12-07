/* 운영데이터 입력 */
--사용자 권한 등급
INSERT INTO public.user_auth_level(user_auth_level_id, name, name_en, rights, note, use_class, inserted, inserted_id, inserted_ip, updated, updated_id, updated_ip)
SELECT 1, '학생', 'Student', '', '', 1, Now(), null, '127.0.0.1', null, null, ''
WHERE NOT EXISTS (SELECT * FROM public.user_auth_level WHERE user_auth_level_id=1)
AND NOT EXISTS (SELECT * FROM public.setting WHERE classification='DB' AND key ='setting' AND attribute1='true');
INSERT INTO public.user_auth_level(user_auth_level_id, name, name_en, rights, note, use_class, inserted, inserted_id, inserted_ip, updated, updated_id, updated_ip)
SELECT 201, '미승인', '', '', '', 1, Now(), null, '127.0.0.1', null, null, ''
WHERE NOT EXISTS (SELECT * FROM public.user_auth_level WHERE user_auth_level_id=201)
AND NOT EXISTS (SELECT * FROM public.setting WHERE classification='DB' AND key ='setting' AND attribute1='true');
INSERT INTO public.user_auth_level(user_auth_level_id, name, name_en, rights, note, use_class, inserted, inserted_id, inserted_ip, updated, updated_id, updated_ip)
SELECT 301, '담당자', '', '', '', 1, Now(), null, '127.0.0.1', null, null, ''
WHERE NOT EXISTS (SELECT * FROM public.user_auth_level WHERE user_auth_level_id=301)
AND NOT EXISTS (SELECT * FROM public.setting WHERE classification='DB' AND key ='setting' AND attribute1='true');
INSERT INTO public.user_auth_level(user_auth_level_id, name, name_en, rights, note, use_class, inserted, inserted_id, inserted_ip, updated, updated_id, updated_ip)
SELECT 501, '트랙관리자', '', '', '', 1, Now(), null, '127.0.0.1', null, null, ''
WHERE NOT EXISTS (SELECT * FROM public.user_auth_level WHERE user_auth_level_id=501)
AND NOT EXISTS (SELECT * FROM public.setting WHERE classification='DB' AND key ='setting' AND attribute1='true');
INSERT INTO public.user_auth_level(user_auth_level_id, name, name_en, rights, note, use_class, inserted, inserted_id, inserted_ip, updated, updated_id, updated_ip)
SELECT 701, '관리자', '', '', '', 1, Now(), null, '127.0.0.1', null, null, ''
WHERE NOT EXISTS (SELECT * FROM public.user_auth_level WHERE user_auth_level_id=701)
AND NOT EXISTS (SELECT * FROM public.setting WHERE classification='DB' AND key ='setting' AND attribute1='true');
INSERT INTO public.user_auth_level(user_auth_level_id, name, name_en, rights, note, use_class, inserted, inserted_id, inserted_ip, updated, updated_id, updated_ip)
SELECT 990, '총괄관리자', '', '', '', 1, Now(), null, '127.0.0.1', null, null, ''
WHERE NOT EXISTS (SELECT * FROM public.user_auth_level WHERE user_auth_level_id=990)
AND NOT EXISTS (SELECT * FROM public.setting WHERE classification='DB' AND key ='setting' AND attribute1='true');
INSERT INTO public.user_auth_level(user_auth_level_id, name, name_en, rights, note, use_class, inserted, inserted_id, inserted_ip, updated, updated_id, updated_ip)
SELECT 999, '시스템관리자', '', '', '', 1, Now(), null, '127.0.0.1', null, null, ''
WHERE NOT EXISTS (SELECT * FROM public.user_auth_level WHERE user_auth_level_id=999)
AND NOT EXISTS (SELECT * FROM public.setting WHERE classification='DB' AND key ='setting' AND attribute1='true');

--차년도 등록
INSERT INTO public.annual(seq, id, name, name_en, start_date, end_date, note, use_class, inserted, inserted_ip)
         SELECT X.* 
FROM
(	SELECT 1 "seq", '' "id" , '1차년도' "name", '' "name_en" ,to_timestamp('2019-07-01 00:00:00', 'YYYY-MM-DD hh24:mi:ss') "start_date" , to_timestamp('2020-04-30 00:00:00', 'YYYY-MM-DD hh24:mi:ss') "end_date",'' "note", 1 "use_class", Now() "inserted", '127.0.0.1' "inserted_ip"
UNION ALL SELECT 2, '', '2차년도', '',to_timestamp('2020-05-01 00:00:00', 'YYYY-MM-DD hh24:mi:ss'), to_timestamp('2021-02-28 23:59:59', 'YYYY-MM-DD hh24:mi:ss'),'', 1 , Now() , '127.0.0.1'
UNION ALL SELECT 3, '', '3차년도', '',to_timestamp('2021-03-01 00:00:00', 'YYYY-MM-DD hh24:mi:ss'), to_timestamp('2022-02-28 23:59:59', 'YYYY-MM-DD hh24:mi:ss'),'', 1 , Now() , '127.0.0.1'
UNION ALL SELECT 4, '', '4차년도', '',to_timestamp('2022-03-01 00:00:00', 'YYYY-MM-DD hh24:mi:ss') , to_timestamp('2023-02-28 23:59:59', 'YYYY-MM-DD hh24:mi:ss'),'', 1 , Now() , '127.0.0.1'
UNION ALL SELECT 5, '', '5차년도', '',to_timestamp('2023-03-01 00:00:00', 'YYYY-MM-DD hh24:mi:ss'), to_timestamp('2024-02-29 23:59:59', 'YYYY-MM-DD hh24:mi:ss'),'', 1 , Now() , '127.0.0.1'
) X
WHERE NOT EXISTS (SELECT * FROM public.setting WHERE classification='DB' AND key ='setting' AND attribute1='true');
SELECT pg_catalog.setval('public.annual_seq', 6, false)
WHERE NOT EXISTS (SELECT * FROM public.setting WHERE classification='DB' AND key ='setting' AND attribute1='true');

--통합코드
INSERT INTO public.commoncode(seq, class_code, middle_code, detail_code, parent_use_class, parent_common_seq, display_order, len, depth, id, alias, name, name_en, note, use_class, inserted, inserted_ip)
         SELECT X.* 
FROM
(SELECT 1 "seq", '1' "class_code" , '****' "middle_code", '******' "detail_code" , 
		   0 "parent_use_class", 1 "parent_common_seq",  1 " display_order",4 len, 0 depth, '' "id",  '' "alias", '프로그램' "name", '' "name_en", '' "note", 1 "use_class", Now() "inserted", '127.0.0.1' "inserted_ip"
UNION ALL SELECT   2, '1', 'p001', '******', 0, null,   1,  6,  1,    '',   '', '사업이름', '', '', 1, Now(), '127.0.0.1'
UNION ALL SELECT   3, '1', 'p001', '000001', 0, null,   1,  0,  1,    '',   '', '미지정', '', '', 1, Now(), '127.0.0.1'
UNION ALL SELECT   4, '1', 'p001', '000002', 0, null,   2,  0,  1,    '',   '', '교과능력향상', '','',  1, Now(), '127.0.0.1'
UNION ALL SELECT   5, '1', 'p001', '000003', 0, null,   3,  0,  1,    '',   '', '비교과능력향상', '','',  1, Now(), '127.0.0.1'
UNION ALL SELECT   6, '1', 'p001', '000004', 0, null,   4,  0,  1,    '',   '', '특화분야능력향상', '','',  1, Now(), '127.0.0.1'
UNION ALL SELECT   7, '1', 'p001', '000005', 0, null,   5,  0,  1,    '',   '', '취업역량향상', '', '', 1, Now(), '127.0.0.1'
UNION ALL SELECT   8, '1', 'p001', '000006', 0, null,   6,  0,  1,    '',   '', '창업능력향상', '','',  1, Now(), '127.0.0.1'
UNION ALL SELECT   9, '1', 'p002', '******', 1,    2,   2,  6,  2,    '',   '', '프로그램이름(상)', '', '', 1, Now(), '127.0.0.1'
UNION ALL SELECT  10, '1', 'p002', '000001', 1,    3,   1,  0,  2,   'X',   '', '미지정', '','',  1, Now(), '127.0.0.1'
UNION ALL SELECT  11, '1', 'p002', '000002', 0,    4,   1,  0,  2,   'U',   '', '교과과정', '', '', 1, Now(), '127.0.0.1'
UNION ALL SELECT  12, '1', 'p002', '000003', 0,    5,   1,  0,  2,   'C',   '', '자기탐색 및 진로설계', '', '', 1, Now(), '127.0.0.1'
UNION ALL SELECT  13, '1', 'p002', '000004', 0,    5,   2,  0,  2,   'B',   '', '기초역량강화', '', '', 1, Now(), '127.0.0.1'
UNION ALL SELECT  14, '1', 'p002', '000005', 0,    5,   3,  0,  2,   'E',   '', '비교과 프로그램', '', '', 1, Now(), '127.0.0.1'
UNION ALL SELECT  15, '1', 'p002', '000006', 0,    6,   1,  0,  2,   'M',   '', '전공특화분야능력향상', '', '', 1, Now(), '127.0.0.1'
UNION ALL SELECT  16, '1', 'p002', '000007', 0,    7,   1,  0,  2,   'J',   '', '취업 지원', '', '', 1, Now(), '127.0.0.1'
UNION ALL SELECT  17, '1', 'p002', '000010', 0,    8,   1,  0,  2,   'S',   '', '창업특화교육프로그램', '', '', 1, Now(), '127.0.0.1'
UNION ALL SELECT  18, '1', 'p003', '******', 1,    9,   3,  6,  3,    '',   '', '프로그램 세부 이름(하)', '', '', 1, Now(), '127.0.0.1'
UNION ALL SELECT  19, '1', 'p003', '000001', 0,   10,   1,  0,  3,   '0',   '', '미지정', '', '', 1, Now(), '127.0.0.1'
UNION ALL SELECT  20, '1', 'p003', '000002', 0,   11,   1,  0,  3,   '1',   '', '융합교육교과과정 연계과정전문트랙', '', '', 1, Now(), '127.0.0.1'
UNION ALL SELECT  21, '1', 'p003', '000003', 0,   12,   1,  0,  3,   '1',   '', '자기탐색 및 진로설계', '', '', 1, Now(), '127.0.0.1'
UNION ALL SELECT  22, '1', 'p003', '000004', 0,   13,   1,  0,  3,   '1',   '', '글쓰기와 의사소통', '', '', 1, Now(), '127.0.0.1'
UNION ALL SELECT  23, '1', 'p003', '000005', 0,   13,   2,  0,  3,   '2',   '', '어학능력교육', '', '', 1, Now(), '127.0.0.1'
UNION ALL SELECT  24, '1', 'p003', '000006', 0,   13,   3,  0,  3,   '3',   '', '컴퓨터활용능력교육', '', '', 1, Now(), '127.0.0.1'
UNION ALL SELECT  25, '1', 'p003', '000007', 0,   13,   4,  0,  3,   '4',   '', '물리, 화학, 수학 등', '', '', 1, Now(), '127.0.0.1'
UNION ALL SELECT  26, '1', 'p003', '000008', 0,   14,   1,  0,  3,   '1',   '', '기타 프로그램', '', '', 1, Now(), '127.0.0.1'
UNION ALL SELECT  27, '1', 'p003', '000009', 0,   14,   2,  0,  3,   '2',   '', '사제동행 프로그램', '', '', 1, Now(), '127.0.0.1'
UNION ALL SELECT  28, '1', 'p003', '000010', 0,   14,   3,  0,  3,   '3',   '', '소모임 동아리', '', '', 1, Now(), '127.0.0.1'
UNION ALL SELECT  29, '1', 'p003', '000011', 0,   14,   4,  0,  3,   '4',   '', '경진대회', '', '', 1, Now(), '127.0.0.1'
UNION ALL SELECT  30, '1', 'p003', '000012', 0,   15,   1,  0,  3,   '1',   '', '직무 및 자격증 교육', '', '', 1, Now(), '127.0.0.1'
UNION ALL SELECT  31, '1', 'p003', '000013', 0,   15,   2,  0,  3,   '2',   '', '전공설계', '', '', 1, Now(), '127.0.0.1'
UNION ALL SELECT  32, '1', 'p003', '000014', 0,   15,   3,  0,  3,   '3',   '', '소모임 동아리', '', '', 1, Now(), '127.0.0.1'
UNION ALL SELECT  33, '1', 'p003', '000015', 0,   15,   4,  0,  3,   '4',   '', '교과목 및 교육과정 개발', '', '', 1, Now(), '127.0.0.1'
UNION ALL SELECT  34, '1', 'p003', '000016', 0,   16,   1,  0,  3,   '1',   '', '산학연 특강', '', '', 1, Now(), '127.0.0.1'
UNION ALL SELECT  35, '1', 'p003', '000017', 0,   16,   2,  0,  3,   '2',   '', '캠퍼스 리쿠루팅', '', '', 1, Now(), '127.0.0.1'
UNION ALL SELECT  36, '1', 'p003', '000018', 0,   16,   3,  0,  3,   '3',   '', '채용 박람회', '', '', 1, Now(), '127.0.0.1'
UNION ALL SELECT  37, '1', 'p003', '000019', 0,   16,   4,  0,  3,   '4',   '', '취업특강', '', '', 1, Now(), '127.0.0.1'
UNION ALL SELECT  38, '1', 'p003', '000020', 0,   16,   5,  0,  3,   '5',   '', '취업멘토링', '', '', 1, Now(), '127.0.0.1'
UNION ALL SELECT  39, '1', 'p003', '000021', 0,   16,   6,  0,  3,   '6',   '', 'NCS 교육 ', '', '', 1, Now(), '127.0.0.1'
UNION ALL SELECT  40, '1', 'p003', '000022', 0,   16,   7,  0,  3,   '7',   '', '취업역량강화 소모임', '', '', 1, Now(), '127.0.0.1'
UNION ALL SELECT  41, '1', 'p003', '000023', 0,   16,   8,  0,  3,   '8',   '', '인턴쉽', '', '', 1, Now(), '127.0.0.1'
UNION ALL SELECT  42, '1', 'p003', '000024', 0,   16,   9,  0,  3,   '9',   '', '현장실습', '', '', 1, Now(), '127.0.0.1'
UNION ALL SELECT  43, '1', 'p003', '000025', 0,   16,  10,  0,  3,  '10',   '', '현장답사', '', '', 1, Now(), '127.0.0.1'
UNION ALL SELECT  44, '1', 'p003', '000026', 0,   16,  11,  0,  3,  '11',   '', '글로벌 프로그램', '', '', 1, Now(), '127.0.0.1'
UNION ALL SELECT  45, '1', 'p003', '000027', 0,   17,   1,  0,  3,   '1',   '', '창업교육특강', '', '', 1, Now(), '127.0.0.1'
UNION ALL SELECT  46, '1', 'p003', '000028', 0,   17,   2,  0,  3,   '2',   '', '창업멘토링', '', '', 1, Now(), '127.0.0.1'
UNION ALL SELECT  47, '1', 'p003', '000029', 0,   17,   3,  0,  3,   '3',   '', '창업지원기초', '', '', 1, Now(), '127.0.0.1'
UNION ALL SELECT  48, '1', 'p003', '000030', 0,   17,   4,  0,  3,   '4',   '', '창업지원심화', '', '', 1, Now(), '127.0.0.1'
UNION ALL SELECT  49, '1', 'p004', '******', 0, null,   1,  6,  1,    '',   '', '사업계획반영 프로그램 총괄', '', '', 1, Now(), '127.0.0.1'
UNION ALL SELECT  50, '1', 'p004', '000001', 0, null,   1,  0,  1,    'C',   '', '공공기관 맞춤형-융합인력 양성 프로그램', '', '', 1, Now(), '127.0.0.1'
UNION ALL SELECT  51, '1', 'p004', '000002', 0, null,   2,  0,  1,    'I',   '', '공통직무역량강화 ', '','',  1, Now(), '127.0.0.1'
UNION ALL SELECT  52, '1', 'p004', '000003', 0, null,   3,  0,  1,    'A',   '', '대학-공공기관-기업 연계 프로그램 운영', '','',  1, Now(), '127.0.0.1'
UNION ALL SELECT  53, '1', 'p004', '000004', 0, null,   4,  0,  1,    'A',   '', '지역선도 글로벌인재 양성프로그램', '','',  1, Now(), '127.0.0.1'
UNION ALL SELECT  54, '1', 'p004', '000005', 0, null,   5,  0,  1,    'E',   '', '지역선도 맞춤형 교육과정 개발·운영프로그램', '', '', 1, Now(), '127.0.0.1'
UNION ALL SELECT  55, '1', 'p004', '000006', 0, null,   6,  0,  1,    'C',   '', '지역선도 첨단교육환경 구축 프로그램', '','',  1, Now(), '127.0.0.1'
UNION ALL SELECT  56, '1', 'p004', '000007', 0, null,   7,  0,  1,    'A',   '', '지역선도인재 진로탐색 역량강화 프로그램', '','',  1, Now(), '127.0.0.1'
UNION ALL SELECT  57, '1', 'p004', '000008', 0, null,   8,  0,  1,    'A',   '', '지역선도인재 취업역량강화 프로그램', '','',  1, Now(), '127.0.0.1'
UNION ALL SELECT  58, '1', 'p005', '******', 1,   49,   1,  6,  1,    '',   '', '프로그램 분류', '', '', 1, Now(), '127.0.0.1'
UNION ALL SELECT  59, '1', 'p005', '000001', 1,   52,   1,  0,  1,   'A',   '', 'KRC 맞춤형 단계별 교육과정', '', '', 1, Now(), '127.0.0.1'
UNION ALL SELECT  60, '1', 'p005', '000002', 1,   51,   2,  0,  1,   'I',   '', 'NCS 기반 입사지원 멘토링 ', '','',  1, Now(), '127.0.0.1'
UNION ALL SELECT  61, '1', 'p005', '000003', 1,   54,   3,  0,  1,   'A',   '', '공공기관 취업을 위한 원스톱 프로그램Ⅰ (비교과)', '','',  1, Now(), '127.0.0.1'
UNION ALL SELECT  62, '1', 'p005', '000004', 1,   57,   4,  0,  1,   'A',   '', '공공기관 취업을 위한 원스톱 프로그램Ⅱ (취업연계)', '','',  1, Now(), '127.0.0.1'
UNION ALL SELECT  63, '1', 'p005', '000005', 1,   51,   5,  0,  1,   'I',   '', '공기업 NCS직업 기초능력 집중교육/모의시험', '', '', 1, Now(), '127.0.0.1'
UNION ALL SELECT  64, '1', 'p005', '000006', 1,   56,   6,  0,  1,   'A',   '', '농생명 융합형인재 양성', '','',  1, Now(), '127.0.0.1'
UNION ALL SELECT  65, '1', 'p005', '000007', 1,   55,   7,  0,  1,   'C',   '', '도시재생 디자인을 위한 공간정보 분석 역량 강화 프로그램', '','',  1, Now(), '127.0.0.1'
UNION ALL SELECT  66, '1', 'p005', '000008', 1,   54,   8,  0,  1,   'C',   '', '도시재생분야의 기초학문', '','',  1, Now(), '127.0.0.1'
UNION ALL SELECT  67, '1', 'p005', '000009', 1,   56,   9,  0,  1,   'C',   '', '도시재생분야의 기초학문 교육프로그램교류', '','',  1, Now(), '127.0.0.1'
UNION ALL SELECT  68, '1', 'p005', '000010', 1,   50,  10,  0,  1,   'C',   '', '도시재생활성화와 지속가능성을 위한 역량 강화 프로그램', '','',  1, Now(), '127.0.0.1'
UNION ALL SELECT  69, '1', 'p005', '000011', 1,   53,  11,  0,  1,   'A',   '', '미래형 글로벌인재 양성프로그램', '','',  1, Now(), '127.0.0.1'
UNION ALL SELECT  70, '1', 'p005', '000012', 1,   52,  12,  0,  1,   'I',   '', '빛가람 역량강화 프로그램 지원', '','',  1, Now(), '127.0.0.1'
UNION ALL SELECT  71, '1', 'p005', '000013', 1,   52,  13,  0,  1,   'E',   '', '빛가람 혁신도시 맞춤형 교육프로그램', '','',  1, Now(), '127.0.0.1'
UNION ALL SELECT  72, '1', 'p005', '000014', 1,   56,  14,  0,  1,   'I',   '', '사제동행 진로탐색', '','',  1, Now(), '127.0.0.1'
UNION ALL SELECT  73, '1', 'p005', '000015', 1,   50,  15,  0,  1,   'A',   '', '스마트 농촌 ·농식품 리더 인증 프로그램', '','',  1, Now(), '127.0.0.1'
UNION ALL SELECT  74, '1', 'p005', '000016', 1,   50,  16,  0,  1,   'E',   '', '스마트에너지보안융합 분야 지원 프로그램', '','',  1, Now(), '127.0.0.1'
UNION ALL SELECT  75, '1', 'p005', '000017', 1,   54,  17,  0,  1,   'E',   '', '에너지 밸리 연계 교육 프로그램', '','',  1, Now(), '127.0.0.1'
UNION ALL SELECT  76, '1', 'p005', '000018', 1,   56,  18,  0,  1,   'E',   '', '에너지 분야 진로역량 개발 프로그램', '','',  1, Now(), '127.0.0.1'
UNION ALL SELECT  77, '1', 'p005', '000019', 1,   57,  19,  0,  1,   'E',   '', '에너지 분야 취업준비 지원 프로그램', '','',  1, Now(), '127.0.0.1'
UNION ALL SELECT  78, '1', 'p005', '000020', 1,   54,  20,  0,  1,   'E',   '', '예비-기초인력 교육과정 지원 프로그램', '','',  1, Now(), '127.0.0.1'
UNION ALL SELECT  79, '1', 'p005', '000021', 1,   57,  21,  0,  1,   'I',   '', '지능형ICT 기업탐방', '','',  1, Now(), '127.0.0.1'
UNION ALL SELECT  80, '1', 'p005', '000022', 1,   50,  22,  0,  1,   'I',   '', '지능형ICT 전문트랙 <컨소시엄 대학간 학점 교류>', '','',  1, Now(), '127.0.0.1'
UNION ALL SELECT  81, '1', 'p005', '000023', 1,   54,  23,  0,  1,   'I',   '', '지능형ICT 종합설계지원', '','',  1, Now(), '127.0.0.1'
UNION ALL SELECT  82, '1', 'p005', '000024', 1,   57,  24,  0,  1,   'I',   '', '지능형ICT 취업역량 강화소모임', '','',  1, Now(), '127.0.0.1'
UNION ALL SELECT  83, '1', 'p005', '000025', 1,   50,  25,  0,  1,   'I',   '', '지능형ICT 특성화 세미나 운영', '','',  1, Now(), '127.0.0.1'
UNION ALL SELECT  84, '1', 'p005', '000026', 1,   57,  26,  0,  1,   'C',   '', '취업역량 강화 지역개발 전문가 양성', '','',  1, Now(), '127.0.0.1'
UNION ALL SELECT  85, '1', 'p005', '000027', 1,   56,  27,  0,  1,   'I',   '', '클로즈드 오픈랩 프로그램', '','',  1, Now(), '127.0.0.1'
UNION ALL SELECT  86, '1', 'p006', '******', 0, null,   1,  6,  1,    '',   '', '프로그램상태', '', '', 1, Now(), '127.0.0.1'
UNION ALL SELECT  87, '1', 'p006', '000001', 0, null,   1,  0,  1,   '0',   '', '사전접수', '', '사전모집글 등록(담당자,관리자,총괄관리자)', 1, Now(), '127.0.0.1'
UNION ALL SELECT  88, '1', 'p006', '000002', 0, null,   2,  0,  1,   '1',   '', '마감', '', '사전접수 마감', 1, Now(), '127.0.0.1'
UNION ALL SELECT  89, '1', 'p006', '000003', 0, null,   3,  0,  1,   '2',   '', '신청', '', '프로그램 및 장학금 신청(담당자,관리자,총괄관리자)', 1, Now(), '127.0.0.1'
UNION ALL SELECT  90, '1', 'p006', '000004', 0, null,   4,  0,  1,   '3',   '', '승인', '', '프로그램 및 장학금 승인(관리자,총괄관리자)', 1, Now(), '127.0.0.1'
UNION ALL SELECT  91, '1', 'p006', '000005', 0, null,   5,  0,  1,   '4',   '', '미승인', '', '프로그램 및 장학금 미승인(관리자,총괄관리자)', 1, Now(), '127.0.0.1'
UNION ALL SELECT  92, '1', 'p006', '000006', 0, null,   6,  0,  1,   '5',   '', '접수', '', '프로그램 및 장학금 승인(총괄관리자)', 1, Now(), '127.0.0.1'
UNION ALL SELECT  93, '1', 'p006', '000007', 0, null,   7,  0,  1,   '6',   '', '반려', '', '프로그램 및 장학금 미승인(총괄관리자)', 1, Now(), '127.0.0.1'
UNION ALL SELECT  95, '1', 'p006', '000008', 0, null,   8,  0,  1,   '7',   '', '취소신청', '', '프로그램 취소신청(담당자,관리자,총괄관리자)', 1, Now(), '127.0.0.1'
UNION ALL SELECT  96, '1', 'p006', '000009', 0, null,   9,  0,  1,   '8',   '', '취소승인', '', '프로그램 취소승인(관리자,총괄관리자)', 1, Now(), '127.0.0.1'
UNION ALL SELECT  97, '1', 'p006', '000010', 0, null,  10,  0,  1,   '9',   '', '취소미승인', '', '프로그램 취소미승인(관리자,총괄관리자)', 1, Now(), '127.0.0.1'
UNION ALL SELECT  98, '1', 'p006', '000011', 0, null,  11,  0,  1,  '10',   '', '취소접수', '', '프로그램 취소승인(총괄관리자)', 1, Now(), '127.0.0.1'
UNION ALL SELECT  99, '1', 'p006', '000012', 0, null,  12,  0,  1,  '11',   '', '취소반려', '', '프로그램 취소미승인(총괄관리자)', 1, Now(), '127.0.0.1'
UNION ALL SELECT 100, '1', 'p006', '000013', 0, null,  13,  0,  1,  '12',   '', '진행중', '', '프로그램 중간보고서 1차 제출(담당자,관리자,총괄관리자)', 1, Now(), '127.0.0.1'
UNION ALL SELECT 101, '1', 'p006', '000014', 0, null,  14,  0,  1,  '13',   '', '사용X', '', '사용하지말것', 0, Now(), '127.0.0.1'
UNION ALL SELECT 102, '1', 'p006', '000015', 0, null,  15,  0,  1,  '14',   '', '종료', '', '프로그램 최종보고서 및 증빙서류 등록 완료(담당자,관리자,총괄관리자)', 1, Now(), '127.0.0.1'
UNION ALL SELECT 103, '1', 'p007', '******', 0, null,   1,  6,  1,    '',   '', '학적상태', '', '', 1, Now(), '127.0.0.1'
UNION ALL SELECT 104, '1', 'p007', '000001', 0, null,   1,  0,  1,   '0',   '', '신청접수', '','',  1, Now(), '127.0.0.1'
UNION ALL SELECT 105, '1', 'p007', '000002', 0, null,   2,  0,  1,   '1',   '', '취소', '','',  1, Now(), '127.0.0.1'
UNION ALL SELECT 106, '1', 'p007', '000003', 0, null,   3,  0,  1,   '2',   '', '이수', '','',  1, Now(), '127.0.0.1'
UNION ALL SELECT 107, '1', 'p007', '000004', 0, null,   4,  0,  1,   '3',   '', '미이수', '','',  1, Now(), '127.0.0.1'
UNION ALL SELECT 108, '1', '0001', '******', 0, null,   2,  6,  2,    '',   '', '산업체 협력 종류', '', '', 1, Now(), '127.0.0.1'
UNION ALL SELECT 109, '1', '0001', '000001', 0, null,   1,  0,  2,    '',   '', '강사 지원', '', '', 1, Now(), '127.0.0.1'
UNION ALL SELECT 110, '1', '0001', '000002', 0, null,   2,  0,  2,    '',   '', '장소 지원', '', '', 1, Now(), '127.0.0.1'
UNION ALL SELECT 111, '1', '0001', '000003', 0, null,   3,  0,  2,    '',   '', '예산 지원', '', '', 1, Now(), '127.0.0.1'
UNION ALL SELECT 112, '1', '0001', '000004', 0, null,   4,  0,  2,    '',   '', '기타', '', '', 1, Now(), '127.0.0.1'
UNION ALL SELECT 113, '1', '0002', '******', 0, null,   1,  6,  1,    '',   '', '장학금신청상태', '', '', 0, Now(), '127.0.0.1'
UNION ALL SELECT 114, '1', '0002', '000001', 0, null,   1,  0,  1,   '0',   '', '상태없음', '', '장학금 신청서 작성', 0, Now(), '127.0.0.1'
UNION ALL SELECT 115, '1', '0002', '000002', 0, null,   2,  0,  1,   '1',   '', '접수중', '', '장학금 신청서 승인(관리자)', 0, Now(), '127.0.0.1'
UNION ALL SELECT 116, '1', '0002', '000003', 0, null,   3,  0,  1,   '2',   '', '종료', '', '장학금 신청서 접수(총괄관리자)', 0, Now(), '127.0.0.1'
UNION ALL SELECT 117 "seq", '1' "class_code" , '0003' "middle_code", '******' "detail_code" , 
		   0 "parent_use_class", null "parent_common_seq",  1 "display_order",6 len, 1 depth, '' "id",  
		   '' "alias", '취업처' "name", '' "name_en", '' "note", 1 "use_class", Now() "inserted", '127.0.0.1' "inserted_ip"
UNION ALL SELECT 118, '1', '0003', '000001', 0, null,   1,  0,  1,    '',   '', '공공기관', '','',  1, Now(), '127.0.0.1'
UNION ALL SELECT 119, '1', '0003', '000002', 0, null,   2,  0,  1,    '',   '', '대기업', '','',  1, Now(), '127.0.0.1'
UNION ALL SELECT 120, '1', '0003', '000003', 0, null,   3,  0,  1,    '',   '', '중소기업', '','',  1, Now(), '127.0.0.1'
UNION ALL SELECT 121, '1', '0003', '000004', 0, null,   4,  0,  1,    '',   '', '창업', '','',  1, Now(), '127.0.0.1'
UNION ALL SELECT 122, '1', '0003', '000005', 0, null,   5,  0,  1,    '',   '', '기타', '','',  1, Now(), '127.0.0.1'
UNION ALL SELECT 123, '1', '0004', '******', 0, null,   1,  6,  1,    '',   '', '병역사항', '', '', 1, Now(), '127.0.0.1'
UNION ALL SELECT 124, '1', '0004', '000001', 0, null,   1,  0,  1,   '0',   '', '군필', '','',  1, Now(), '127.0.0.1'
UNION ALL SELECT 125, '1', '0004', '000002', 0, null,   2,  0,  1,   '1',   '', '미필', '','',  1, Now(), '127.0.0.1'
UNION ALL SELECT 126, '1', '0004', '000003', 0, null,   3,  0,  1,   '2',   '', '면제', '','',  1, Now(), '127.0.0.1'
UNION ALL SELECT 127, '1', '0004', '000004', 0, null,   4,  0,  1,   '3',   '', '해당없음', '','',  1, Now(), '127.0.0.1'
UNION ALL SELECT 128, '1', '0005', '******', 0, null,   1,  6,  1,    '',   '', '성별', '', '', 1, Now(), '127.0.0.1'
UNION ALL SELECT 129, '1', '0005', '000001', 0, null,   1,  0,  1,   '0',   '', '남', '','',  1, Now(), '127.0.0.1'
UNION ALL SELECT 130, '1', '0005', '000002', 0, null,   2,  0,  1,   '1',   '', '여', '','',  1, Now(), '127.0.0.1'
UNION ALL SELECT 131, '1', '0005', '000003', 0, null,   3,  0,  1,   '2',   '', '미지정', '','',  1, Now(), '127.0.0.1'
UNION ALL SELECT 132, '1', '0006', '******', 0, null,   1,  6,  1,    '',   '', '비밀번호 상태', '', '', 1, Now(), '127.0.0.1'
UNION ALL SELECT 133, '1', '0006', '000001', 0, null,   1,  0,  1,   '0',   '', '정상', '','',  1, Now(), '127.0.0.1'
UNION ALL SELECT 134, '1', '0006', '000002', 0, null,   2,  0,  1,   '1',   '', '비밀번호 최초 셋팅 필요', '','',  1, Now(), '127.0.0.1'
UNION ALL SELECT 135, '1', '0006', '000003', 0, null,   3,  0,  1,   '2',   '', '비밀번호 변경 요청중', '','',  1, Now(), '127.0.0.1'
UNION ALL SELECT 136, '1', '0007', '******', 0, null,   1,  6,  1,    '',   '', '인증 여부 및 종류', '', '', 1, Now(), '127.0.0.1'
UNION ALL SELECT 137, '1', '0007', '000001', 0, null,   1,  0,  1,   '0',   '', '미인증', '','',  1, Now(), '127.0.0.1'
UNION ALL SELECT 138, '1', '0007', '000002', 0, null,   2,  0,  1,   '1',   '', '메일인증', '','',  1, Now(), '127.0.0.1'
UNION ALL SELECT 139, '1', '0007', '000003', 0, null,   3,  0,  1,   '2',   '', '문자인증', '','',  1, Now(), '127.0.0.1'
UNION ALL SELECT 140, '1', '0007', '000004', 0, null,   3,  0,  1,   '3',   '', '관리자인증', '','',  1, Now(), '127.0.0.1'
UNION ALL SELECT 141, '1', '0008', '******', 0, null,   1,  6,  1,    '',   '', '신청 정보', '', '', 1, Now(), '127.0.0.1'
UNION ALL SELECT 142, '1', '0008', '000001', 0, null,   1,  0,  1,   '0',   '', '개별신청', '','',  1, Now(), '127.0.0.1'
UNION ALL SELECT 143, '1', '0008', '000002', 0, null,   2,  0,  1,   '1',   '', '담당자신청', '','',  1, Now(), '127.0.0.1'
UNION ALL SELECT 144, '1', '0009', '******', 0, null,   1,  6,  1,    '',   '', '신청 시기', '', '', 1, Now(), '127.0.0.1'
UNION ALL SELECT 145, '1', '0009', '000001', 0, null,   1,  0,  1,   '0',   '', '온라인신청', '','',  1, Now(), '127.0.0.1'
UNION ALL SELECT 146, '1', '0009', '000002', 0, null,   2,  0,  1,   '1',   '', '개설신청', '','',  1, Now(), '127.0.0.1'
UNION ALL SELECT 147, '1', '0009', '000003', 0, null,   3,  0,  1,   '2',   '', '변경신청', '','',  1, Now(), '127.0.0.1'
UNION ALL SELECT 148, '1', '0010', '******', 0, null,   1,  6,  1,    '',   '', '연락망 소속', '', '', 1, Now(), '127.0.0.1'
UNION ALL SELECT 149, '1', '0010', '000001', 0, null,   1,  0,  1,   '1',   '', '운영위원회', '','',  1, Now(), '127.0.0.1'
UNION ALL SELECT 150, '1', '0010', '000002', 0, null,   2,  0,  1,   '2',   '', '실무자', '','',  1, Now(), '127.0.0.1'
UNION ALL SELECT 151, '1', '0010', '000003', 0, null,   3,  0,  1,   '3',   '', '사업추진위원회', '','',  1, Now(), '127.0.0.1'
UNION ALL SELECT 152, '1', '0010', '000004', 0, null,   4,  0,  1,   '4',   '', '자체평가위원회', '','',  1, Now(), '127.0.0.1'
UNION ALL SELECT 153, '1', '0011', '******', 0, null,   1,  6,  1,    '',   '', '직급(직위)', '', '', 1, Now(), '127.0.0.1'
UNION ALL SELECT 154, '1', '0011', '000001', 0, null,   1,  0,  1,   '1',   '', '경영기획본부장', '','',  1, Now(), '127.0.0.1'
UNION ALL SELECT 155, '1', '0011', '000002', 0, null,   2,  0,  1,   '2',   '', '계장', '','',  1, Now(), '127.0.0.1'
UNION ALL SELECT 156, '1', '0011', '000003', 0, null,   3,  0,  1,   '3',   '', '과사무실', '','',  1, Now(), '127.0.0.1'
UNION ALL SELECT 157, '1', '0011', '000004', 0, null,   4,  0,  1,   '4',   '', '과장', '','',  1, Now(), '127.0.0.1'
UNION ALL SELECT 158, '1', '0011', '000005', 0, null,   5,  0,  1,   '5',   '', '교수', '','',  1, Now(), '127.0.0.1'
UNION ALL SELECT 159, '1', '0011', '000006', 0, null,   6,  0,  1,   '6',   '', '교육기획실장', '','',  1, Now(), '127.0.0.1'
UNION ALL SELECT 160, '1', '0011', '000007', 0, null,   7,  0,  1,   '7',   '', '국장', '','',  1, Now(), '127.0.0.1'
UNION ALL SELECT 161, '1', '0011', '000008', 0, null,   8,  0,  1,   '8',   '', '기획조정처장', '','',  1, Now(), '127.0.0.1'
UNION ALL SELECT 162, '1', '0011', '000009', 0, null,   9,  0,  1,   '9',   '', '기획처장', '','',  1, Now(), '127.0.0.1'
UNION ALL SELECT 163, '1', '0011', '000010', 0, null,  10,  0,  1,  '10',   '', '기획협력처장', '','',  1, Now(), '127.0.0.1'
UNION ALL SELECT 164, '1', '0011', '000011', 0, null,  11,  0,  1,  '11',   '', '단장', '','',  1, Now(), '127.0.0.1'
UNION ALL SELECT 165, '1', '0011', '000012', 0, null,  12,  0,  1,  '12',   '', '담당자', '','',  1, Now(), '127.0.0.1'
UNION ALL SELECT 166, '1', '0011', '000013', 0, null,  13,  0,  1,  '13',   '', '대표', '','',  1, Now(), '127.0.0.1'
UNION ALL SELECT 167, '1', '0011', '000014', 0, null,  14,  0,  1,  '14',   '', '본부장', '','',  1, Now(), '127.0.0.1'
UNION ALL SELECT 168, '1', '0011', '000015', 0, null,  15,  0,  1,  '15',   '', '부처장', '','',  1, Now(), '127.0.0.1'
UNION ALL SELECT 169, '1', '0011', '000016', 0, null,  16,  0,  1,  '16',   '', '사업단장', '','',  1, Now(), '127.0.0.1'
UNION ALL SELECT 170, '1', '0011', '000017', 0, null,  17,  0,  1,  '17',   '', '실장', '','',  1, Now(), '127.0.0.1'
UNION ALL SELECT 171, '1', '0011', '000018', 0, null,  18,  0,  1,  '18',   '', '인재육성처장', '','',  1, Now(), '127.0.0.1'
UNION ALL SELECT 172, '1', '0011', '000019', 0, null,  19,  0,  1,  '19',   '', '조교', '','',  1, Now(), '127.0.0.1'
UNION ALL SELECT 173, '1', '0011', '000020', 0, null,  20,  0,  1,  '20',   '', '주무관', '','',  1, Now(), '127.0.0.1'
UNION ALL SELECT 174, '1', '0011', '000021', 0, null,  21,  0,  1,  '21',   '', '부원장', '','',  1, Now(), '127.0.0.1'
UNION ALL SELECT 175 "seq", '2' "class_code" , '****' "middle_code", '******' "detail_code" ,                                                                                                                                       
		   0 "parent_ use_class", null "parent_common_seq",  1 "displa y_order",4 len, 0 depth, '' "id",  '' "alias", '예산' "name", '' "name_en", '' "note", 1 "use_class", Now() "inserted", '127.0.0.1' "inserted_ip"
UNION ALL SELECT 176, '2', '0001', '******', 0, null,   1,  6,  1,    '',   '', '예산비목', '', '', 1, Now(), '127.0.0.1'
UNION ALL SELECT 177, '2', '0001', '000001', 0, null,   1,  0,  1,    '',   '', '강사료', '', '', 1, Now(), '127.0.0.1'
UNION ALL SELECT 178, '2', '0001', '000003', 0, null,   3,  0,  1,    '',   '', '교재개발비', '', '', 1, Now(), '127.0.0.1'
UNION ALL SELECT 179, '2', '0001', '000004', 0, null,   4,  0,  1,    '',   '', '교재비', '', '', 1, Now(), '127.0.0.1'
UNION ALL SELECT 180, '2', '0001', '000005', 0, null,   5,  0,  1,    '',   '', '다과비', '', '', 1, Now(), '127.0.0.1'
UNION ALL SELECT 181, '2', '0001', '000006', 0, null,   6,  0,  1,    '',   '', '보험료', '', '', 1, Now(), '127.0.0.1'
UNION ALL SELECT 182, '2', '0001', '000007', 0, null,   7,  0,  1,    '',   '', '소모품비', '', '', 1, Now(), '127.0.0.1'
UNION ALL SELECT 183, '2', '0001', '000008', 0, null,   8,  0,  1,    '',   '', '숙박비', '', '', 1, Now(), '127.0.0.1'
UNION ALL SELECT 184, '2', '0001', '000009', 0, null,   9,  0,  1,    '',   '', '식비 ', '', '', 1, Now(), '127.0.0.1'
UNION ALL SELECT 185, '2', '0001', '000010', 0, null,  10,  0,  1,    '',   '', '실습지원비', '', '', 1, Now(), '127.0.0.1'
UNION ALL SELECT 186, '2', '0001', '000011', 0, null,  11,  0,  1,    '',   '', '여비교통비', '', '', 1, Now(), '127.0.0.1'
UNION ALL SELECT 187, '2', '0001', '000012', 0, null,  12,  0,  1,    '',   '', '인쇄비', '', '', 1, Now(), '127.0.0.1'
UNION ALL SELECT 188, '2', '0001', '000013', 0, null,  13,  0,  1,    '',   '', '입장료', '', '', 1, Now(), '127.0.0.1'
UNION ALL SELECT 189, '2', '0001', '000014', 0, null,  14,  0,  1,    '',   '', '장학금', '', '', 0, Now(), '127.0.0.1'
UNION ALL SELECT 190, '2', '0001', '000015', 0, null,  15,  0,  1,    '',   '', '재료비', '', '', 1, Now(), '127.0.0.1'
UNION ALL SELECT 191, '2', '0001', '000016', 0, null,  16,  0,  1,    '',   '', '학회등록비', '', '', 1, Now(), '127.0.0.1'
UNION ALL SELECT 192, '2', '0001', '000017', 0, null,  17,  0,  1,    '',   '', '홍보비', '', '', 1, Now(), '127.0.0.1'
UNION ALL SELECT 193, '2', '0001', '000018', 0, null,  18,  0,  1,    '',   '', '회의비', '', '', 1, Now(), '127.0.0.1'
UNION ALL SELECT 194, '2', '0002', '******', 0, null,   1,  6,  1,    '',   '', '프로그램 비목', '', '', 1, Now(), '127.0.0.1'
UNION ALL SELECT 195, '2', '0002', '000001', 0, null,   1,  0,  1,    '',   '', '역량강화교육 강사료', '', '', 1, Now(), '127.0.0.1'
UNION ALL SELECT 196, '2', '0002', '000002', 0, null,   2,  0,  1,    '',   '', '교재 및 교육과정 개발 및 운영', '', '', 1, Now(), '127.0.0.1'
UNION ALL SELECT 197, '2', '0002', '000003', 0, null,   3,  0,  1,    '',   '', '사제동행 프로그램', '', '', 1, Now(), '127.0.0.1'
UNION ALL SELECT 198, '2', '0002', '000004', 0, null,   4,  0,  1,    '',   '', '비교과 프로그램 개발 및 운영', '', '', 1, Now(), '127.0.0.1'
UNION ALL SELECT 199, '2', '0002', '000005', 0, null,   5,  0,  1,    '',   '', '융/복합 학문전공 지원', '', '', 1, Now(), '127.0.0.1'
UNION ALL SELECT 200, '2', '0002', '000006', 0, null,   6,  0,  1,    '',   '', '취업역량강화 프로그램', '', '', 1, Now(), '127.0.0.1'
UNION ALL SELECT 201, '2', '0002', '000007', 0, null,   7,  0,  1,    '',   '', '공공기관 및 취업', '', '', 1, Now(), '127.0.0.1'
UNION ALL SELECT 202, '2', '0002', '000008', 0, null,   8,  0,  1,    '',   '', '국제역량 강화 프로그램', '', '', 1, Now(), '127.0.0.1'
UNION ALL SELECT 203, '2', '0002', '000009', 0, null,   9,  0,  1,    '',   '', '국내외 현장실습 지원', '', '', 1, Now(), '127.0.0.1'
UNION ALL SELECT 204, '2', '0002', '000010', 0, null,  10,  0,  1,    '',   '', '콘텐츠제작 및 기타교육활동', '', '', 1, Now(), '127.0.0.1'
UNION ALL SELECT 205, '2', '0002', '000011', 0, null,  10,  0,  1,    '',   '', '장학금', '', '', 1, Now(), '127.0.0.1'
UNION ALL SELECT 206, '2', '0003', '******', 0, null,   1,  6,  1,    '',   '', '총사업비지급신청상태', '', '', 1, Now(), '127.0.0.1'
UNION ALL SELECT 207, '2', '0003', '000001', 0, null,   1,  0,  1,   '0',   '', '신청', '', '총사업비 지급 신청서 등록(담당자)', 1, Now(), '127.0.0.1'
UNION ALL SELECT 208, '2', '0003', '000002', 0, null,   2,  0,  1,   '1',   '', '접수완료', '', '총사업비 지급 신청서 승인(총괄관리자)', 1, Now(), '127.0.0.1'
UNION ALL SELECT 209, '2', '0003', '000003', 0, null,   3,  0,  1,   '2',   '', '미승인', '', '총사업비 지급 신청서 미승인(총괄관리자)', 1, Now(), '127.0.0.1'
UNION ALL SELECT 210, '1', '0012', '******', 0, null,   1,  6,  1,    '',   '', '학부/학과 종류', '', '', 1, Now(), '127.0.0.1'
UNION ALL SELECT 211, '1', '0012', '000001', 0, null,   1,  0,  1,   '0',   '', '학부', '', '', 1, Now(), '127.0.0.1'
UNION ALL SELECT 212, '1', '0012', '000002', 0, null,   2,  0,  1,   '1',   '', '학과', '', '', 1, Now(), '127.0.0.1'
UNION ALL SELECT 213, '1', '0013', '******', 0, null,   1,  6,  1,    '',   '', '프로그램-장학금구분', '', '', 1, Now(), '127.0.0.1'
UNION ALL SELECT 214, '1', '0013', '000001', 0, null,   1,  0,  1,   '0',   '', '프로그램', '', '', 1, Now(), '127.0.0.1'
UNION ALL SELECT 215, '1', '0013', '000002', 0, null,   2,  0,  1,   '1',   '', '장학금', '', '', 1, Now(), '127.0.0.1'
UNION ALL SELECT 216, '1', '0011', '000022', 0, null,  22,  0,  1,  '22',   '', '기타', '','',  1, Now(), '127.0.0.1'
UNION ALL SELECT 217, '2', '0004', '******', 0, null,   1,  6,  1,    '',   '', '프로그램 개발 운영비 구분', '', '', 1, Now(), '127.0.0.1'
UNION ALL SELECT 218, '2', '0004', '000001', 0, null,   1,  0,  1,   '0',   '', '프로그램 개발 운영비', '', '', 1, Now(), '127.0.0.1'
UNION ALL SELECT 219, '2', '0004', '000002', 0, null,   2,  0,  1,   '1',   '', '장학금', '', '', 1, Now(), '127.0.0.1'
UNION ALL SELECT 220, '1', '0014', '******', 0, null,   1,  6,  1,    '',   '', '장학금 신청 구분', '', '', 1, Now(), '127.0.0.1'
UNION ALL SELECT 221, '1', '0014', '000001', 0, null,   1,  0,  1,   '0',   '', '담당자', '', '', 1, Now(), '127.0.0.1'
UNION ALL SELECT 222, '1', '0014', '000002', 0, null,   2,  0,  1,   '1',   '', '사업단', '', '', 1, Now(), '127.0.0.1'
UNION ALL SELECT 223, '1', '0015', '******', 0, null,   1,  6,  1,    '',   '', '보고서 구분', '', '', 1, Now(), '127.0.0.1'
UNION ALL SELECT 224, '1', '0015', '000001', 0, null,   1,  0,  1,   '0',   '', '중간', '', '', 1, Now(), '127.0.0.1'
UNION ALL SELECT 225, '1', '0015', '000002', 0, null,   2,  0,  1,   '1',   '', '최종', '', '', 1, Now(), '127.0.0.1'
UNION ALL SELECT 226, '1', '0011', '000022', 0, null,  22,  0,  1,  '22',   '', '기타', '','',  1, Now(), '127.0.0.1'
) X
WHERE NOT EXISTS (SELECT * FROM public.setting WHERE classification='DB' AND key ='setting' AND attribute1='true');

SELECT pg_catalog.setval('public.commoncode_seq', 227, false)
WHERE NOT EXISTS (SELECT * FROM public.setting WHERE classification='DB' AND key ='setting' AND attribute1='true');
--대학교
INSERT INTO public.university(seq, id, name, name_en, name_alias, name_alias_en, display_order, note, use_class, inserted, inserted_id, inserted_ip, updated, updated_id, updated_ip) 
SELECT 0, 'WU', '공통', '', '공통','',1, '', 1, Now(), null, '127.0.0.1', null, null, ''
WHERE NOT EXISTS (SELECT * FROM public.setting WHERE classification='DB' AND key ='setting' AND attribute1='true');
INSERT INTO public.university(seq, id, name, name_en, name_alias, name_alias_en, display_order, note, use_class, inserted, inserted_id, inserted_ip, updated, updated_id, updated_ip) 
SELECT 1, 'DS', '동신대학교', 'Dongshin Universsity', '동신대','Dongshin Univ',1, '', 1, Now(), null, '127.0.0.1', null, null, ''
WHERE NOT EXISTS (SELECT * FROM public.setting WHERE classification='DB' AND key ='setting' AND attribute1='true');
INSERT INTO public.university(seq, id, name, name_en, name_alias, name_alias_en, display_order, note, use_class, inserted, inserted_id, inserted_ip, updated, updated_id, updated_ip) 
SELECT 2, 'MP', '목포대학교', 'Mokpo National Universsity', '목포대','Mokpo Univ',2, '', 1, Now(), null, '127.0.0.1', null, null, ''
WHERE NOT EXISTS (SELECT * FROM public.setting WHERE classification='DB' AND key ='setting' AND attribute1='true');
INSERT INTO public.university(seq, id, name, name_en, name_alias, name_alias_en, display_order, note, use_class, inserted, inserted_id, inserted_ip, updated, updated_id, updated_ip) 
SELECT 3, 'SC', '순천대학교', 'Sunchon National Universsity', '순천대','Sunchon Univ',3, '', 1, Now(), null, '127.0.0.1', null, null, ''
WHERE NOT EXISTS (SELECT * FROM public.setting WHERE classification='DB' AND key ='setting' AND attribute1='true');
INSERT INTO public.university(seq, id, name, name_en, name_alias, name_alias_en, display_order, note, use_class, inserted, inserted_id, inserted_ip, updated, updated_id, updated_ip) 
SELECT 4, 'CN', '전남대학교', 'Chonnam Universsity', '전남대','Chonnam Univ',4, '', 1, Now(), null, '127.0.0.1', null, null, ''
WHERE NOT EXISTS (SELECT * FROM public.setting WHERE classification='DB' AND key ='setting' AND attribute1='true');
INSERT INTO public.university(seq, id, name, name_en, name_alias, name_alias_en, display_order, note, use_class, inserted, inserted_id, inserted_ip, updated, updated_id, updated_ip) 
SELECT 5, 'HN', '호남대학교', 'Honam Universsity', '호남대','Honam Univ',5, '', 1, Now(), null, '127.0.0.1', null, null, ''
WHERE NOT EXISTS (SELECT * FROM public.setting WHERE classification='DB' AND key ='setting' AND attribute1='true');
SELECT pg_catalog.setval('public.university_seq', 6, false)
WHERE NOT EXISTS (SELECT * FROM public.setting WHERE classification='DB' AND key ='setting' AND attribute1='true');
INSERT INTO public.university(seq, id, name, name_en, name_alias, name_alias_en, display_order, note, use_class, inserted, inserted_id, inserted_ip, updated, updated_id, updated_ip)
SELECT 6, 'CS', '조선대학교', 'Chosun Universsity', '조선대','Chosun Univ',6, '', 1, Now(), null, '127.0.0.1', null, null, ''
WHERE NOT EXISTS (SELECT * FROM public.setting WHERE classification='DB' AND key ='setting' AND attribute1='true');
INSERT INTO public.university(seq, id, name, name_en, name_alias, name_alias_en, display_order, note, use_class, inserted, inserted_id, inserted_ip, updated, updated_id, updated_ip)
SELECT 7, 'GJ', '광주대학교', 'Gwangju Universsity', '광주대','Gwangju Univ',7, '', 1, Now(), null, '127.0.0.1', null, null, ''
WHERE NOT EXISTS (SELECT * FROM public.setting WHERE classification='DB' AND key ='setting' AND attribute1='true');
SELECT pg_catalog.setval('public.university_seq', 8, false)
WHERE NOT EXISTS (SELECT * FROM public.setting WHERE classification='DB' AND key ='setting' AND attribute1='true');
--지원과정(트랙)
INSERT INTO public.course(seq, id, name, name_en, display_order, note, use_class, inserted, inserted_id, inserted_ip, updated, updated_id, updated_ip) 
SELECT 0, 'X', '기타', '', 5,'', 1, Now(), null, '127.0.0.1', null, null, ''
WHERE NOT EXISTS (SELECT * FROM public.setting WHERE classification='DB' AND key ='setting' AND attribute1='true');
INSERT INTO public.course(seq, id, name, name_en, display_order, note, use_class, inserted, inserted_id, inserted_ip, updated, updated_id, updated_ip) 
SELECT 1, 'I', 'ICT', '', 1,'', 1, Now(), null, '127.0.0.1', null, null, ''
WHERE NOT EXISTS (SELECT * FROM public.setting WHERE classification='DB' AND key ='setting' AND attribute1='true');
INSERT INTO public.course(seq, id, name, name_en, display_order, note, use_class, inserted, inserted_id, inserted_ip, updated, updated_id, updated_ip) 
SELECT 2, 'E', '에너지', '', 2,'', 1, Now(), null, '127.0.0.1', null, null, ''
WHERE NOT EXISTS (SELECT * FROM public.setting WHERE classification='DB' AND key ='setting' AND attribute1='true');
INSERT INTO public.course(seq, id, name, name_en, display_order, note, use_class, inserted, inserted_id, inserted_ip, updated, updated_id, updated_ip) 
SELECT 3, 'A', '농생명', '', 3,'', 1, Now(), null, '127.0.0.1', null, null, ''
WHERE NOT EXISTS (SELECT * FROM public.setting WHERE classification='DB' AND key ='setting' AND attribute1='true');
INSERT INTO public.course(seq, id, name, name_en, display_order, note, use_class, inserted, inserted_id, inserted_ip, updated, updated_id, updated_ip) 
SELECT 4, 'C', '도시재생', '', 4,'', 1, Now(), null, '127.0.0.1', null, null, ''
WHERE NOT EXISTS (SELECT * FROM public.setting WHERE classification='DB' AND key ='setting' AND attribute1='true');
INSERT INTO public.course(seq, id, name, name_en, display_order, note, use_class, inserted, inserted_id, inserted_ip, updated, updated_id, updated_ip) 
SELECT 5, 'W', '공통(창업, 기타)', '', 5,'', 1, Now(), null, '127.0.0.1', null, null, ''
WHERE NOT EXISTS (SELECT * FROM public.setting WHERE classification='DB' AND key ='setting' AND attribute1='true');

SELECT pg_catalog.setval('public.course_seq', 6, false)
WHERE NOT EXISTS (SELECT * FROM public.setting WHERE classification='DB' AND key ='setting' AND attribute1='true');
--학부/학과
INSERT INTO public.department(seq, id, kind, university_seq, course_seq, name, name_en, note, use_class, inserted, inserted_ip, updated_ip) 
SELECT X.* FROM (
--사업단
          SELECT 0 "seq", 'WS001' "id",0 "kind",0 "university_seq",5 "course_seq",'기타' "name", '' "name_en",  '' "note", 1 "use_class", Now() "inserted", '127.0.0.1' "inserted_ip", '' "updated_ip" 
--동신대학교
UNION ALL SELECT 1, 'DS001',0,1 ,0 ,'기타', '',  '' , 1 , Now() , '127.0.0.1' , ''
UNION ALL SELECT 2, 'DS002',1,1,1,'정보통신공학과', '',  '', 1, Now(), '127.0.0.1', ''
UNION ALL SELECT 3, 'DS003',1,1,1,'컴퓨터학과', '', '', 1, Now(),  '127.0.0.1', '' 
UNION ALL SELECT 4, 'DS004',1,1,2,'정보보안학과', '', '', 1, Now(),  '127.0.0.1', ''
UNION ALL SELECT 5, 'DS005',1,1,4,'조경학과', '', '', 1, Now(),  '127.0.0.1', '' 
UNION ALL SELECT 6, 'DS006',1,1,4,'도시계획학과', '',  '', 1, Now(),  '127.0.0.1', '' 
UNION ALL SELECT 7, 'DS007',1,1,4,'건축공학과', '',  '', 1, Now(),  '127.0.0.1', ''
--목포대학교
UNION ALL SELECT 8, 'MP001',0,2,0,'기타', '',  '', 1, Now(),  '127.0.0.1', '' 
UNION ALL SELECT 9, 'MP002',1,2,1,'컴퓨터공학과', '',  '', 1, Now(),  '127.0.0.1', '' 
UNION ALL SELECT 10, 'MP003',1,2,1,'융합소프트웨어학과', '',  '', 1, Now(),  '127.0.0.1', ''
UNION ALL SELECT 11, 'MP004',1,2,1,'정보보호학과', '',  '', 1, Now(),  '127.0.0.1', '' 
UNION ALL SELECT 12, 'MP005',1,2,2,'전기 및 제어공학과', '',  '', 1, Now(),  '127.0.0.1', '' 
UNION ALL SELECT 13, 'MP006',1,2,2,'전자·정보통신공학과', '',  '', 1, Now(),  '127.0.0.1', '' 
UNION ALL SELECT 14, 'MP007',1,2,3,'원예과학과', '',  '', 1, Now(),  '127.0.0.1', '' 
UNION ALL SELECT 15, 'MP008',1,2,3,'식의약자원개발학과', '',  '', 1, Now(),  '127.0.0.1', '' 
UNION ALL SELECT 16, 'MP009',1,2,4,'도시 및 지역개발학과', '',  '', 1, Now(),  '127.0.0.1', '' 
UNION ALL SELECT 17, 'MP010',1,2,4,'건축학과', '',  '', 1, Now(),  '127.0.0.1', ''
--순천대학교
UNION ALL SELECT 18, 'SC001',0,3,0,'기타', '',  '', 1, Now(),  '127.0.0.1', '' 
UNION ALL SELECT 19, 'SC002',0,3,1,'정보통신·멀티미디어공학부', '',  '', 1, Now(),  '127.0.0.1', '' 
UNION ALL SELECT 20, 'SC003',1,3,1,'컴퓨터공학과', '',  '', 1, Now(),  '127.0.0.1', '' 
UNION ALL SELECT 21, 'SC004',0,3,2,'전기전자공학부', '',  '', 1, Now(),  '127.0.0.1', '' 
UNION ALL SELECT 22, 'SC005',0,3,2,'고분자·화학공학부', '',  '', 1, Now(),  '127.0.0.1', '' 
UNION ALL SELECT 23, 'SC006',1,3,3,'산업기계공학과', '',  '', 1, Now(),  '127.0.0.1', '' 
UNION ALL SELECT 24, 'SC007',1,3,3,'동물자원과학과', '', '', 1, Now(),  '127.0.0.1', '' 
UNION ALL SELECT 25, 'SC008',1,3,3,'생물환경학과', '',  '', 1, Now(),  '127.0.0.1', '' 
UNION ALL SELECT 26, 'SC009',1,3,3,'농업경제학과', '',  '', 1, Now(), '127.0.0.1', '' 
UNION ALL SELECT 27, 'SC010',0,3,4,'건축학부', '',  '', 1, Now(),  '127.0.0.1', ''
--전남대학교
UNION ALL SELECT 28, 'CN001',0,4,0,'기타', '',  '', 1, Now(),  '127.0.0.1', '' 
UNION ALL SELECT 29, 'CN002',0,4,1,'전자컴퓨터공학부', '',  '', 1, Now(),  '127.0.0.1', '' 
UNION ALL SELECT 30, 'CN003',1,4,2,'환경에너지공학과', '',  '', 1, Now(),  '127.0.0.1', '' 
UNION ALL SELECT 31, 'CN004',0,4,2,'기계공학부', '',  '', 1, Now(),  '127.0.0.1', '' 
UNION ALL SELECT 32, 'CN005',1,4,3,'지역∙바이오시스템공학과', '',  '', 1, Now(),  '127.0.0.1', '' 
UNION ALL SELECT 33, 'CN006',0,4,3,'동물자원학부', '',  '', 1, Now(),  '127.0.0.1', '' 
UNION ALL SELECT 34, 'CN007',0,4,4,'건축학부', '',  '', 1, Now(),  '127.0.0.1', '' 
UNION ALL SELECT 35, 'CN008',1,4,4,'지리학과', '',  '', 1, Now(),  '127.0.0.1', '' 
UNION ALL SELECT 36, 'CN009',0,4,4,'경제학부', '',  '', 1, Now(),  '127.0.0.1', ''
--호남대학교
UNION ALL SELECT 37, 'HN001',0,5,0,'기타', '',  '', 1, Now(),  '127.0.0.1', '' 
UNION ALL SELECT 38, 'HN002',1,5,1,'정보통신공학과', '',  '', 1, Now(),  '127.0.0.1', '' 
UNION ALL SELECT 39, 'HN003',1,5,1,'소프트웨어학과', '',  '', 1, Now(),  '127.0.0.1', '' 
UNION ALL SELECT 40, 'HN004',1,5,1,'전자공학과', '',  '', 1, Now(),  '127.0.0.1', '' 
UNION ALL SELECT 41, 'HN005',1,5,2,'전기공학과', '',  '', 1, Now(),  '127.0.0.1', '' 
UNION ALL SELECT 42, 'HN006',1,5,3,'바이오융합학과', '',  '', 1, Now(),  '127.0.0.1', '' 
UNION ALL SELECT 43, 'HN007',1,5,4,'건축학과', '',  '', 1, Now(),  '127.0.0.1', ''
UNION ALL SELECT 44, 'HN008',1,5,4,'토목환경공학과', '',  '', 1, Now(),  '127.0.0.1', '' 
--조선대학교
UNION ALL SELECT 45, 'CS001',0,6,0,'기타', '',  '', 1, Now(),  '127.0.0.1', ''
--광주대학교
UNION ALL SELECT 46, 'GJ001',0,7,0,'기타', '',  '', 1, Now(),  '127.0.0.1', ''

--2020.07.14 추가-조선대
UNION ALL SELECT 47, 'CS002',1,6,2,'전기공학과', '',  '', 1, Now(),  '127.0.0.1', ''
UNION ALL SELECT 48, 'CS003',1,6,2,'원자력공학과', '',  '', 1, Now(),  '127.0.0.1', ''
UNION ALL SELECT 49, 'CS004',1,6,4,'토목공학과', '',  '', 1, Now(),  '127.0.0.1', ''
UNION ALL SELECT 50, 'CS005',1,6,4,'건축학과(5년제)', '',  '', 1, Now(),  '127.0.0.1', ''
--2020.07.14 추가-광주대
UNION ALL SELECT 51, 'GJ002',1,7,3,'식품생명공학과', '',  '', 1, Now(),  '127.0.0.1', ''
UNION ALL SELECT 52, 'GJ003',1,7,4,'도시계획부동산학과', '',  '', 1, Now(),  '127.0.0.1', ''
) X
WHERE NOT EXISTS (SELECT * FROM public.setting WHERE classification='DB' AND key ='setting' AND attribute1='true');
SELECT pg_catalog.setval('public.department_seq', 53, false)
WHERE NOT EXISTS (SELECT * FROM public.setting WHERE classification='DB' AND key ='setting' AND attribute1='true');

/* 테스트용 입력 데이터 끝 */
--직원
/*
INSERT INTO public.staff(seq, id, password, name, name_en, employee_no, phone, email, userlevel_id, university_seq, department_seq, note, use_class, inserted, inserted_id, inserted_ip, updated, updated_id, updated_ip) 
SELECT X.*
FROM(
          SELECT nextval('staff_seq'), 'supervisor', '$2a$10$DJsY5grh92cy1ICFz2qi6uzIXn6iCvI5pvj0/F93KUT.LJa0/rxni','시스템관리자', '', '20190001','010-0000-0000','supervisor@system-clu.com',999, null, null,'', 1, Now(), null, '127.0.0.1', null, null, ''
UNION ALL SELECT nextval('staff_seq'), 'admin', '$2a$10$DJsY5grh92cy1ICFz2qi6uzIXn6iCvI5pvj0/F93KUT.LJa0/rxni','총괄관리자', '', '20190001','010-0000-0000','admin@system-clu.com',990, null, null, '', 1, Now(), null, '127.0.0.1', null, null, ''
UNION ALL SELECT nextval('staff_seq'), 'director', '$2a$10$DJsY5grh92cy1ICFz2qi6uzIXn6iCvI5pvj0/F93KUT.LJa0/rxni','관리자', '', '20190003', '010-1111-1111','admin@system-clu.com',501, 4, null, '', 1, Now(), null, '127.0.0.1', null, null, ''
UNION ALL SELECT nextval('staff_seq'), 'manager', '$2a$10$DJsY5grh92cy1ICFz2qi6uzIXn6iCvI5pvj0/F93KUT.LJa0/rxni','담당자', '', '20190003', '010-2222-2222','manager@system-clu.com',401, 4, 36, '', 1, Now(), null, '127.0.0.1', null, null, ''
) X
WHERE NOT EXISTS (SELECT * FROM public.setting WHERE classification='DB' AND key ='setting' AND attribute1='true');
*/
INSERT INTO public.staff(seq, id, password, name, name_en, phone, email, userlevel_id, university_seq, course_seq, department_seq, position_code,note, use_class, inserted, inserted_id, inserted_ip, updated, updated_id, updated_ip)
SELECT nextval('staff_seq'), 'supervisor', '$2a$10$DJsY5grh92cy1ICFz2qi6uzIXn6iCvI5pvj0/F93KUT.LJa0/rxni','시스템관리자', '', '010-0000-0000','supervisor@system-clu.com',999, 0, null, null,11, '', 1, Now(), null, '127.0.0.1', null, null, ''
WHERE NOT EXISTS (SELECT * FROM public.setting WHERE classification='DB' AND key ='setting' AND attribute1='true');
INSERT INTO public.staff(seq, id, password, name, name_en, phone, email, userlevel_id, university_seq, course_seq, department_seq, position_code,note, use_class, inserted, inserted_id, inserted_ip, updated, updated_id, updated_ip) 
SELECT nextval('staff_seq'), 'admin', '$2a$10$DJsY5grh92cy1ICFz2qi6uzIXn6iCvI5pvj0/F93KUT.LJa0/rxni','총괄관리자', '', '010-0000-0000','admin@system-clu.com',990, 0, null, null, 11, '', 1, Now(), null, '127.0.0.1', null, null, ''
WHERE NOT EXISTS (SELECT * FROM public.setting WHERE classification='DB' AND key ='setting' AND attribute1='true');
INSERT INTO public.staff(seq, id, password, name, name_en, phone, email, userlevel_id, university_seq, course_seq, department_seq, position_code,note, use_class, inserted, inserted_id, inserted_ip, updated, updated_id, updated_ip) 
SELECT nextval('staff_seq'), 'director', '$2a$10$DJsY5grh92cy1ICFz2qi6uzIXn6iCvI5pvj0/F93KUT.LJa0/rxni','관리자', '', '010-1111-1111','admin@system-clu.com',701, 1, null, null, 5, '', 1, Now(), null, '127.0.0.1', null, null, ''
WHERE NOT EXISTS (SELECT * FROM public.setting WHERE classification='DB' AND key ='setting' AND attribute1='true');
INSERT INTO public.staff(seq, id, password, name, name_en, phone, email, userlevel_id, university_seq, course_seq, department_seq, position_code,note, use_class, inserted, inserted_id, inserted_ip, updated, updated_id, updated_ip) 
SELECT nextval('staff_seq'), 'trackmanager', '$2a$10$DJsY5grh92cy1ICFz2qi6uzIXn6iCvI5pvj0/F93KUT.LJa0/rxni','트랙담당자', '', '010-2222-2222','trackmanager@system-clu.com',501, 4, 1, null, 5, '', 1, Now(), null, '127.0.0.1', null, null, ''
WHERE NOT EXISTS (SELECT * FROM public.setting WHERE classification='DB' AND key ='setting' AND attribute1='true');
INSERT INTO public.staff(seq, id, password, name, name_en, phone, email, userlevel_id, university_seq, course_seq, department_seq, position_code, note, use_class, inserted, inserted_id, inserted_ip, updated, updated_id, updated_ip) 
SELECT nextval('staff_seq'), 'manager', '$2a$10$DJsY5grh92cy1ICFz2qi6uzIXn6iCvI5pvj0/F93KUT.LJa0/rxni','담당자', '', '010-3333-3333','manager@system-clu.com',301, 4, 1, 29,19, '', 1, Now(), null, '127.0.0.1', null, null, ''
WHERE NOT EXISTS (SELECT * FROM public.setting WHERE classification='DB' AND key ='setting' AND attribute1='true');
/*
INSERT INTO public.staff(seq, id, password, name, name_en, employee_no, phone, email, userlevel_id, university_seq, department_seq, note, use_class, inserted, inserted_id, inserted_ip, updated, updated_id, updated_ip) 
SELECT nextval('staff_seq'), 'manager2', '$2a$10$DJsY5grh92cy1ICFz2qi6uzIXn6iCvI5pvj0/F93KUT.LJa0/rxni','담당자2', '', '20190003', '010-2222-2222','manager2@system-clu.com',401, 1, 4,'', 1, Now(), null, '127.0.0.1', null, null, ''
WHERE NOT EXISTS (SELECT * FROM public.setting WHERE classification='DB' AND key ='setting' AND attribute1='true');
INSERT INTO public.staff(seq, id, password, name, name_en, employee_no, phone, email, userlevel_id, university_seq, department_seq, note, use_class, inserted, inserted_id, inserted_ip, updated, updated_id, updated_ip) 
SELECT nextval('staff_seq'), 'manager3', '$2a$10$DJsY5grh92cy1ICFz2qi6uzIXn6iCvI5pvj0/F93KUT.LJa0/rxni','담당자3', '', '20190003', '010-2222-2222','manager3@system-clu.com',401, 2, 17,'', 1, Now(), null, '127.0.0.1', null, null, ''
WHERE NOT EXISTS (SELECT * FROM public.setting WHERE classification='DB' AND key ='setting' AND attribute1='true');
INSERT INTO public.staff(seq, id, password, name, name_en, employee_no, phone, email, userlevel_id, university_seq, department_seq, note, use_class, inserted, inserted_id, inserted_ip, updated, updated_id, updated_ip) 
SELECT nextval('staff_seq'), 'manager4', '$2a$10$DJsY5grh92cy1ICFz2qi6uzIXn6iCvI5pvj0/F93KUT.LJa0/rxni','담당자4', '', '20190003', '010-2222-2222','manager4@system-clu.com',401, 3, 21,'', 1, Now(), null, '127.0.0.1', null, null, ''
WHERE NOT EXISTS (SELECT * FROM public.setting WHERE classification='DB' AND key ='setting' AND attribute1='true');
INSERT INTO public.staff(seq, id, password, name, name_en, employee_no, phone, email, userlevel_id, university_seq, department_seq, note, use_class, inserted, inserted_id, inserted_ip, updated, updated_id, updated_ip) 
SELECT nextval('staff_seq'), 'manager5', '$2a$10$DJsY5grh92cy1ICFz2qi6uzIXn6iCvI5pvj0/F93KUT.LJa0/rxni','담당자5', '', '20190003', '010-2222-2222','manager5@system-clu.com',401, 5, 38,'', 1, Now(), null, '127.0.0.1', null, null, ''
WHERE NOT EXISTS (SELECT * FROM public.setting WHERE classification='DB' AND key ='setting' AND attribute1='true');
*/

--만족도 템플릿 메인 테이블 셋팅
INSERT INTO public.satisfactiontemplate(seq, title, sub_title, type, note, use_class, inserted, inserted_id, inserted_ip) 
SELECT X.*
FROM(
          SELECT 1 seq, '만족도조사(일반)' 		title, '' sub_title, '일반' 		"type", '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT 2 seq, '만족도조사(특강)' 		title, '' sub_title, '특강' 		"type", '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT 3 seq, '만족도조사(기업탐방)'	title, '' sub_title, '기업탐방'	"type", '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
) X
WHERE NOT EXISTS (SELECT * FROM public.setting WHERE classification='DB' AND key ='setting' AND attribute1='true');

SELECT pg_catalog.setval('public.satisfactiontemplate_seq', 4, false)
WHERE NOT EXISTS (SELECT * FROM public.setting WHERE classification='DB' AND key ='setting' AND attribute1='true');

--만족도 템플릿 상세 테이블 셋팅
INSERT INTO public.satisfactiontemplatedetail(seq, satisfaction_template_seq, no, content, note, use_class, inserted, inserted_id, inserted_ip) 
SELECT X.*
FROM(
          SELECT  1 seq, 1 satisfaction_template_seq, 1 "no", '프로그램에 대하여 전반적으로 만족한다.' 						"content", '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT  2 seq, 1 satisfaction_template_seq, 2 "no", '향후 본 프로그램(및 유사 프로그램)이 개설된다면 주변인에게 추천하고 싶다.'	"content", '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT  3 seq, 1 satisfaction_template_seq, 3 "no", '기회가 된다면 이와 같은 프로그램 또는 후속 프로그램에 참여할 것이다.' 	"content", '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT  4 seq, 1 satisfaction_template_seq, 4 "no", '본 프로그램이 진로탐색 및 취업준비에 도움이 되었다.' 				"content", '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT  5 seq, 1 satisfaction_template_seq, 5 "no", '프로그램 내용 및 일정이 알차고 유익했다.' 						"content", '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT  6 seq, 2 satisfaction_template_seq, 1 "no", '강의 프로그램에 대하여 전반적으로 만족한다.' 					"content", '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT  7 seq, 2 satisfaction_template_seq, 2 "no", '향후 본 교육과정( 및 유사과정)이 개설된다면 주변인에게 추천하고 싶다.'	"content", '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT  8 seq, 2 satisfaction_template_seq, 3 "no", '기회가 된다면 이와 같은 프로그램 또는 후속 프로그램에 참여할 것이다.' 	"content", '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT  9 seq, 2 satisfaction_template_seq, 4 "no", '본 강의가 진로탐색 및 취업준비에 도움이 되었다.' 					"content", '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT 10 seq, 2 satisfaction_template_seq, 5 "no", '강사의 강의내용이 주제에 맞게 구성되었다.' 						"content", '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT 11 seq, 2 satisfaction_template_seq, 6 "no", '강사는 교육내용을 이해하기 쉽게 전달하였다.' 					"content", '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT 12 seq, 3 satisfaction_template_seq, 1 "no", '탐방 산업체/연구소/기관에 대해 이해할 수 있었다.' 				"content", '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT 13 seq, 3 satisfaction_template_seq, 2 "no", '탐방처의 담당자는 친절하고 자세한 설명으로 이해를 도와주었다.' 		"content", '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT 14 seq, 3 satisfaction_template_seq, 3 "no", '탐방 일정이 알차고 유익했다.' 								"content", '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT 15 seq, 3 satisfaction_template_seq, 4 "no", '본 탐방이 진로탐색에 도움이 되었다.' 							"content", '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT 16 seq, 3 satisfaction_template_seq, 5 "no", '탐방이 전반적으로 만족스러웠다.' 							"content", '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
) X
WHERE NOT EXISTS (SELECT * FROM public.setting WHERE classification='DB' AND key ='setting' AND attribute1='true');

SELECT pg_catalog.setval('public.satisfactiontemplatedetail_seq', 17, false)
WHERE NOT EXISTS (SELECT * FROM public.setting WHERE classification='DB' AND key ='setting' AND attribute1='true');

--메뉴관련 추가작업 시작--------------------------

--기능 아이템
INSERT INTO public.function_item(seq, id, name, note, use_class, inserted, inserted_id, inserted_ip) 
SELECT X.*
FROM(
          SELECT  1 seq, 'f000001' id, '조회' "name", '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT  2 seq, 'f000002' id, '등록' "name", '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT  3 seq, 'f000003' id, '수정' "name", '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT  4 seq, 'f000004' id, '삭제' "name", '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT  5 seq, 'f000005' id, '출력' "name", '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
) X
WHERE NOT EXISTS (SELECT * FROM public.setting WHERE classification='DB' AND key ='setting' AND attribute1='true');

SELECT pg_catalog.setval('public.function_item_seq', 6, false)
WHERE NOT EXISTS (SELECT * FROM public.setting WHERE classification='DB' AND key ='setting' AND attribute1='true');

----메뉴 아이템
INSERT INTO public.menu_item(seq, id, name, depth, display_order, path, note, use_class, inserted, inserted_id, inserted_ip) 
SELECT X.*
FROM(
		  SELECT   1   seq, 'm001000' id,  '프로그램 관리'      "name", 0 "depth", 1 display_order, '#' path, '' note,  1  use_class, Now() inserted, 2 inserted_id, '127.0.0.7' inserted_ip
UNION ALL SELECT   2   seq, 'm001001' id,  '전체 프로그램'      "name", 1 "depth", 2 display_order, '/programs/manage/program-manage.html' path, '' note,  1  use_class, Now() inserted, 2 inserted_id, '127.0.0.7' inserted_ip
UNION ALL SELECT   3   seq, 'm001002' id,  '프로그램 총괄 관리'      "name", 1 "depth", 3 display_order, '/programs/total/program-manage-all.html' path, '' note,  1  use_class, Now() inserted, 2 inserted_id, '127.0.0.7' inserted_ip
UNION ALL SELECT   4   seq, 'm001003' id,  '프로그램 변경'      "name", 1 "depth", 4 display_order, '/programs/change/program-change.html' path, '' note,  1  use_class, Now() inserted, 2 inserted_id, '127.0.0.7' inserted_ip
UNION ALL SELECT   5   seq, 'm001004' id,  '프로그램 참여 학생 목록'     "name", 1 "depth", 5 display_order, '/programs/apply/program-apply.html' path, '' note,  1  use_class, Now() inserted, 2 inserted_id, '127.0.0.7' inserted_ip
UNION ALL SELECT   6   seq, 'm002000' id,  '프로그램 후기'      "name", 0 "depth", 6 display_order, '#' path, '' note,  1  use_class, Now() inserted, 2 inserted_id, '127.0.0.7' inserted_ip
UNION ALL SELECT   7   seq, 'm002001' id,  '활동 수기 관리'      "name", 1 "depth", 7 display_order, '/satisfactions/reviews/review-list.html' path, '' note,  1  use_class, Now() inserted, 2 inserted_id, '127.0.0.7' inserted_ip
UNION ALL SELECT   8   seq, 'm002002' id,  '만족도 템플릿 관리'      "name", 1 "depth", 8 display_order, '/satisfactions/pattern/satisfaction-template-list.html' path, '' note,  1  use_class, Now() inserted, 2 inserted_id, '127.0.0.7' inserted_ip
UNION ALL SELECT   9   seq, 'm002003' id,  '만족도 관리'      "name", 1 "depth", 9 display_order, '/satisfactions/manage/satisfaction-list.html' path, '' note,  1  use_class, Now() inserted, 2 inserted_id, '127.0.0.7' inserted_ip
UNION ALL SELECT   10   seq, 'm003000' id,  '보고서'      "name", 0 "depth", 10 display_order, '#' path, '' note,  0  use_class, Now() inserted, 2 inserted_id, '127.0.0.7' inserted_ip
UNION ALL SELECT   11   seq, 'm003001' id,  '중간보고서'      "name", 1 "depth", 11 display_order, '/report/progress/report.html' path, '' note,  0  use_class, Now() inserted, 2 inserted_id, '127.0.0.7' inserted_ip
UNION ALL SELECT   12   seq, 'm003002' id,  '최종보고서'      "name", 1 "depth", 12 display_order, '/report/complete/report.html' path, '' note,  0  use_class, Now() inserted, 2 inserted_id, '127.0.0.7' inserted_ip
UNION ALL SELECT   13   seq, 'm004000' id,  '성과지표'      "name", 0 "depth", 13 display_order, '#' path, '' note,  0  use_class, Now() inserted, 2 inserted_id, '127.0.0.7' inserted_ip
UNION ALL SELECT   14   seq, 'm004001' id, '사업별 프로그램 운영 현황'      "name", 1 "depth", 14 display_order, '' path, '' note,  0  use_class, Now() inserted, 2 inserted_id, '127.0.0.7' inserted_ip
UNION ALL SELECT   15   seq, 'm004002' id, '사업별 프로그램 운영 세부 현황'      "name", 1 "depth", 15 display_order, '' path, '' note,  0  use_class, Now() inserted, 2 inserted_id, '127.0.0.7' inserted_ip
UNION ALL SELECT   16   seq, 'm004003' id, '단위사업별 프로그램 운영 현황'      "name", 1 "depth", 16 display_order, '' path, '' note,  0  use_class, Now() inserted, 2 inserted_id, '127.0.0.7' inserted_ip
UNION ALL SELECT   17   seq, 'm004004' id, '단위사업별 프로그램 운영 세부 현황'      "name", 1 "depth", 17 display_order, '' path, '' note,  0  use_class, Now() inserted, 2 inserted_id, '127.0.0.7' inserted_ip
UNION ALL SELECT   18   seq, 'm004005' id, '지역사회연계협력교류실적'      "name", 1 "depth", 18 display_order, '' path, '' note,  0  use_class, Now() inserted, 2 inserted_id, '127.0.0.7' inserted_ip
UNION ALL SELECT   19   seq, 'm004006' id, '트랙신청학생 수'      "name", 1 "depth", 19 display_order, '' path, '' note,  0  use_class, Now() inserted, 2 inserted_id, '127.0.0.7' inserted_ip
UNION ALL SELECT   20   seq, 'm004007' id, '단위사업별 프로그램 참여학생 수'      "name", 1 "depth", 20 display_order, '' path, '' note,  0  use_class, Now() inserted, 2 inserted_id, '127.0.0.7' inserted_ip
UNION ALL SELECT   21   seq, 'm004008' id, '사업별 프로그램 참여학생수'      "name", 1 "depth", 21 display_order, '' path, '' note,  0  use_class, Now() inserted, 2 inserted_id, '127.0.0.7' inserted_ip
UNION ALL SELECT   22   seq, 'm004009' id, '학생 취업자 수'      "name", 1 "depth", 22 display_order, '' path, '' note,  0  use_class, Now() inserted, 2 inserted_id, '127.0.0.7' inserted_ip
UNION ALL SELECT   23   seq, 'm004010' id, '학생 참여 현황'      "name", 1 "depth", 23 display_order, '' path, '' note,  0  use_class, Now() inserted, 2 inserted_id, '127.0.0.7' inserted_ip
UNION ALL SELECT   24   seq, 'm004011' id, '프로그램 현황'      "name", 1 "depth", 24 display_order, '' path, '' note,  0  use_class, Now() inserted, 2 inserted_id, '127.0.0.7' inserted_ip
UNION ALL SELECT   25   seq, 'm005000' id,  '장학금 관리'      "name", 0 "depth", 25 display_order, '#' path, '' note,  1  use_class, Now() inserted, 2 inserted_id, '127.0.0.7' inserted_ip
UNION ALL SELECT   26   seq, 'm005001' id, '장학금 신청 목록'      "name", 1 "depth", 26 display_order, '/scholarship/manage/scholarship-list.html' path, '' note,  1  use_class, Now() inserted, 2 inserted_id, '127.0.0.7' inserted_ip
UNION ALL SELECT   27   seq, 'm006000' id,  '예산 관리'      "name", 0 "depth", 27 display_order, '#' path, '' note,  1  use_class, Now() inserted, 2 inserted_id, '127.0.0.7' inserted_ip
UNION ALL SELECT   28   seq, 'm006001' id, '총 사업비 지급 신청 목록'      "name", 1 "depth", 28 display_order, '/budgets/plan/budget-plans.html' path, '' note,  1  use_class, Now() inserted, 2 inserted_id, '127.0.0.7' inserted_ip
UNION ALL SELECT   29   seq, 'm006002' id, '예산 내역[대학교/프로그램 비목]'     "name", 1 "depth", 29 display_order, '/budgets/info/budgetinfo-univ-list.html' path, '' note,  1  use_class, Now() inserted, 2 inserted_id, '127.0.0.7' inserted_ip
UNION ALL SELECT   30   seq, 'm006003' id, '예산 내역[대학교/트랙/프로그램 비목]'      "name", 1 "depth", 30 display_order, '/budgets/info/budgetinfo-course-list.html' path, '' note,  1  use_class, Now() inserted, 2 inserted_id, '127.0.0.7' inserted_ip
UNION ALL SELECT   31   seq, 'm006004' id, '예산 내역[프로그램 비목]'      "name", 1 "depth", 31 display_order, '' path, '' note,  0  use_class, Now() inserted, 2 inserted_id, '127.0.0.7' inserted_ip
UNION ALL SELECT   32   seq, 'm007000' id,  '사용자 관리'      "name", 0 "depth", 32 display_order, '#' path, '' note,  1  use_class, Now() inserted, 2 inserted_id, '127.0.0.7' inserted_ip
UNION ALL SELECT   33   seq, 'm007001' id, '학생 목록'     "name", 1 "depth", 33 display_order, '/users/student/student-list.html' path, '' note,  1  use_class, Now() inserted, 2 inserted_id, '127.0.0.7' inserted_ip
UNION ALL SELECT   34   seq, 'm007002' id, '관리자 목록'      "name", 1 "depth", 34 display_order, '/users/staff/staff-list.html' path, '' note,  1  use_class, Now() inserted, 2 inserted_id, '127.0.0.7' inserted_ip
UNION ALL SELECT   35   seq, 'm007003' id, '연락망'      "name", 1 "depth", 35 display_order, '/users/contact/staff-contact-list.html' path, '' note,  1  use_class, Now() inserted, 2 inserted_id, '127.0.0.7' inserted_ip
UNION ALL SELECT   36   seq, 'm008000' id,  '게시판 관리'      "name", 0 "depth", 36 display_order, '#' path, '' note,  1  use_class, Now() inserted, 2 inserted_id, '127.0.0.7' inserted_ip
UNION ALL SELECT   37   seq, 'm008001' id, '공지사항'     "name", 1 "depth", 37 display_order, '/boards/announce/announce.html' path, '' note,  1  use_class, Now() inserted, 2 inserted_id, '127.0.0.7' inserted_ip
UNION ALL SELECT   38   seq, 'm008002' id, '공개 자료실'      "name", 1 "depth", 38 display_order, '/boards/public/public-storage.html' path, '' note,  1  use_class, Now() inserted, 2 inserted_id, '127.0.0.7' inserted_ip
UNION ALL SELECT   39   seq, 'm008003' id, '회원 공개 자료실'      "name", 1 "depth", 39 display_order, '/boards/private/private-storage.html' path, '' note,  1  use_class, Now() inserted, 2 inserted_id, '127.0.0.7' inserted_ip
UNION ALL SELECT   40   seq, 'm008004' id, '보도 자료실'      "name", 1 "depth", 40 display_order, '/boards/report/report.html' path, '' note,  1  use_class, Now() inserted, 2 inserted_id, '127.0.0.7' inserted_ip
UNION ALL SELECT   41   seq, 'm009000' id,  '메뉴 권한 관리'      "name", 0 "depth", 41 display_order, '#' path, '' note,  1  use_class, Now() inserted, 2 inserted_id, '127.0.0.7' inserted_ip
UNION ALL SELECT   42   seq, 'm009001' id, '기능 관리'      "name", 1 "depth", 42 display_order, '' path, '' note,  1  use_class, Now() inserted, 2 inserted_id, '127.0.0.7' inserted_ip
UNION ALL SELECT   43   seq, 'm009002' id, '메뉴 관리'      "name", 1 "depth", 43 display_order, '' path, '' note,  1  use_class, Now() inserted, 2 inserted_id, '127.0.0.7' inserted_ip
UNION ALL SELECT   44   seq, 'm009003' id, '메뉴 기능 관리'      "name", 1 "depth", 44 display_order, '' path, '' note,  1  use_class, Now() inserted, 2 inserted_id, '127.0.0.7' inserted_ip
UNION ALL SELECT   45   seq, 'm009004' id, '그룹 권한 관리'      "name", 1 "depth", 45 display_order, '' path, '' note,  1  use_class, Now() inserted, 2 inserted_id, '127.0.0.7' inserted_ip
UNION ALL SELECT   46   seq, 'm010000' id,  '시스템 관리'      "name", 0 "depth", 46 display_order, '#' path, '' note,  1  use_class, Now() inserted, 2 inserted_id, '127.0.0.7' inserted_ip
UNION ALL SELECT   47   seq, 'm010001' id, '연차관리'     "name", 1 "depth", 47 display_order, '/systems/annual/annual-list.html' path, '' note,  1  use_class, Now() inserted, 2 inserted_id, '127.0.0.7' inserted_ip
UNION ALL SELECT   48   seq, 'm010002' id, '통합코드 관리'      "name", 1 "depth", 48 display_order, '/systems/code/code-list.html' path, '' note,  1  use_class, Now() inserted, 2 inserted_id, '127.0.0.7' inserted_ip
UNION ALL SELECT   49   seq, 'm010003' id, '대학교 코드 관리'      "name", 1 "depth", 49 display_order, '/systems/code/university-code-list.html' path, '' note,  1  use_class, Now() inserted, 2 inserted_id, '127.0.0.7' inserted_ip
UNION ALL SELECT   50   seq, 'm010004' id, '학부/학과 코드 관리'      "name", 1 "depth", 50 display_order, '/systems/code/department-list.html' path, '' note,  1  use_class, Now() inserted, 2 inserted_id, '127.0.0.7' inserted_ip
UNION ALL SELECT   51   seq, 'm010005' id, '트랙 코드 관리'      "name", 1 "depth", 51 display_order, '/systems/code/course-list.html' path, '' note,  1  use_class, Now() inserted, 2 inserted_id, '127.0.0.7' inserted_ip
UNION ALL SELECT   52   seq, 'm011000' id,  '회원 정보'      "name", 0 "depth", 52 display_order, '#' path, '' note,  1  use_class, Now() inserted, 2 inserted_id, '127.0.0.7' inserted_ip
UNION ALL SELECT   53   seq, 'm011001' id,  '정보수정'     "name", 1 "depth", 53 display_order, '/memberInfo/memberInfo.html' path, '' note,  1  use_class, Now() inserted, 2 inserted_id, '127.0.0.7' inserted_ip
) X
WHERE NOT EXISTS (SELECT * FROM public.setting WHERE classification='DB' AND key ='setting' AND attribute1='true');

SELECT pg_catalog.setval('public.menu_item_seq', 54, false)
WHERE NOT EXISTS (SELECT * FROM public.setting WHERE classification='DB' AND key ='setting' AND attribute1='true');


--메뉴 기능 아이템
INSERT INTO public.menu_function(seq, menu_item_seq, function_item_seq, note, use_class, inserted, inserted_id, inserted_ip) 
SELECT X.*
FROM(
		  SELECT  1   seq,   1  memu_item_seq,  1    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   2   seq,   1  memu_item_seq,  2    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   3   seq,   1  memu_item_seq,  3    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   4   seq,   1  memu_item_seq,  4    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT  5   seq,   1  memu_item_seq,  5    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   6   seq,   2  memu_item_seq,  1    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   7   seq,   2  memu_item_seq,  2    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   8   seq,   2  memu_item_seq,  3    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT  9   seq,   2  memu_item_seq,  4    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   10   seq,   2  memu_item_seq,  5    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   11   seq,   3  memu_item_seq,  1    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   12   seq,   3  memu_item_seq,  2    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT  13   seq,   3  memu_item_seq,  3    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   14   seq,   3  memu_item_seq,  4    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   15   seq,   3  memu_item_seq,  5    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   16   seq,   4  memu_item_seq,  1    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT  17   seq,   4  memu_item_seq,  2    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   18   seq,   4  memu_item_seq,  3    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   19   seq,   4  memu_item_seq,  4    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   20   seq,   4  memu_item_seq,  5    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT  21   seq,   5  memu_item_seq,  1    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   22   seq,   5  memu_item_seq,  2    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   23   seq,   5  memu_item_seq,  3    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   24   seq,   5  memu_item_seq,  4    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT  25   seq,   5  memu_item_seq,  5    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT  26   seq,   6  memu_item_seq,  1    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   27   seq,   6  memu_item_seq,  2    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   28   seq,   6  memu_item_seq,  3    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   29   seq,   6  memu_item_seq,  4    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT  30   seq,   6  memu_item_seq,  5    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT  31   seq,   7  memu_item_seq,  1    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   32   seq,   7  memu_item_seq,  2    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   33   seq,   7  memu_item_seq,  3    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   34   seq,   7  memu_item_seq,  4    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT  35   seq,   7  memu_item_seq,  5    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT  36   seq,   8  memu_item_seq,  1    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   37   seq,   8  memu_item_seq,  2    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   38   seq,   8  memu_item_seq,  3    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   39   seq,   8  memu_item_seq,  4    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT  40   seq,   8  memu_item_seq,  5    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT  41   seq,   9  memu_item_seq,  1    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   42   seq,   9  memu_item_seq,  2    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   43   seq,   9  memu_item_seq,  3    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   44   seq,   9  memu_item_seq,  4    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT  45   seq,   9  memu_item_seq,  5    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT  46   seq,   10  memu_item_seq,  1    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   47   seq,   10  memu_item_seq,  2    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   48   seq,   10  memu_item_seq,  3    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   49   seq,   10  memu_item_seq,  4    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT  50   seq,   10  memu_item_seq,  5    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT  51   seq,   11  memu_item_seq,  1    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   52   seq,   11  memu_item_seq,  2    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   53   seq,   11  memu_item_seq,  3    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   54   seq,   11  memu_item_seq,  4    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT  55   seq,   11  memu_item_seq,  5    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT  56   seq,   12  memu_item_seq,  1    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   57   seq,   12  memu_item_seq,  2    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   58   seq,   12  memu_item_seq,  3    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   59   seq,   12  memu_item_seq,  4    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT  60   seq,   12  memu_item_seq,  5    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT  61   seq,   13  memu_item_seq,  1    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   62   seq,   13  memu_item_seq,  2    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   63   seq,   13  memu_item_seq,  3    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   64   seq,   13  memu_item_seq,  4    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT  65   seq,   13  memu_item_seq,  5    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT  66   seq,   14  memu_item_seq,  1    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   67   seq,   14  memu_item_seq,  2    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   68   seq,   14  memu_item_seq,  3    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   69   seq,   14  memu_item_seq,  4    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT  70   seq,   14  memu_item_seq,  5    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT  71   seq,   15  memu_item_seq,  1    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   72   seq,   15  memu_item_seq,  2    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   73   seq,   15  memu_item_seq,  3    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   74   seq,   15  memu_item_seq,  4    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT  75   seq,   15  memu_item_seq,  5    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT  76   seq,   16  memu_item_seq,  1    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   77   seq,   16  memu_item_seq,  2    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   78   seq,   16  memu_item_seq,  3    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   79   seq,   16  memu_item_seq,  4    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT  80   seq,   16  memu_item_seq,  5    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT  81   seq,   17  memu_item_seq,  1    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   82   seq,   17  memu_item_seq,  2    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   83   seq,   17  memu_item_seq,  3    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   84   seq,   17  memu_item_seq,  4    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT  85   seq,   17  memu_item_seq,  5    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT  86   seq,   18  memu_item_seq,  1    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   87   seq,   18  memu_item_seq,  2    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   88   seq,   18  memu_item_seq,  3    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   89   seq,   18  memu_item_seq,  4    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT  90   seq,   18  memu_item_seq,  5    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT  91   seq,   19  memu_item_seq,  1    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   92   seq,   19  memu_item_seq,  2    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   93   seq,   19  memu_item_seq,  3    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   94   seq,   19  memu_item_seq,  4    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT  95   seq,   19  memu_item_seq,  5    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT  96   seq,   20  memu_item_seq,  1    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   97   seq,   20  memu_item_seq,  2    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   98   seq,   20  memu_item_seq,  3    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   99   seq,   20  memu_item_seq,  4    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT  100   seq,   20  memu_item_seq,  5    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT  101   seq,   21  memu_item_seq,  1    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   102   seq,   21  memu_item_seq,  2    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   103   seq,   21  memu_item_seq,  3    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   104   seq,   21  memu_item_seq,  4    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT  105   seq,   21  memu_item_seq,  5    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT  106   seq,   22  memu_item_seq,  1    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   107   seq,   22  memu_item_seq,  2    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   108   seq,   22  memu_item_seq,  3    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   109   seq,   22  memu_item_seq,  4    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT  110   seq,   22  memu_item_seq,  5    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT  111   seq,   23  memu_item_seq,  1    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   112   seq,   23  memu_item_seq,  2    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   113   seq,   23  memu_item_seq,  3    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   114   seq,   23  memu_item_seq,  4    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT  115   seq,   23  memu_item_seq,  5    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT  116   seq,   24  memu_item_seq,  1    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   117   seq,   24  memu_item_seq,  2    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   118   seq,   24  memu_item_seq,  3    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   119   seq,   24  memu_item_seq,  4    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT  120   seq,   24  memu_item_seq,  5    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT  121   seq,   25  memu_item_seq,  1    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   122   seq,   25  memu_item_seq,  2    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   123   seq,   25  memu_item_seq,  3    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   124   seq,   25  memu_item_seq,  4    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT  125   seq,   25  memu_item_seq,  5    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT  126   seq,   26  memu_item_seq,  1    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   127   seq,   26  memu_item_seq,  2    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   128   seq,   26  memu_item_seq,  3    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   129   seq,   26  memu_item_seq,  4    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT  130   seq,   26  memu_item_seq,  5    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT  131   seq,   27  memu_item_seq,  1    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   132   seq,   27  memu_item_seq,  2    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   133   seq,   27  memu_item_seq,  3    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   134   seq,   27  memu_item_seq,  4    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT  135   seq,   27  memu_item_seq,  5    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT  136   seq,   28  memu_item_seq,  1    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   137   seq,   28  memu_item_seq,  2    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   138   seq,   28  memu_item_seq,  3    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   139   seq,   28  memu_item_seq,  4    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT  140   seq,   28  memu_item_seq,  5    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT  141   seq,   29  memu_item_seq,  1    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   142   seq,   29  memu_item_seq,  2    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   143   seq,   29  memu_item_seq,  3    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   144   seq,   29  memu_item_seq,  4    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT  145   seq,   29  memu_item_seq,  5    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT  146   seq,   30  memu_item_seq,  1    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   147   seq,   30  memu_item_seq,  2    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   148   seq,   30  memu_item_seq,  3    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   149   seq,   30  memu_item_seq,  4    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT  150   seq,   30  memu_item_seq,  5    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT  151   seq,   31  memu_item_seq,  1    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   152   seq,   31  memu_item_seq,  2    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   153   seq,   31  memu_item_seq,  3    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   154   seq,   31  memu_item_seq,  4    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT  155   seq,   31  memu_item_seq,  5    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT  156   seq,   32  memu_item_seq,  1    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   157   seq,   32  memu_item_seq,  2    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   158   seq,   32  memu_item_seq,  3    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   159   seq,   32  memu_item_seq,  4    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT  160   seq,   32  memu_item_seq,  5    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT  161   seq,   33  memu_item_seq,  1    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   162   seq,   33  memu_item_seq,  2    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   163   seq,   33  memu_item_seq,  3    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   164   seq,   33  memu_item_seq,  4    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT  165   seq,   33  memu_item_seq,  5    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT  166   seq,   34  memu_item_seq,  1    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   167   seq,   34  memu_item_seq,  2    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   168   seq,   34  memu_item_seq,  3    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   169   seq,   34  memu_item_seq,  4    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT  170   seq,   34  memu_item_seq,  5    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT  171   seq,   35  memu_item_seq,  1    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   172   seq,   35  memu_item_seq,  2    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   173   seq,   35  memu_item_seq,  3    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   174   seq,   35  memu_item_seq,  4    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT  175   seq,   35  memu_item_seq,  5    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT  176   seq,   36  memu_item_seq,  1    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   177   seq,   36  memu_item_seq,  2    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   178   seq,   36  memu_item_seq,  3    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   179   seq,   36  memu_item_seq,  4    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT  180   seq,   36  memu_item_seq,  5    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT  181   seq,   37  memu_item_seq,  1    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   182   seq,   37  memu_item_seq,  2    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   183   seq,   37  memu_item_seq,  3    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   184   seq,   37  memu_item_seq,  4    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT  185   seq,   37  memu_item_seq,  5    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT  186   seq,   38  memu_item_seq,  1    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   187   seq,   38  memu_item_seq,  2    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   188   seq,   38  memu_item_seq,  3    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   189   seq,   38  memu_item_seq,  4    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT  190   seq,   38  memu_item_seq,  5    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT  191   seq,   39  memu_item_seq,  1    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   192   seq,   39  memu_item_seq,  2    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   193   seq,   39  memu_item_seq,  3    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   194   seq,   39  memu_item_seq,  4    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT  195   seq,   39  memu_item_seq,  5    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT  196   seq,   40  memu_item_seq,  1    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   197   seq,   40  memu_item_seq,  2    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   198   seq,   40  memu_item_seq,  3    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   199   seq,   40  memu_item_seq,  4    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT  200   seq,   40  memu_item_seq,  5    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT  201   seq,   41  memu_item_seq,  1    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   202   seq,   41  memu_item_seq,  2    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   203   seq,   41  memu_item_seq,  3    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   204   seq,   41  memu_item_seq,  4    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT  205   seq,   41  memu_item_seq,  5    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT  206   seq,   42  memu_item_seq,  1    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   207   seq,   42  memu_item_seq,  2    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   208   seq,   42  memu_item_seq,  3    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   209   seq,   42  memu_item_seq,  4    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT  210   seq,   42  memu_item_seq,  5    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT  211   seq,   43  memu_item_seq,  1    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   212   seq,   43  memu_item_seq,  2    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   213   seq,   43  memu_item_seq,  3    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   214   seq,   43  memu_item_seq,  4    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT  215   seq,   43  memu_item_seq,  5    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT  216   seq,   44  memu_item_seq,  1    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   217   seq,   44  memu_item_seq,  2    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   218   seq,   44  memu_item_seq,  3    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   219   seq,   44  memu_item_seq,  4    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT  220   seq,   44  memu_item_seq,  5    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT  221   seq,   45  memu_item_seq,  1    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   222   seq,   45  memu_item_seq,  2    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   223   seq,   45  memu_item_seq,  3    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   224   seq,   45  memu_item_seq,  4    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT  225   seq,   45  memu_item_seq,  5    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT  226   seq,   46  memu_item_seq,  1    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   227   seq,   46  memu_item_seq,  2    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   228   seq,   46  memu_item_seq,  3    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   229   seq,   46  memu_item_seq,  4    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT  230   seq,   46  memu_item_seq,  5    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT  231   seq,   47  memu_item_seq,  1    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   232   seq,   47  memu_item_seq,  2    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   233   seq,   47  memu_item_seq,  3    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   234   seq,   47  memu_item_seq,  4    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT  235   seq,   47  memu_item_seq,  5    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT  236   seq,   48  memu_item_seq,  1    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   237   seq,   48  memu_item_seq,  2    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   238   seq,   48  memu_item_seq,  3    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   239   seq,   48  memu_item_seq,  4    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT  240   seq,   48  memu_item_seq,  5    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT  241   seq,   49  memu_item_seq,  1    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   242   seq,   49  memu_item_seq,  2    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   243   seq,   49  memu_item_seq,  3    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   244   seq,   49  memu_item_seq,  4    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT  245   seq,   49  memu_item_seq,  5    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT  246   seq,   50  memu_item_seq,  1    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   247   seq,   50  memu_item_seq,  2    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   248   seq,   50  memu_item_seq,  3    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   249   seq,   50  memu_item_seq,  4    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT  250   seq,   50  memu_item_seq,  5    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT  251   seq,   51  memu_item_seq,  1    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   252   seq,   51  memu_item_seq,  2    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   253   seq,   51  memu_item_seq,  3    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   254   seq,   51  memu_item_seq,  4    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT  255   seq,   51  memu_item_seq,  5    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT  256   seq,   52  memu_item_seq,  1    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   257   seq,   52  memu_item_seq,  2    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   258   seq,   52  memu_item_seq,  3    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   259   seq,   52  memu_item_seq,  4    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT  260   seq,   52  memu_item_seq,  5    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT  261   seq,   53  memu_item_seq,  1    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   262   seq,   53  memu_item_seq,  2    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   263   seq,   53  memu_item_seq,  3    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   264   seq,   53  memu_item_seq,  4    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT  265   seq,   53  memu_item_seq,  5    function_item_seq, '' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
) X
WHERE NOT EXISTS (SELECT * FROM public.setting WHERE classification='DB' AND key ='setting' AND attribute1='true');

SELECT pg_catalog.setval('public.menu_function_seq', 266, false)
WHERE NOT EXISTS (SELECT * FROM public.setting WHERE classification='DB' AND key ='setting' AND attribute1='true');


--권한별 메뉴
--메뉴 기능 아이템
INSERT INTO public.auth_level_menu(seq, user_auth_level_id, menu_function_seq, note, use_class, inserted, inserted_id, inserted_ip) 
SELECT X.*
FROM(
--NEW
--UNION ALL SELECT   1   seq, 201 user_auth_level_id,1    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   2   seq, 201 user_auth_level_id,2    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   3   seq, 201 user_auth_level_id,3    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   4   seq, 201 user_auth_level_id,4    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   5   seq, 201 user_auth_level_id,5    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   6   seq, 201 user_auth_level_id,6    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   7   seq, 201 user_auth_level_id,7    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   8   seq, 201 user_auth_level_id,8    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   9   seq, 201 user_auth_level_id,9    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   10   seq, 201 user_auth_level_id,10    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   11   seq, 201 user_auth_level_id,11    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   12   seq, 201 user_auth_level_id,12    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   13   seq, 201 user_auth_level_id,13    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   14   seq, 201 user_auth_level_id,14    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   15   seq, 201 user_auth_level_id,15    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   16   seq, 201 user_auth_level_id,16    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   17   seq, 201 user_auth_level_id,17    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   18   seq, 201 user_auth_level_id,18    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   19   seq, 201 user_auth_level_id,19    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   20   seq, 201 user_auth_level_id,20    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   21   seq, 201 user_auth_level_id,21    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   22   seq, 201 user_auth_level_id,22    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   23   seq, 201 user_auth_level_id,23    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   24   seq, 201 user_auth_level_id,24    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   25   seq, 201 user_auth_level_id,25    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   26   seq, 201 user_auth_level_id,26    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   27   seq, 201 user_auth_level_id,27    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   28   seq, 201 user_auth_level_id,28    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   29   seq, 201 user_auth_level_id,29    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   30   seq, 201 user_auth_level_id,30    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   31   seq, 201 user_auth_level_id,31    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   32   seq, 201 user_auth_level_id,32    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   33   seq, 201 user_auth_level_id,33    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   34   seq, 201 user_auth_level_id,34    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   35   seq, 201 user_auth_level_id,35    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   36   seq, 201 user_auth_level_id,36    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   37   seq, 201 user_auth_level_id,37    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   38   seq, 201 user_auth_level_id,38    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   39   seq, 201 user_auth_level_id,39    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   40   seq, 201 user_auth_level_id,40    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   41   seq, 201 user_auth_level_id,41    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   42   seq, 201 user_auth_level_id,42    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   43   seq, 201 user_auth_level_id,43    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   44   seq, 201 user_auth_level_id,44    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   45   seq, 201 user_auth_level_id,45    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   46   seq, 201 user_auth_level_id,46    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   47   seq, 201 user_auth_level_id,47    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   48   seq, 201 user_auth_level_id,48    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   49   seq, 201 user_auth_level_id,49    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   50   seq, 201 user_auth_level_id,50    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   51   seq, 201 user_auth_level_id,51    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   52   seq, 201 user_auth_level_id,52    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   53   seq, 201 user_auth_level_id,53    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   54   seq, 201 user_auth_level_id,54    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   55   seq, 201 user_auth_level_id,55    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   56   seq, 201 user_auth_level_id,56    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   57   seq, 201 user_auth_level_id,57    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   58   seq, 201 user_auth_level_id,58    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   59   seq, 201 user_auth_level_id,59    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   60   seq, 201 user_auth_level_id,60    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   61   seq, 201 user_auth_level_id,61    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   62   seq, 201 user_auth_level_id,62    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   63   seq, 201 user_auth_level_id,63    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   64   seq, 201 user_auth_level_id,64    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   65   seq, 201 user_auth_level_id,65    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   66   seq, 201 user_auth_level_id,66    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   67   seq, 201 user_auth_level_id,67    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   68   seq, 201 user_auth_level_id,68    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   69   seq, 201 user_auth_level_id,69    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   70   seq, 201 user_auth_level_id,70    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   71   seq, 201 user_auth_level_id,71    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   72   seq, 201 user_auth_level_id,72    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   73   seq, 201 user_auth_level_id,73    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   74   seq, 201 user_auth_level_id,74    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   75   seq, 201 user_auth_level_id,75    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   76   seq, 201 user_auth_level_id,76    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   77   seq, 201 user_auth_level_id,77    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   78   seq, 201 user_auth_level_id,78    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   79   seq, 201 user_auth_level_id,79    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   80   seq, 201 user_auth_level_id,80    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   81   seq, 201 user_auth_level_id,81    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   82   seq, 201 user_auth_level_id,82    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   83   seq, 201 user_auth_level_id,83    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   84   seq, 201 user_auth_level_id,84    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   85   seq, 201 user_auth_level_id,85    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   86   seq, 201 user_auth_level_id,86    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   87   seq, 201 user_auth_level_id,87    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   88   seq, 201 user_auth_level_id,88    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   89   seq, 201 user_auth_level_id,89    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   90   seq, 201 user_auth_level_id,90    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   91   seq, 201 user_auth_level_id,91    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   92   seq, 201 user_auth_level_id,92    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   93   seq, 201 user_auth_level_id,93    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   94   seq, 201 user_auth_level_id,94    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   95   seq, 201 user_auth_level_id,95    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   96   seq, 201 user_auth_level_id,96    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   97   seq, 201 user_auth_level_id,97    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   98   seq, 201 user_auth_level_id,98    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   99   seq, 201 user_auth_level_id,99    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   100   seq, 201 user_auth_level_id,100    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   101   seq, 201 user_auth_level_id,101    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   102   seq, 201 user_auth_level_id,102    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   103   seq, 201 user_auth_level_id,103    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   104   seq, 201 user_auth_level_id,104    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   105   seq, 201 user_auth_level_id,105    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   106   seq, 201 user_auth_level_id,106    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   107   seq, 201 user_auth_level_id,107    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   108   seq, 201 user_auth_level_id,108    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   109   seq, 201 user_auth_level_id,109    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   110   seq, 201 user_auth_level_id,110    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   111   seq, 201 user_auth_level_id,111    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   112   seq, 201 user_auth_level_id,112    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   113   seq, 201 user_auth_level_id,113    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   114   seq, 201 user_auth_level_id,114    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   115   seq, 201 user_auth_level_id,115    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   116   seq, 201 user_auth_level_id,116    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   117   seq, 201 user_auth_level_id,117    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   118   seq, 201 user_auth_level_id,118    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   119   seq, 201 user_auth_level_id,119    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   120   seq, 201 user_auth_level_id,120    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   121   seq, 201 user_auth_level_id,121    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   122   seq, 201 user_auth_level_id,122    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   123   seq, 201 user_auth_level_id,123    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   124   seq, 201 user_auth_level_id,124    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   125   seq, 201 user_auth_level_id,125    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   126   seq, 201 user_auth_level_id,126    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   127   seq, 201 user_auth_level_id,127    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   128   seq, 201 user_auth_level_id,128    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   129   seq, 201 user_auth_level_id,129    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   130   seq, 201 user_auth_level_id,130    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   131   seq, 201 user_auth_level_id,131    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   132   seq, 201 user_auth_level_id,132    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   133   seq, 201 user_auth_level_id,133    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   134   seq, 201 user_auth_level_id,134    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   135   seq, 201 user_auth_level_id,135    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   136   seq, 201 user_auth_level_id,136    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   137   seq, 201 user_auth_level_id,137    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   138   seq, 201 user_auth_level_id,138    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   139   seq, 201 user_auth_level_id,139    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   140   seq, 201 user_auth_level_id,140    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   141   seq, 201 user_auth_level_id,141    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   142   seq, 201 user_auth_level_id,142    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   143   seq, 201 user_auth_level_id,143    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   144   seq, 201 user_auth_level_id,144    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   145   seq, 201 user_auth_level_id,145    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   146   seq, 201 user_auth_level_id,146    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   147   seq, 201 user_auth_level_id,147    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   148   seq, 201 user_auth_level_id,148    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   149   seq, 201 user_auth_level_id,149    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   150   seq, 201 user_auth_level_id,150    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   151   seq, 201 user_auth_level_id,151    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   152   seq, 201 user_auth_level_id,152    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   153   seq, 201 user_auth_level_id,153    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   154   seq, 201 user_auth_level_id,154    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   155   seq, 201 user_auth_level_id,155    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   156   seq, 201 user_auth_level_id,156    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   157   seq, 201 user_auth_level_id,157    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   158   seq, 201 user_auth_level_id,158    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   159   seq, 201 user_auth_level_id,159    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   160   seq, 201 user_auth_level_id,160    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   161   seq, 201 user_auth_level_id,161    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   162   seq, 201 user_auth_level_id,162    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   163   seq, 201 user_auth_level_id,163    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   164   seq, 201 user_auth_level_id,164    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   165   seq, 201 user_auth_level_id,165    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   166   seq, 201 user_auth_level_id,166    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   167   seq, 201 user_auth_level_id,167    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   168   seq, 201 user_auth_level_id,168    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   169   seq, 201 user_auth_level_id,169    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   170   seq, 201 user_auth_level_id,170    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   171   seq, 201 user_auth_level_id,171    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   172   seq, 201 user_auth_level_id,172    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   173   seq, 201 user_auth_level_id,173    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   174   seq, 201 user_auth_level_id,174    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   175   seq, 201 user_auth_level_id,175    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   176   seq, 201 user_auth_level_id,176    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   177   seq, 201 user_auth_level_id,177    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   178   seq, 201 user_auth_level_id,178    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   179   seq, 201 user_auth_level_id,179    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   180   seq, 201 user_auth_level_id,180    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   181   seq, 201 user_auth_level_id,181    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   182   seq, 201 user_auth_level_id,182    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   183   seq, 201 user_auth_level_id,183    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   184   seq, 201 user_auth_level_id,184    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   185   seq, 201 user_auth_level_id,185    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   186   seq, 201 user_auth_level_id,186    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   187   seq, 201 user_auth_level_id,187    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   188   seq, 201 user_auth_level_id,188    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   189   seq, 201 user_auth_level_id,189    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   190   seq, 201 user_auth_level_id,190    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   191   seq, 201 user_auth_level_id,191    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   192   seq, 201 user_auth_level_id,192    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   193   seq, 201 user_auth_level_id,193    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   194   seq, 201 user_auth_level_id,194    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   195   seq, 201 user_auth_level_id,195    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   196   seq, 201 user_auth_level_id,196    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   197   seq, 201 user_auth_level_id,197    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   198   seq, 201 user_auth_level_id,198    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   199   seq, 201 user_auth_level_id,199    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   200   seq, 201 user_auth_level_id,200    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   201   seq, 201 user_auth_level_id,201    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   202   seq, 201 user_auth_level_id,202    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   203   seq, 201 user_auth_level_id,203    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   204   seq, 201 user_auth_level_id,204    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   205   seq, 201 user_auth_level_id,205    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   206   seq, 201 user_auth_level_id,206    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   207   seq, 201 user_auth_level_id,207    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   208   seq, 201 user_auth_level_id,208    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   209   seq, 201 user_auth_level_id,209    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   210   seq, 201 user_auth_level_id,210    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   211   seq, 201 user_auth_level_id,211    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   212   seq, 201 user_auth_level_id,212    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   213   seq, 201 user_auth_level_id,213    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   214   seq, 201 user_auth_level_id,214    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   215   seq, 201 user_auth_level_id,215    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   216   seq, 201 user_auth_level_id,216    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   217   seq, 201 user_auth_level_id,217    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   218   seq, 201 user_auth_level_id,218    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   219   seq, 201 user_auth_level_id,219    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   220   seq, 201 user_auth_level_id,220    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   221   seq, 201 user_auth_level_id,221    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   222   seq, 201 user_auth_level_id,222    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   223   seq, 201 user_auth_level_id,223    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   224   seq, 201 user_auth_level_id,224    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   225   seq, 201 user_auth_level_id,225    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   226   seq, 201 user_auth_level_id,226    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   227   seq, 201 user_auth_level_id,227    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   228   seq, 201 user_auth_level_id,228    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   229   seq, 201 user_auth_level_id,229    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   230   seq, 201 user_auth_level_id,230    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   231   seq, 201 user_auth_level_id,231    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   232   seq, 201 user_auth_level_id,232    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   233   seq, 201 user_auth_level_id,233    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   234   seq, 201 user_auth_level_id,234    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   235   seq, 201 user_auth_level_id,235    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   236   seq, 201 user_auth_level_id,236    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   237   seq, 201 user_auth_level_id,237    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   238   seq, 201 user_auth_level_id,238    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   239   seq, 201 user_auth_level_id,239    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   240   seq, 201 user_auth_level_id,240    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   241   seq, 201 user_auth_level_id,241    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   242   seq, 201 user_auth_level_id,242    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   243   seq, 201 user_auth_level_id,243    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   244   seq, 201 user_auth_level_id,244    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   245   seq, 201 user_auth_level_id,245    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   246   seq, 201 user_auth_level_id,246    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   247   seq, 201 user_auth_level_id,247    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   248   seq, 201 user_auth_level_id,248    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   249   seq, 201 user_auth_level_id,249    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   250   seq, 201 user_auth_level_id,250    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   251   seq, 201 user_auth_level_id,251    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   252   seq, 201 user_auth_level_id,252    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   253   seq, 201 user_auth_level_id,253    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   254   seq, 201 user_auth_level_id,254    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   255   seq, 201 user_auth_level_id,255    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
		  SELECT   256   seq, 201 user_auth_level_id,256    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   257   seq, 201 user_auth_level_id,257    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   258   seq, 201 user_auth_level_id,258    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   259   seq, 201 user_auth_level_id,259    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   260   seq, 201 user_auth_level_id,260    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   261   seq, 201 user_auth_level_id,261    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   262   seq, 201 user_auth_level_id,262    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   263   seq, 201 user_auth_level_id,263    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   264   seq, 201 user_auth_level_id,264    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   265   seq, 201 user_auth_level_id,265    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   266   seq, 301 user_auth_level_id,1    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   267   seq, 301 user_auth_level_id,2    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   268   seq, 301 user_auth_level_id,3    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   269   seq, 301 user_auth_level_id,4    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   270   seq, 301 user_auth_level_id,5    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   271   seq, 301 user_auth_level_id,6    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   272   seq, 301 user_auth_level_id,7    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   273   seq, 301 user_auth_level_id,8    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   274   seq, 301 user_auth_level_id,9    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   275   seq, 301 user_auth_level_id,10    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   276   seq, 301 user_auth_level_id,11    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   277   seq, 301 user_auth_level_id,12    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   278   seq, 301 user_auth_level_id,13    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   279   seq, 301 user_auth_level_id,14    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   280   seq, 301 user_auth_level_id,15    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   281   seq, 301 user_auth_level_id,16    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   282   seq, 301 user_auth_level_id,17    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   283   seq, 301 user_auth_level_id,18    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   284   seq, 301 user_auth_level_id,19    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   285   seq, 301 user_auth_level_id,20    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   286   seq, 301 user_auth_level_id,21    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   287   seq, 301 user_auth_level_id,22    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   288   seq, 301 user_auth_level_id,23    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   289   seq, 301 user_auth_level_id,24    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   290   seq, 301 user_auth_level_id,25    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   291   seq, 301 user_auth_level_id,26    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   292   seq, 301 user_auth_level_id,27    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   293   seq, 301 user_auth_level_id,28    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   294   seq, 301 user_auth_level_id,29    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   295   seq, 301 user_auth_level_id,30    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   296   seq, 301 user_auth_level_id,31    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   297   seq, 301 user_auth_level_id,32    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   298   seq, 301 user_auth_level_id,33    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   299   seq, 301 user_auth_level_id,34    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   300   seq, 301 user_auth_level_id,35    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   301   seq, 301 user_auth_level_id,36    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   302   seq, 301 user_auth_level_id,37    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   303   seq, 301 user_auth_level_id,38    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   304   seq, 301 user_auth_level_id,39    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   305   seq, 301 user_auth_level_id,40    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   306   seq, 301 user_auth_level_id,41    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   307   seq, 301 user_auth_level_id,42    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   308   seq, 301 user_auth_level_id,43    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   309   seq, 301 user_auth_level_id,44    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   310   seq, 301 user_auth_level_id,45    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   311   seq, 301 user_auth_level_id,46    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   312   seq, 301 user_auth_level_id,47    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   313   seq, 301 user_auth_level_id,48    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   314   seq, 301 user_auth_level_id,49    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   315   seq, 301 user_auth_level_id,50    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   316   seq, 301 user_auth_level_id,51    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   317   seq, 301 user_auth_level_id,52    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   318   seq, 301 user_auth_level_id,53    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   319   seq, 301 user_auth_level_id,54    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   320   seq, 301 user_auth_level_id,55    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   321   seq, 301 user_auth_level_id,56    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   322   seq, 301 user_auth_level_id,57    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   323   seq, 301 user_auth_level_id,58    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   324   seq, 301 user_auth_level_id,59    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   325   seq, 301 user_auth_level_id,60    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   326   seq, 301 user_auth_level_id,61    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   327   seq, 301 user_auth_level_id,62    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   328   seq, 301 user_auth_level_id,63    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   329   seq, 301 user_auth_level_id,64    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   330   seq, 301 user_auth_level_id,65    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   331   seq, 301 user_auth_level_id,66    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   332   seq, 301 user_auth_level_id,67    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   333   seq, 301 user_auth_level_id,68    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   334   seq, 301 user_auth_level_id,69    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   335   seq, 301 user_auth_level_id,70    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   336   seq, 301 user_auth_level_id,71    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   337   seq, 301 user_auth_level_id,72    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   338   seq, 301 user_auth_level_id,73    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   339   seq, 301 user_auth_level_id,74    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   340   seq, 301 user_auth_level_id,75    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   341   seq, 301 user_auth_level_id,76    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   342   seq, 301 user_auth_level_id,77    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   343   seq, 301 user_auth_level_id,78    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   344   seq, 301 user_auth_level_id,79    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   345   seq, 301 user_auth_level_id,80    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   346   seq, 301 user_auth_level_id,81    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   347   seq, 301 user_auth_level_id,82    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   348   seq, 301 user_auth_level_id,83    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   349   seq, 301 user_auth_level_id,84    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   350   seq, 301 user_auth_level_id,85    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   351   seq, 301 user_auth_level_id,86    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   352   seq, 301 user_auth_level_id,87    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   353   seq, 301 user_auth_level_id,88    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   354   seq, 301 user_auth_level_id,89    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   355   seq, 301 user_auth_level_id,90    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   356   seq, 301 user_auth_level_id,91    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   357   seq, 301 user_auth_level_id,92    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   358   seq, 301 user_auth_level_id,93    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   359   seq, 301 user_auth_level_id,94    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   360   seq, 301 user_auth_level_id,95    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   361   seq, 301 user_auth_level_id,96    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   362   seq, 301 user_auth_level_id,97    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   363   seq, 301 user_auth_level_id,98    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   364   seq, 301 user_auth_level_id,99    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   365   seq, 301 user_auth_level_id,100    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   366   seq, 301 user_auth_level_id,101    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   367   seq, 301 user_auth_level_id,102    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   368   seq, 301 user_auth_level_id,103    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   369   seq, 301 user_auth_level_id,104    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   370   seq, 301 user_auth_level_id,105    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   371   seq, 301 user_auth_level_id,106    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   372   seq, 301 user_auth_level_id,107    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   373   seq, 301 user_auth_level_id,108    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   374   seq, 301 user_auth_level_id,109    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   375   seq, 301 user_auth_level_id,110    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   376   seq, 301 user_auth_level_id,111    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   377   seq, 301 user_auth_level_id,112    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   378   seq, 301 user_auth_level_id,113    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   379   seq, 301 user_auth_level_id,114    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   380   seq, 301 user_auth_level_id,115    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   381   seq, 301 user_auth_level_id,116    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   382   seq, 301 user_auth_level_id,117    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   383   seq, 301 user_auth_level_id,118    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   384   seq, 301 user_auth_level_id,119    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   385   seq, 301 user_auth_level_id,120    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   386   seq, 301 user_auth_level_id,121    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   387   seq, 301 user_auth_level_id,122    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   388   seq, 301 user_auth_level_id,123    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   389   seq, 301 user_auth_level_id,124    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   390   seq, 301 user_auth_level_id,125    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   391   seq, 301 user_auth_level_id,126    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   392   seq, 301 user_auth_level_id,127    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   393   seq, 301 user_auth_level_id,128    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   394   seq, 301 user_auth_level_id,129    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   395   seq, 301 user_auth_level_id,130    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   396   seq, 301 user_auth_level_id,131    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   397   seq, 301 user_auth_level_id,132    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   398   seq, 301 user_auth_level_id,133    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   399   seq, 301 user_auth_level_id,134    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   400   seq, 301 user_auth_level_id,135    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   401   seq, 301 user_auth_level_id,136    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   402   seq, 301 user_auth_level_id,137    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   403   seq, 301 user_auth_level_id,138    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   404   seq, 301 user_auth_level_id,139    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   405   seq, 301 user_auth_level_id,140    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   406   seq, 301 user_auth_level_id,141    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   407   seq, 301 user_auth_level_id,142    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   408   seq, 301 user_auth_level_id,143    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   409   seq, 301 user_auth_level_id,144    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   410   seq, 301 user_auth_level_id,145    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   411   seq, 301 user_auth_level_id,146    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   412   seq, 301 user_auth_level_id,147    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   413   seq, 301 user_auth_level_id,148    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   414   seq, 301 user_auth_level_id,149    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   415   seq, 301 user_auth_level_id,150    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   416   seq, 301 user_auth_level_id,151    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   417   seq, 301 user_auth_level_id,152    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   418   seq, 301 user_auth_level_id,153    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   419   seq, 301 user_auth_level_id,154    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   420   seq, 301 user_auth_level_id,155    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   421   seq, 301 user_auth_level_id,156    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   422   seq, 301 user_auth_level_id,157    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   423   seq, 301 user_auth_level_id,158    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   424   seq, 301 user_auth_level_id,159    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   425   seq, 301 user_auth_level_id,160    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   426   seq, 301 user_auth_level_id,161    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   427   seq, 301 user_auth_level_id,162    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   428   seq, 301 user_auth_level_id,163    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   429   seq, 301 user_auth_level_id,164    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   430   seq, 301 user_auth_level_id,165    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   431   seq, 301 user_auth_level_id,166    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   432   seq, 301 user_auth_level_id,167    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   433   seq, 301 user_auth_level_id,168    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   434   seq, 301 user_auth_level_id,169    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   435   seq, 301 user_auth_level_id,170    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   436   seq, 301 user_auth_level_id,171    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   437   seq, 301 user_auth_level_id,172    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   438   seq, 301 user_auth_level_id,173    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   439   seq, 301 user_auth_level_id,174    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   440   seq, 301 user_auth_level_id,175    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   441   seq, 301 user_auth_level_id,176    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   442   seq, 301 user_auth_level_id,177    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   443   seq, 301 user_auth_level_id,178    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   444   seq, 301 user_auth_level_id,179    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   445   seq, 301 user_auth_level_id,180    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   446   seq, 301 user_auth_level_id,181    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   447   seq, 301 user_auth_level_id,182    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   448   seq, 301 user_auth_level_id,183    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   449   seq, 301 user_auth_level_id,184    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   450   seq, 301 user_auth_level_id,185    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   451   seq, 301 user_auth_level_id,186    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   452   seq, 301 user_auth_level_id,187    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   453   seq, 301 user_auth_level_id,188    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   454   seq, 301 user_auth_level_id,189    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   455   seq, 301 user_auth_level_id,190    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   456   seq, 301 user_auth_level_id,191    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   457   seq, 301 user_auth_level_id,192    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   458   seq, 301 user_auth_level_id,193    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   459   seq, 301 user_auth_level_id,194    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   460   seq, 301 user_auth_level_id,195    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   461   seq, 301 user_auth_level_id,196    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   462   seq, 301 user_auth_level_id,197    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   463   seq, 301 user_auth_level_id,198    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   464   seq, 301 user_auth_level_id,199    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   465   seq, 301 user_auth_level_id,200    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   466   seq, 301 user_auth_level_id,201    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   467   seq, 301 user_auth_level_id,202    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   468   seq, 301 user_auth_level_id,203    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   469   seq, 301 user_auth_level_id,204    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   470   seq, 301 user_auth_level_id,205    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   471   seq, 301 user_auth_level_id,206    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   472   seq, 301 user_auth_level_id,207    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   473   seq, 301 user_auth_level_id,208    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   474   seq, 301 user_auth_level_id,209    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   475   seq, 301 user_auth_level_id,210    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   476   seq, 301 user_auth_level_id,211    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   477   seq, 301 user_auth_level_id,212    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   478   seq, 301 user_auth_level_id,213    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   479   seq, 301 user_auth_level_id,214    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   480   seq, 301 user_auth_level_id,215    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   481   seq, 301 user_auth_level_id,216    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   482   seq, 301 user_auth_level_id,217    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   483   seq, 301 user_auth_level_id,218    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   484   seq, 301 user_auth_level_id,219    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   485   seq, 301 user_auth_level_id,220    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   486   seq, 301 user_auth_level_id,221    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   487   seq, 301 user_auth_level_id,222    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   488   seq, 301 user_auth_level_id,223    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   489   seq, 301 user_auth_level_id,224    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   490   seq, 301 user_auth_level_id,225    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   491   seq, 301 user_auth_level_id,226    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   492   seq, 301 user_auth_level_id,227    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   493   seq, 301 user_auth_level_id,228    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   494   seq, 301 user_auth_level_id,229    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   495   seq, 301 user_auth_level_id,230    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   496   seq, 301 user_auth_level_id,231    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   497   seq, 301 user_auth_level_id,232    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   498   seq, 301 user_auth_level_id,233    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   499   seq, 301 user_auth_level_id,234    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   500   seq, 301 user_auth_level_id,235    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   501   seq, 301 user_auth_level_id,236    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   502   seq, 301 user_auth_level_id,237    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   503   seq, 301 user_auth_level_id,238    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   504   seq, 301 user_auth_level_id,239    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   505   seq, 301 user_auth_level_id,240    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   506   seq, 301 user_auth_level_id,241    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   507   seq, 301 user_auth_level_id,242    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   508   seq, 301 user_auth_level_id,243    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   509   seq, 301 user_auth_level_id,244    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   510   seq, 301 user_auth_level_id,245    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   511   seq, 301 user_auth_level_id,246    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   512   seq, 301 user_auth_level_id,247    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   513   seq, 301 user_auth_level_id,248    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   514   seq, 301 user_auth_level_id,249    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   515   seq, 301 user_auth_level_id,250    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   516   seq, 301 user_auth_level_id,251    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   517   seq, 301 user_auth_level_id,252    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   518   seq, 301 user_auth_level_id,253    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   519   seq, 301 user_auth_level_id,254    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   520   seq, 301 user_auth_level_id,255    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   521   seq, 301 user_auth_level_id,256    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   522   seq, 301 user_auth_level_id,257    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   523   seq, 301 user_auth_level_id,258    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   524   seq, 301 user_auth_level_id,259    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   525   seq, 301 user_auth_level_id,260    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   526   seq, 301 user_auth_level_id,261    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   527   seq, 301 user_auth_level_id,262    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   528   seq, 301 user_auth_level_id,263    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   529   seq, 301 user_auth_level_id,264    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   530   seq, 301 user_auth_level_id,265    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   531   seq, 501 user_auth_level_id,1    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   532   seq, 501 user_auth_level_id,2    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   533   seq, 501 user_auth_level_id,3    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   534   seq, 501 user_auth_level_id,4    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   535   seq, 501 user_auth_level_id,5    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   536   seq, 501 user_auth_level_id,6    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   537   seq, 501 user_auth_level_id,7    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   538   seq, 501 user_auth_level_id,8    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   539   seq, 501 user_auth_level_id,9    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   540   seq, 501 user_auth_level_id,10    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   541   seq, 501 user_auth_level_id,11    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   542   seq, 501 user_auth_level_id,12    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   543   seq, 501 user_auth_level_id,13    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   544   seq, 501 user_auth_level_id,14    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   545   seq, 501 user_auth_level_id,15    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   546   seq, 501 user_auth_level_id,16    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   547   seq, 501 user_auth_level_id,17    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   548   seq, 501 user_auth_level_id,18    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   549   seq, 501 user_auth_level_id,19    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   550   seq, 501 user_auth_level_id,20    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   551   seq, 501 user_auth_level_id,21    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   552   seq, 501 user_auth_level_id,22    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   553   seq, 501 user_auth_level_id,23    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   554   seq, 501 user_auth_level_id,24    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   555   seq, 501 user_auth_level_id,25    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   556   seq, 501 user_auth_level_id,26    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   557   seq, 501 user_auth_level_id,27    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   558   seq, 501 user_auth_level_id,28    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   559   seq, 501 user_auth_level_id,29    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   560   seq, 501 user_auth_level_id,30    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   561   seq, 501 user_auth_level_id,31    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   562   seq, 501 user_auth_level_id,32    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   563   seq, 501 user_auth_level_id,33    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   564   seq, 501 user_auth_level_id,34    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   565   seq, 501 user_auth_level_id,35    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   566   seq, 501 user_auth_level_id,36    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   567   seq, 501 user_auth_level_id,37    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   568   seq, 501 user_auth_level_id,38    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   569   seq, 501 user_auth_level_id,39    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   570   seq, 501 user_auth_level_id,40    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   571   seq, 501 user_auth_level_id,41    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   572   seq, 501 user_auth_level_id,42    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   573   seq, 501 user_auth_level_id,43    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   574   seq, 501 user_auth_level_id,44    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   575   seq, 501 user_auth_level_id,45    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   576   seq, 501 user_auth_level_id,46    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   577   seq, 501 user_auth_level_id,47    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   578   seq, 501 user_auth_level_id,48    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   579   seq, 501 user_auth_level_id,49    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   580   seq, 501 user_auth_level_id,50    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   581   seq, 501 user_auth_level_id,51    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   582   seq, 501 user_auth_level_id,52    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   583   seq, 501 user_auth_level_id,53    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   584   seq, 501 user_auth_level_id,54    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   585   seq, 501 user_auth_level_id,55    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   586   seq, 501 user_auth_level_id,56    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   587   seq, 501 user_auth_level_id,57    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   588   seq, 501 user_auth_level_id,58    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   589   seq, 501 user_auth_level_id,59    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   590   seq, 501 user_auth_level_id,60    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   591   seq, 501 user_auth_level_id,61    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   592   seq, 501 user_auth_level_id,62    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   593   seq, 501 user_auth_level_id,63    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   594   seq, 501 user_auth_level_id,64    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   595   seq, 501 user_auth_level_id,65    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   596   seq, 501 user_auth_level_id,66    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   597   seq, 501 user_auth_level_id,67    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   598   seq, 501 user_auth_level_id,68    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   599   seq, 501 user_auth_level_id,69    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   600   seq, 501 user_auth_level_id,70    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   601   seq, 501 user_auth_level_id,71    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   602   seq, 501 user_auth_level_id,72    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   603   seq, 501 user_auth_level_id,73    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   604   seq, 501 user_auth_level_id,74    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   605   seq, 501 user_auth_level_id,75    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   606   seq, 501 user_auth_level_id,76    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   607   seq, 501 user_auth_level_id,77    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   608   seq, 501 user_auth_level_id,78    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   609   seq, 501 user_auth_level_id,79    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   610   seq, 501 user_auth_level_id,80    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   611   seq, 501 user_auth_level_id,81    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   612   seq, 501 user_auth_level_id,82    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   613   seq, 501 user_auth_level_id,83    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   614   seq, 501 user_auth_level_id,84    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   615   seq, 501 user_auth_level_id,85    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   616   seq, 501 user_auth_level_id,86    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   617   seq, 501 user_auth_level_id,87    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   618   seq, 501 user_auth_level_id,88    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   619   seq, 501 user_auth_level_id,89    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   620   seq, 501 user_auth_level_id,90    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   621   seq, 501 user_auth_level_id,91    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   622   seq, 501 user_auth_level_id,92    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   623   seq, 501 user_auth_level_id,93    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   624   seq, 501 user_auth_level_id,94    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   625   seq, 501 user_auth_level_id,95    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   626   seq, 501 user_auth_level_id,96    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   627   seq, 501 user_auth_level_id,97    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   628   seq, 501 user_auth_level_id,98    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   629   seq, 501 user_auth_level_id,99    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   630   seq, 501 user_auth_level_id,100    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   631   seq, 501 user_auth_level_id,101    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   632   seq, 501 user_auth_level_id,102    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   633   seq, 501 user_auth_level_id,103    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   634   seq, 501 user_auth_level_id,104    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   635   seq, 501 user_auth_level_id,105    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   636   seq, 501 user_auth_level_id,106    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   637   seq, 501 user_auth_level_id,107    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   638   seq, 501 user_auth_level_id,108    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   639   seq, 501 user_auth_level_id,109    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   640   seq, 501 user_auth_level_id,110    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   641   seq, 501 user_auth_level_id,111    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   642   seq, 501 user_auth_level_id,112    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   643   seq, 501 user_auth_level_id,113    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   644   seq, 501 user_auth_level_id,114    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   645   seq, 501 user_auth_level_id,115    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   646   seq, 501 user_auth_level_id,116    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   647   seq, 501 user_auth_level_id,117    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   648   seq, 501 user_auth_level_id,118    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   649   seq, 501 user_auth_level_id,119    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   650   seq, 501 user_auth_level_id,120    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   651   seq, 501 user_auth_level_id,121    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   652   seq, 501 user_auth_level_id,122    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   653   seq, 501 user_auth_level_id,123    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   654   seq, 501 user_auth_level_id,124    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   655   seq, 501 user_auth_level_id,125    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   656   seq, 501 user_auth_level_id,126    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   657   seq, 501 user_auth_level_id,127    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   658   seq, 501 user_auth_level_id,128    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   659   seq, 501 user_auth_level_id,129    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   660   seq, 501 user_auth_level_id,130    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   661   seq, 501 user_auth_level_id,131    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   662   seq, 501 user_auth_level_id,132    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   663   seq, 501 user_auth_level_id,133    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   664   seq, 501 user_auth_level_id,134    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   665   seq, 501 user_auth_level_id,135    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   666   seq, 501 user_auth_level_id,136    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   667   seq, 501 user_auth_level_id,137    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   668   seq, 501 user_auth_level_id,138    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   669   seq, 501 user_auth_level_id,139    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   670   seq, 501 user_auth_level_id,140    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   671   seq, 501 user_auth_level_id,141    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   672   seq, 501 user_auth_level_id,142    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   673   seq, 501 user_auth_level_id,143    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   674   seq, 501 user_auth_level_id,144    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   675   seq, 501 user_auth_level_id,145    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   676   seq, 501 user_auth_level_id,146    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   677   seq, 501 user_auth_level_id,147    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   678   seq, 501 user_auth_level_id,148    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   679   seq, 501 user_auth_level_id,149    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   680   seq, 501 user_auth_level_id,150    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   681   seq, 501 user_auth_level_id,151    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   682   seq, 501 user_auth_level_id,152    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   683   seq, 501 user_auth_level_id,153    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   684   seq, 501 user_auth_level_id,154    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   685   seq, 501 user_auth_level_id,155    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   686   seq, 501 user_auth_level_id,156    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   687   seq, 501 user_auth_level_id,157    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   688   seq, 501 user_auth_level_id,158    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   689   seq, 501 user_auth_level_id,159    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   690   seq, 501 user_auth_level_id,160    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   691   seq, 501 user_auth_level_id,161    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   692   seq, 501 user_auth_level_id,162    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   693   seq, 501 user_auth_level_id,163    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   694   seq, 501 user_auth_level_id,164    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   695   seq, 501 user_auth_level_id,165    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   696   seq, 501 user_auth_level_id,166    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   697   seq, 501 user_auth_level_id,167    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   698   seq, 501 user_auth_level_id,168    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   699   seq, 501 user_auth_level_id,169    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   700   seq, 501 user_auth_level_id,170    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   701   seq, 501 user_auth_level_id,171    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   702   seq, 501 user_auth_level_id,172    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   703   seq, 501 user_auth_level_id,173    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   704   seq, 501 user_auth_level_id,174    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   705   seq, 501 user_auth_level_id,175    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   706   seq, 501 user_auth_level_id,176    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   707   seq, 501 user_auth_level_id,177    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   708   seq, 501 user_auth_level_id,178    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   709   seq, 501 user_auth_level_id,179    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   710   seq, 501 user_auth_level_id,180    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   711   seq, 501 user_auth_level_id,181    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   712   seq, 501 user_auth_level_id,182    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   713   seq, 501 user_auth_level_id,183    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   714   seq, 501 user_auth_level_id,184    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   715   seq, 501 user_auth_level_id,185    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   716   seq, 501 user_auth_level_id,186    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   717   seq, 501 user_auth_level_id,187    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   718   seq, 501 user_auth_level_id,188    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   719   seq, 501 user_auth_level_id,189    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   720   seq, 501 user_auth_level_id,190    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   721   seq, 501 user_auth_level_id,191    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   722   seq, 501 user_auth_level_id,192    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   723   seq, 501 user_auth_level_id,193    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   724   seq, 501 user_auth_level_id,194    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   725   seq, 501 user_auth_level_id,195    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   726   seq, 501 user_auth_level_id,196    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   727   seq, 501 user_auth_level_id,197    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   728   seq, 501 user_auth_level_id,198    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   729   seq, 501 user_auth_level_id,199    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   730   seq, 501 user_auth_level_id,200    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   731   seq, 501 user_auth_level_id,201    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   732   seq, 501 user_auth_level_id,202    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   733   seq, 501 user_auth_level_id,203    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   734   seq, 501 user_auth_level_id,204    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   735   seq, 501 user_auth_level_id,205    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   736   seq, 501 user_auth_level_id,206    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   737   seq, 501 user_auth_level_id,207    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   738   seq, 501 user_auth_level_id,208    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   739   seq, 501 user_auth_level_id,209    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   740   seq, 501 user_auth_level_id,210    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   741   seq, 501 user_auth_level_id,211    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   742   seq, 501 user_auth_level_id,212    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   743   seq, 501 user_auth_level_id,213    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   744   seq, 501 user_auth_level_id,214    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   745   seq, 501 user_auth_level_id,215    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   746   seq, 501 user_auth_level_id,216    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   747   seq, 501 user_auth_level_id,217    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   748   seq, 501 user_auth_level_id,218    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   749   seq, 501 user_auth_level_id,219    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   750   seq, 501 user_auth_level_id,220    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   751   seq, 501 user_auth_level_id,221    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   752   seq, 501 user_auth_level_id,222    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   753   seq, 501 user_auth_level_id,223    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   754   seq, 501 user_auth_level_id,224    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   755   seq, 501 user_auth_level_id,225    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   756   seq, 501 user_auth_level_id,226    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   757   seq, 501 user_auth_level_id,227    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   758   seq, 501 user_auth_level_id,228    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   759   seq, 501 user_auth_level_id,229    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   760   seq, 501 user_auth_level_id,230    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   761   seq, 501 user_auth_level_id,231    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   762   seq, 501 user_auth_level_id,232    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   763   seq, 501 user_auth_level_id,233    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   764   seq, 501 user_auth_level_id,234    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   765   seq, 501 user_auth_level_id,235    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   766   seq, 501 user_auth_level_id,236    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   767   seq, 501 user_auth_level_id,237    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   768   seq, 501 user_auth_level_id,238    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   769   seq, 501 user_auth_level_id,239    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   770   seq, 501 user_auth_level_id,240    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   771   seq, 501 user_auth_level_id,241    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   772   seq, 501 user_auth_level_id,242    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   773   seq, 501 user_auth_level_id,243    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   774   seq, 501 user_auth_level_id,244    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   775   seq, 501 user_auth_level_id,245    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   776   seq, 501 user_auth_level_id,246    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   777   seq, 501 user_auth_level_id,247    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   778   seq, 501 user_auth_level_id,248    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   779   seq, 501 user_auth_level_id,249    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   780   seq, 501 user_auth_level_id,250    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   781   seq, 501 user_auth_level_id,251    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   782   seq, 501 user_auth_level_id,252    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   783   seq, 501 user_auth_level_id,253    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   784   seq, 501 user_auth_level_id,254    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   785   seq, 501 user_auth_level_id,255    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   786   seq, 501 user_auth_level_id,256    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   787   seq, 501 user_auth_level_id,257    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   788   seq, 501 user_auth_level_id,258    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   789   seq, 501 user_auth_level_id,259    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   790   seq, 501 user_auth_level_id,260    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   791   seq, 501 user_auth_level_id,261    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   792   seq, 501 user_auth_level_id,262    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   793   seq, 501 user_auth_level_id,263    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   794   seq, 501 user_auth_level_id,264    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   795   seq, 501 user_auth_level_id,265    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   796   seq, 701 user_auth_level_id,1    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   797   seq, 701 user_auth_level_id,2    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   798   seq, 701 user_auth_level_id,3    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   799   seq, 701 user_auth_level_id,4    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   800   seq, 701 user_auth_level_id,5    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   801   seq, 701 user_auth_level_id,6    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   802   seq, 701 user_auth_level_id,7    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   803   seq, 701 user_auth_level_id,8    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   804   seq, 701 user_auth_level_id,9    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   805   seq, 701 user_auth_level_id,10    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   806   seq, 701 user_auth_level_id,11    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   807   seq, 701 user_auth_level_id,12    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   808   seq, 701 user_auth_level_id,13    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   809   seq, 701 user_auth_level_id,14    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   810   seq, 701 user_auth_level_id,15    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   811   seq, 701 user_auth_level_id,16    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   812   seq, 701 user_auth_level_id,17    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   813   seq, 701 user_auth_level_id,18    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   814   seq, 701 user_auth_level_id,19    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   815   seq, 701 user_auth_level_id,20    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   816   seq, 701 user_auth_level_id,21    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   817   seq, 701 user_auth_level_id,22    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   818   seq, 701 user_auth_level_id,23    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   819   seq, 701 user_auth_level_id,24    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   820   seq, 701 user_auth_level_id,25    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   821   seq, 701 user_auth_level_id,26    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   822   seq, 701 user_auth_level_id,27    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   823   seq, 701 user_auth_level_id,28    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   824   seq, 701 user_auth_level_id,29    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   825   seq, 701 user_auth_level_id,30    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   826   seq, 701 user_auth_level_id,31    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   827   seq, 701 user_auth_level_id,32    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   828   seq, 701 user_auth_level_id,33    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   829   seq, 701 user_auth_level_id,34    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   830   seq, 701 user_auth_level_id,35    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   831   seq, 701 user_auth_level_id,36    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   832   seq, 701 user_auth_level_id,37    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   833   seq, 701 user_auth_level_id,38    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   834   seq, 701 user_auth_level_id,39    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   835   seq, 701 user_auth_level_id,40    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   836   seq, 701 user_auth_level_id,41    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   837   seq, 701 user_auth_level_id,42    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   838   seq, 701 user_auth_level_id,43    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   839   seq, 701 user_auth_level_id,44    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   840   seq, 701 user_auth_level_id,45    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   841   seq, 701 user_auth_level_id,46    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   842   seq, 701 user_auth_level_id,47    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   843   seq, 701 user_auth_level_id,48    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   844   seq, 701 user_auth_level_id,49    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   845   seq, 701 user_auth_level_id,50    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   846   seq, 701 user_auth_level_id,51    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   847   seq, 701 user_auth_level_id,52    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   848   seq, 701 user_auth_level_id,53    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   849   seq, 701 user_auth_level_id,54    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   850   seq, 701 user_auth_level_id,55    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   851   seq, 701 user_auth_level_id,56    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   852   seq, 701 user_auth_level_id,57    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   853   seq, 701 user_auth_level_id,58    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   854   seq, 701 user_auth_level_id,59    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   855   seq, 701 user_auth_level_id,60    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   856   seq, 701 user_auth_level_id,61    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   857   seq, 701 user_auth_level_id,62    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   858   seq, 701 user_auth_level_id,63    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   859   seq, 701 user_auth_level_id,64    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   860   seq, 701 user_auth_level_id,65    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   861   seq, 701 user_auth_level_id,66    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   862   seq, 701 user_auth_level_id,67    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   863   seq, 701 user_auth_level_id,68    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   864   seq, 701 user_auth_level_id,69    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   865   seq, 701 user_auth_level_id,70    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   866   seq, 701 user_auth_level_id,71    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   867   seq, 701 user_auth_level_id,72    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   868   seq, 701 user_auth_level_id,73    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   869   seq, 701 user_auth_level_id,74    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   870   seq, 701 user_auth_level_id,75    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   871   seq, 701 user_auth_level_id,76    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   872   seq, 701 user_auth_level_id,77    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   873   seq, 701 user_auth_level_id,78    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   874   seq, 701 user_auth_level_id,79    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   875   seq, 701 user_auth_level_id,80    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   876   seq, 701 user_auth_level_id,81    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   877   seq, 701 user_auth_level_id,82    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   878   seq, 701 user_auth_level_id,83    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   879   seq, 701 user_auth_level_id,84    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   880   seq, 701 user_auth_level_id,85    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   881   seq, 701 user_auth_level_id,86    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   882   seq, 701 user_auth_level_id,87    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   883   seq, 701 user_auth_level_id,88    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   884   seq, 701 user_auth_level_id,89    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   885   seq, 701 user_auth_level_id,90    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   886   seq, 701 user_auth_level_id,91    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   887   seq, 701 user_auth_level_id,92    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   888   seq, 701 user_auth_level_id,93    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   889   seq, 701 user_auth_level_id,94    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   890   seq, 701 user_auth_level_id,95    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   891   seq, 701 user_auth_level_id,96    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   892   seq, 701 user_auth_level_id,97    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   893   seq, 701 user_auth_level_id,98    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   894   seq, 701 user_auth_level_id,99    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   895   seq, 701 user_auth_level_id,100    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   896   seq, 701 user_auth_level_id,101    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   897   seq, 701 user_auth_level_id,102    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   898   seq, 701 user_auth_level_id,103    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   899   seq, 701 user_auth_level_id,104    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   900   seq, 701 user_auth_level_id,105    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   901   seq, 701 user_auth_level_id,106    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   902   seq, 701 user_auth_level_id,107    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   903   seq, 701 user_auth_level_id,108    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   904   seq, 701 user_auth_level_id,109    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   905   seq, 701 user_auth_level_id,110    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   906   seq, 701 user_auth_level_id,111    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   907   seq, 701 user_auth_level_id,112    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   908   seq, 701 user_auth_level_id,113    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   909   seq, 701 user_auth_level_id,114    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   910   seq, 701 user_auth_level_id,115    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   911   seq, 701 user_auth_level_id,116    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   912   seq, 701 user_auth_level_id,117    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   913   seq, 701 user_auth_level_id,118    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   914   seq, 701 user_auth_level_id,119    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   915   seq, 701 user_auth_level_id,120    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   916   seq, 701 user_auth_level_id,121    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   917   seq, 701 user_auth_level_id,122    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   918   seq, 701 user_auth_level_id,123    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   919   seq, 701 user_auth_level_id,124    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   920   seq, 701 user_auth_level_id,125    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   921   seq, 701 user_auth_level_id,126    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   922   seq, 701 user_auth_level_id,127    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   923   seq, 701 user_auth_level_id,128    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   924   seq, 701 user_auth_level_id,129    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   925   seq, 701 user_auth_level_id,130    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   926   seq, 701 user_auth_level_id,131    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   927   seq, 701 user_auth_level_id,132    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   928   seq, 701 user_auth_level_id,133    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   929   seq, 701 user_auth_level_id,134    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   930   seq, 701 user_auth_level_id,135    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   931   seq, 701 user_auth_level_id,136    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   932   seq, 701 user_auth_level_id,137    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   933   seq, 701 user_auth_level_id,138    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   934   seq, 701 user_auth_level_id,139    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   935   seq, 701 user_auth_level_id,140    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   936   seq, 701 user_auth_level_id,141    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   937   seq, 701 user_auth_level_id,142    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   938   seq, 701 user_auth_level_id,143    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   939   seq, 701 user_auth_level_id,144    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   940   seq, 701 user_auth_level_id,145    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   941   seq, 701 user_auth_level_id,146    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   942   seq, 701 user_auth_level_id,147    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   943   seq, 701 user_auth_level_id,148    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   944   seq, 701 user_auth_level_id,149    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   945   seq, 701 user_auth_level_id,150    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   946   seq, 701 user_auth_level_id,151    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   947   seq, 701 user_auth_level_id,152    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   948   seq, 701 user_auth_level_id,153    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   949   seq, 701 user_auth_level_id,154    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   950   seq, 701 user_auth_level_id,155    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   951   seq, 701 user_auth_level_id,156    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   952   seq, 701 user_auth_level_id,157    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   953   seq, 701 user_auth_level_id,158    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   954   seq, 701 user_auth_level_id,159    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   955   seq, 701 user_auth_level_id,160    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   956   seq, 701 user_auth_level_id,161    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   957   seq, 701 user_auth_level_id,162    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   958   seq, 701 user_auth_level_id,163    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   959   seq, 701 user_auth_level_id,164    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   960   seq, 701 user_auth_level_id,165    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   961   seq, 701 user_auth_level_id,166    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   962   seq, 701 user_auth_level_id,167    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   963   seq, 701 user_auth_level_id,168    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   964   seq, 701 user_auth_level_id,169    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   965   seq, 701 user_auth_level_id,170    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   966   seq, 701 user_auth_level_id,171    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   967   seq, 701 user_auth_level_id,172    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   968   seq, 701 user_auth_level_id,173    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   969   seq, 701 user_auth_level_id,174    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   970   seq, 701 user_auth_level_id,175    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   971   seq, 701 user_auth_level_id,176    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   972   seq, 701 user_auth_level_id,177    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   973   seq, 701 user_auth_level_id,178    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   974   seq, 701 user_auth_level_id,179    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   975   seq, 701 user_auth_level_id,180    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   976   seq, 701 user_auth_level_id,181    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   977   seq, 701 user_auth_level_id,182    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   978   seq, 701 user_auth_level_id,183    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   979   seq, 701 user_auth_level_id,184    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   980   seq, 701 user_auth_level_id,185    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   981   seq, 701 user_auth_level_id,186    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   982   seq, 701 user_auth_level_id,187    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   983   seq, 701 user_auth_level_id,188    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   984   seq, 701 user_auth_level_id,189    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   985   seq, 701 user_auth_level_id,190    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   986   seq, 701 user_auth_level_id,191    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   987   seq, 701 user_auth_level_id,192    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   988   seq, 701 user_auth_level_id,193    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   989   seq, 701 user_auth_level_id,194    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   990   seq, 701 user_auth_level_id,195    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   991   seq, 701 user_auth_level_id,196    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   992   seq, 701 user_auth_level_id,197    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   993   seq, 701 user_auth_level_id,198    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   994   seq, 701 user_auth_level_id,199    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   995   seq, 701 user_auth_level_id,200    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   996   seq, 701 user_auth_level_id,201    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   997   seq, 701 user_auth_level_id,202    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   998   seq, 701 user_auth_level_id,203    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   999   seq, 701 user_auth_level_id,204    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   1000   seq, 701 user_auth_level_id,205    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   1001   seq, 701 user_auth_level_id,206    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   1002   seq, 701 user_auth_level_id,207    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   1003   seq, 701 user_auth_level_id,208    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   1004   seq, 701 user_auth_level_id,209    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   1005   seq, 701 user_auth_level_id,210    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   1006   seq, 701 user_auth_level_id,211    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   1007   seq, 701 user_auth_level_id,212    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   1008   seq, 701 user_auth_level_id,213    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   1009   seq, 701 user_auth_level_id,214    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   1010   seq, 701 user_auth_level_id,215    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   1011   seq, 701 user_auth_level_id,216    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   1012   seq, 701 user_auth_level_id,217    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   1013   seq, 701 user_auth_level_id,218    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   1014   seq, 701 user_auth_level_id,219    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   1015   seq, 701 user_auth_level_id,220    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   1016   seq, 701 user_auth_level_id,221    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   1017   seq, 701 user_auth_level_id,222    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   1018   seq, 701 user_auth_level_id,223    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   1019   seq, 701 user_auth_level_id,224    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   1020   seq, 701 user_auth_level_id,225    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   1021   seq, 701 user_auth_level_id,226    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   1022   seq, 701 user_auth_level_id,227    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   1023   seq, 701 user_auth_level_id,228    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   1024   seq, 701 user_auth_level_id,229    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   1025   seq, 701 user_auth_level_id,230    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   1026   seq, 701 user_auth_level_id,231    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   1027   seq, 701 user_auth_level_id,232    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   1028   seq, 701 user_auth_level_id,233    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   1029   seq, 701 user_auth_level_id,234    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   1030   seq, 701 user_auth_level_id,235    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   1031   seq, 701 user_auth_level_id,236    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   1032   seq, 701 user_auth_level_id,237    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   1033   seq, 701 user_auth_level_id,238    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   1034   seq, 701 user_auth_level_id,239    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   1035   seq, 701 user_auth_level_id,240    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   1036   seq, 701 user_auth_level_id,241    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   1037   seq, 701 user_auth_level_id,242    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   1038   seq, 701 user_auth_level_id,243    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   1039   seq, 701 user_auth_level_id,244    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   1040   seq, 701 user_auth_level_id,245    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   1041   seq, 701 user_auth_level_id,246    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   1042   seq, 701 user_auth_level_id,247    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   1043   seq, 701 user_auth_level_id,248    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   1044   seq, 701 user_auth_level_id,249    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   1045   seq, 701 user_auth_level_id,250    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   1046   seq, 701 user_auth_level_id,251    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   1047   seq, 701 user_auth_level_id,252    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   1048   seq, 701 user_auth_level_id,253    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   1049   seq, 701 user_auth_level_id,254    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   1050   seq, 701 user_auth_level_id,255    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1051   seq, 701 user_auth_level_id,256    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   1052   seq, 701 user_auth_level_id,257    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   1053   seq, 701 user_auth_level_id,258    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   1054   seq, 701 user_auth_level_id,259    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   1055   seq, 701 user_auth_level_id,260    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1056   seq, 701 user_auth_level_id,261    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1057   seq, 701 user_auth_level_id,262    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1058   seq, 701 user_auth_level_id,263    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1059   seq, 701 user_auth_level_id,264    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1060   seq, 701 user_auth_level_id,265    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1061   seq, 990 user_auth_level_id,1    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   1062   seq, 990 user_auth_level_id,2    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   1063   seq, 990 user_auth_level_id,3    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   1064   seq, 990 user_auth_level_id,4    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   1065   seq, 990 user_auth_level_id,5    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1066   seq, 990 user_auth_level_id,6    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1067   seq, 990 user_auth_level_id,7    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1068   seq, 990 user_auth_level_id,8    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1069   seq, 990 user_auth_level_id,9    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1070   seq, 990 user_auth_level_id,10    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1071   seq, 990 user_auth_level_id,11    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1072   seq, 990 user_auth_level_id,12    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1073   seq, 990 user_auth_level_id,13    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1074   seq, 990 user_auth_level_id,14    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1075   seq, 990 user_auth_level_id,15    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1076   seq, 990 user_auth_level_id,16    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1077   seq, 990 user_auth_level_id,17    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1078   seq, 990 user_auth_level_id,18    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1079   seq, 990 user_auth_level_id,19    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1080   seq, 990 user_auth_level_id,20    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1081   seq, 990 user_auth_level_id,21    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1082   seq, 990 user_auth_level_id,22    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1083   seq, 990 user_auth_level_id,23    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1084   seq, 990 user_auth_level_id,24    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1085   seq, 990 user_auth_level_id,25    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1086   seq, 990 user_auth_level_id,26    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   1087   seq, 990 user_auth_level_id,27    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   1088   seq, 990 user_auth_level_id,28    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   1089   seq, 990 user_auth_level_id,29    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   1090   seq, 990 user_auth_level_id,30    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1091   seq, 990 user_auth_level_id,31    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1092   seq, 990 user_auth_level_id,32    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1093   seq, 990 user_auth_level_id,33    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1094   seq, 990 user_auth_level_id,34    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1095   seq, 990 user_auth_level_id,35    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1096   seq, 990 user_auth_level_id,36    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1097   seq, 990 user_auth_level_id,37    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1098   seq, 990 user_auth_level_id,38    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1099   seq, 990 user_auth_level_id,39    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1100   seq, 990 user_auth_level_id,40    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1101   seq, 990 user_auth_level_id,41    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1102   seq, 990 user_auth_level_id,42    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1103   seq, 990 user_auth_level_id,43    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1104   seq, 990 user_auth_level_id,44    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1105   seq, 990 user_auth_level_id,45    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1106   seq, 990 user_auth_level_id,46    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   1107   seq, 990 user_auth_level_id,47    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   1108   seq, 990 user_auth_level_id,48    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   1109   seq, 990 user_auth_level_id,49    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   1110   seq, 990 user_auth_level_id,50    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1111   seq, 990 user_auth_level_id,51    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1112   seq, 990 user_auth_level_id,52    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1113   seq, 990 user_auth_level_id,53    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1114   seq, 990 user_auth_level_id,54    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1115   seq, 990 user_auth_level_id,55    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1116   seq, 990 user_auth_level_id,56    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1117   seq, 990 user_auth_level_id,57    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1118   seq, 990 user_auth_level_id,58    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1119   seq, 990 user_auth_level_id,59    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1120   seq, 990 user_auth_level_id,60    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1121   seq, 990 user_auth_level_id,61    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   1122   seq, 990 user_auth_level_id,62    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   1123   seq, 990 user_auth_level_id,63    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   1124   seq, 990 user_auth_level_id,64    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   1125   seq, 990 user_auth_level_id,65    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1126   seq, 990 user_auth_level_id,66    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1127   seq, 990 user_auth_level_id,67    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1128   seq, 990 user_auth_level_id,68    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1129   seq, 990 user_auth_level_id,69    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1130   seq, 990 user_auth_level_id,70    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1131   seq, 990 user_auth_level_id,71    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1132   seq, 990 user_auth_level_id,72    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1133   seq, 990 user_auth_level_id,73    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1134   seq, 990 user_auth_level_id,74    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1135   seq, 990 user_auth_level_id,75    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1136   seq, 990 user_auth_level_id,76    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1137   seq, 990 user_auth_level_id,77    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1138   seq, 990 user_auth_level_id,78    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1139   seq, 990 user_auth_level_id,79    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1140   seq, 990 user_auth_level_id,80    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1141   seq, 990 user_auth_level_id,81    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1142   seq, 990 user_auth_level_id,82    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1143   seq, 990 user_auth_level_id,83    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1144   seq, 990 user_auth_level_id,84    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1145   seq, 990 user_auth_level_id,85    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1146   seq, 990 user_auth_level_id,86    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1147   seq, 990 user_auth_level_id,87    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1148   seq, 990 user_auth_level_id,88    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1149   seq, 990 user_auth_level_id,89    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1150   seq, 990 user_auth_level_id,90    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1151   seq, 990 user_auth_level_id,91    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1152   seq, 990 user_auth_level_id,92    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1153   seq, 990 user_auth_level_id,93    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1154   seq, 990 user_auth_level_id,94    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1155   seq, 990 user_auth_level_id,95    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1156   seq, 990 user_auth_level_id,96    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1157   seq, 990 user_auth_level_id,97    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1158   seq, 990 user_auth_level_id,98    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1159   seq, 990 user_auth_level_id,99    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1160   seq, 990 user_auth_level_id,100    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1161   seq, 990 user_auth_level_id,101    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1162   seq, 990 user_auth_level_id,102    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1163   seq, 990 user_auth_level_id,103    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1164   seq, 990 user_auth_level_id,104    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1165   seq, 990 user_auth_level_id,105    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1166   seq, 990 user_auth_level_id,106    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1167   seq, 990 user_auth_level_id,107    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1168   seq, 990 user_auth_level_id,108    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1169   seq, 990 user_auth_level_id,109    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1170   seq, 990 user_auth_level_id,110    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1171   seq, 990 user_auth_level_id,111    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1172   seq, 990 user_auth_level_id,112    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1173   seq, 990 user_auth_level_id,113    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1174   seq, 990 user_auth_level_id,114    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1175   seq, 990 user_auth_level_id,115    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1176   seq, 990 user_auth_level_id,116    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1177   seq, 990 user_auth_level_id,117    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1178   seq, 990 user_auth_level_id,118    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1179   seq, 990 user_auth_level_id,119    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1180   seq, 990 user_auth_level_id,120    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1181   seq, 990 user_auth_level_id,121    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   1182   seq, 990 user_auth_level_id,122    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   1183   seq, 990 user_auth_level_id,123    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   1184   seq, 990 user_auth_level_id,124    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   1185   seq, 990 user_auth_level_id,125    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1186   seq, 990 user_auth_level_id,126    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1187   seq, 990 user_auth_level_id,127    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1188   seq, 990 user_auth_level_id,128    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1189   seq, 990 user_auth_level_id,129    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1190   seq, 990 user_auth_level_id,130    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1191   seq, 990 user_auth_level_id,131    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   1192   seq, 990 user_auth_level_id,132    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   1193   seq, 990 user_auth_level_id,133    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   1194   seq, 990 user_auth_level_id,134    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   1195   seq, 990 user_auth_level_id,135    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1196   seq, 990 user_auth_level_id,136    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1197   seq, 990 user_auth_level_id,137    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1198   seq, 990 user_auth_level_id,138    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1199   seq, 990 user_auth_level_id,139    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1200   seq, 990 user_auth_level_id,140    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1201   seq, 990 user_auth_level_id,141    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1202   seq, 990 user_auth_level_id,142    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1203   seq, 990 user_auth_level_id,143    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1204   seq, 990 user_auth_level_id,144    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1205   seq, 990 user_auth_level_id,145    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1206   seq, 990 user_auth_level_id,146    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1207   seq, 990 user_auth_level_id,147    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1208   seq, 990 user_auth_level_id,148    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1209   seq, 990 user_auth_level_id,149    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1210   seq, 990 user_auth_level_id,150    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1211   seq, 990 user_auth_level_id,151    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1212   seq, 990 user_auth_level_id,152    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1213   seq, 990 user_auth_level_id,153    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1214   seq, 990 user_auth_level_id,154    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1215   seq, 990 user_auth_level_id,155    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1216   seq, 990 user_auth_level_id,156    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   1217   seq, 990 user_auth_level_id,157    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   1218   seq, 990 user_auth_level_id,158    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   1219   seq, 990 user_auth_level_id,159    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   1220   seq, 990 user_auth_level_id,160    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1221   seq, 990 user_auth_level_id,161    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1222   seq, 990 user_auth_level_id,162    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1223   seq, 990 user_auth_level_id,163    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1224   seq, 990 user_auth_level_id,164    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1225   seq, 990 user_auth_level_id,165    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1226   seq, 990 user_auth_level_id,166    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1227   seq, 990 user_auth_level_id,167    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1228   seq, 990 user_auth_level_id,168    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1229   seq, 990 user_auth_level_id,169    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1230   seq, 990 user_auth_level_id,170    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1231   seq, 990 user_auth_level_id,171    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1232   seq, 990 user_auth_level_id,172    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1233   seq, 990 user_auth_level_id,173    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1234   seq, 990 user_auth_level_id,174    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1235   seq, 990 user_auth_level_id,175    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1236   seq, 990 user_auth_level_id,176    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   1237   seq, 990 user_auth_level_id,177    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   1238   seq, 990 user_auth_level_id,178    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   1239   seq, 990 user_auth_level_id,179    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   1240   seq, 990 user_auth_level_id,180    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1241   seq, 990 user_auth_level_id,181    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1242   seq, 990 user_auth_level_id,182    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1243   seq, 990 user_auth_level_id,183    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1244   seq, 990 user_auth_level_id,184    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1245   seq, 990 user_auth_level_id,185    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1246   seq, 990 user_auth_level_id,186    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1247   seq, 990 user_auth_level_id,187    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1248   seq, 990 user_auth_level_id,188    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1249   seq, 990 user_auth_level_id,189    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1250   seq, 990 user_auth_level_id,190    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1251   seq, 990 user_auth_level_id,191    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1252   seq, 990 user_auth_level_id,192    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1253   seq, 990 user_auth_level_id,193    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1254   seq, 990 user_auth_level_id,194    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1255   seq, 990 user_auth_level_id,195    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1256   seq, 990 user_auth_level_id,196    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1257   seq, 990 user_auth_level_id,197    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1258   seq, 990 user_auth_level_id,198    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1259   seq, 990 user_auth_level_id,199    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1260   seq, 990 user_auth_level_id,200    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1261   seq, 990 user_auth_level_id,201    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   1262   seq, 990 user_auth_level_id,202    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   1263   seq, 990 user_auth_level_id,203    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   1264   seq, 990 user_auth_level_id,204    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   1265   seq, 990 user_auth_level_id,205    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1266   seq, 990 user_auth_level_id,206    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1267   seq, 990 user_auth_level_id,207    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1268   seq, 990 user_auth_level_id,208    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1269   seq, 990 user_auth_level_id,209    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1270   seq, 990 user_auth_level_id,210    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1271   seq, 990 user_auth_level_id,211    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1272   seq, 990 user_auth_level_id,212    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1273   seq, 990 user_auth_level_id,213    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1274   seq, 990 user_auth_level_id,214    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1275   seq, 990 user_auth_level_id,215    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1276   seq, 990 user_auth_level_id,216    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1277   seq, 990 user_auth_level_id,217    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1278   seq, 990 user_auth_level_id,218    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1279   seq, 990 user_auth_level_id,219    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1280   seq, 990 user_auth_level_id,220    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1281   seq, 990 user_auth_level_id,221    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1282   seq, 990 user_auth_level_id,222    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1283   seq, 990 user_auth_level_id,223    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1284   seq, 990 user_auth_level_id,224    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1285   seq, 990 user_auth_level_id,225    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1286   seq, 990 user_auth_level_id,226    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   1287   seq, 990 user_auth_level_id,227    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   1288   seq, 990 user_auth_level_id,228    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   1289   seq, 990 user_auth_level_id,229    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   1290   seq, 990 user_auth_level_id,230    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1291   seq, 990 user_auth_level_id,231    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1292   seq, 990 user_auth_level_id,232    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1293   seq, 990 user_auth_level_id,233    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1294   seq, 990 user_auth_level_id,234    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1295   seq, 990 user_auth_level_id,235    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1296   seq, 990 user_auth_level_id,236    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1297   seq, 990 user_auth_level_id,237    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1298   seq, 990 user_auth_level_id,238    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1299   seq, 990 user_auth_level_id,239    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1300   seq, 990 user_auth_level_id,240    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1301   seq, 990 user_auth_level_id,241    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1302   seq, 990 user_auth_level_id,242    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1303   seq, 990 user_auth_level_id,243    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1304   seq, 990 user_auth_level_id,244    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1305   seq, 990 user_auth_level_id,245    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1306   seq, 990 user_auth_level_id,246    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1307   seq, 990 user_auth_level_id,247    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1308   seq, 990 user_auth_level_id,248    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1309   seq, 990 user_auth_level_id,249    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1310   seq, 990 user_auth_level_id,250    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1311   seq, 990 user_auth_level_id,251    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1312   seq, 990 user_auth_level_id,252    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1313   seq, 990 user_auth_level_id,253    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1314   seq, 990 user_auth_level_id,254    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1315   seq, 990 user_auth_level_id,255    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1316   seq, 990 user_auth_level_id,256    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   1317   seq, 990 user_auth_level_id,257    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   1318   seq, 990 user_auth_level_id,258    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   1319   seq, 990 user_auth_level_id,259    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   1320   seq, 990 user_auth_level_id,260    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1321   seq, 990 user_auth_level_id,261    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1322   seq, 990 user_auth_level_id,262    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1323   seq, 990 user_auth_level_id,263    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1324   seq, 990 user_auth_level_id,264    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1325   seq, 990 user_auth_level_id,265    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1326   seq, 999 user_auth_level_id,1    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   1327   seq, 999 user_auth_level_id,2    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   1328   seq, 999 user_auth_level_id,3    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   1329   seq, 999 user_auth_level_id,4    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   1330   seq, 999 user_auth_level_id,5    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1331   seq, 999 user_auth_level_id,6    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1332   seq, 999 user_auth_level_id,7    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1333   seq, 999 user_auth_level_id,8    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1334   seq, 999 user_auth_level_id,9    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1335   seq, 999 user_auth_level_id,10    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1336   seq, 999 user_auth_level_id,11    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1337   seq, 999 user_auth_level_id,12    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1338   seq, 999 user_auth_level_id,13    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1339   seq, 999 user_auth_level_id,14    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1340   seq, 999 user_auth_level_id,15    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1341   seq, 999 user_auth_level_id,16    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1342   seq, 999 user_auth_level_id,17    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1343   seq, 999 user_auth_level_id,18    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1344   seq, 999 user_auth_level_id,19    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1345   seq, 999 user_auth_level_id,20    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1346   seq, 999 user_auth_level_id,21    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1347   seq, 999 user_auth_level_id,22    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1348   seq, 999 user_auth_level_id,23    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1349   seq, 999 user_auth_level_id,24    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1350   seq, 999 user_auth_level_id,25    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1351   seq, 999 user_auth_level_id,26    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   1352   seq, 999 user_auth_level_id,27    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   1353   seq, 999 user_auth_level_id,28    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   1354   seq, 999 user_auth_level_id,29    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   1355   seq, 999 user_auth_level_id,30    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1356   seq, 999 user_auth_level_id,31    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1357   seq, 999 user_auth_level_id,32    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1358   seq, 999 user_auth_level_id,33    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1359   seq, 999 user_auth_level_id,34    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1360   seq, 999 user_auth_level_id,35    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1361   seq, 999 user_auth_level_id,36    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1362   seq, 999 user_auth_level_id,37    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1363   seq, 999 user_auth_level_id,38    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1364   seq, 999 user_auth_level_id,39    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1365   seq, 999 user_auth_level_id,40    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1366   seq, 999 user_auth_level_id,41    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1367   seq, 999 user_auth_level_id,42    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1368   seq, 999 user_auth_level_id,43    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1369   seq, 999 user_auth_level_id,44    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1370   seq, 999 user_auth_level_id,45    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1371   seq, 999 user_auth_level_id,46    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   1372   seq, 999 user_auth_level_id,47    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   1373   seq, 999 user_auth_level_id,48    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   1374   seq, 999 user_auth_level_id,49    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   1375   seq, 999 user_auth_level_id,50    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1376   seq, 999 user_auth_level_id,51    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1377   seq, 999 user_auth_level_id,52    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1378   seq, 999 user_auth_level_id,53    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1379   seq, 999 user_auth_level_id,54    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1380   seq, 999 user_auth_level_id,55    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1381   seq, 999 user_auth_level_id,56    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1382   seq, 999 user_auth_level_id,57    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1383   seq, 999 user_auth_level_id,58    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1384   seq, 999 user_auth_level_id,59    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1385   seq, 999 user_auth_level_id,60    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1386   seq, 999 user_auth_level_id,61    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   1387   seq, 999 user_auth_level_id,62    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   1388   seq, 999 user_auth_level_id,63    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   1389   seq, 999 user_auth_level_id,64    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   1390   seq, 999 user_auth_level_id,65    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1391   seq, 999 user_auth_level_id,66    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1392   seq, 999 user_auth_level_id,67    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1393   seq, 999 user_auth_level_id,68    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1394   seq, 999 user_auth_level_id,69    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1395   seq, 999 user_auth_level_id,70    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1396   seq, 999 user_auth_level_id,71    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1397   seq, 999 user_auth_level_id,72    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1398   seq, 999 user_auth_level_id,73    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1399   seq, 999 user_auth_level_id,74    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1400   seq, 999 user_auth_level_id,75    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1401   seq, 999 user_auth_level_id,76    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1402   seq, 999 user_auth_level_id,77    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1403   seq, 999 user_auth_level_id,78    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1404   seq, 999 user_auth_level_id,79    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1405   seq, 999 user_auth_level_id,80    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1406   seq, 999 user_auth_level_id,81    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1407   seq, 999 user_auth_level_id,82    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1408   seq, 999 user_auth_level_id,83    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1409   seq, 999 user_auth_level_id,84    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1410   seq, 999 user_auth_level_id,85    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1411   seq, 999 user_auth_level_id,86    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1412   seq, 999 user_auth_level_id,87    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1413   seq, 999 user_auth_level_id,88    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1414   seq, 999 user_auth_level_id,89    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1415   seq, 999 user_auth_level_id,90    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1416   seq, 999 user_auth_level_id,91    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1417   seq, 999 user_auth_level_id,92    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1418   seq, 999 user_auth_level_id,93    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1419   seq, 999 user_auth_level_id,94    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1420   seq, 999 user_auth_level_id,95    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1421   seq, 999 user_auth_level_id,96    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1422   seq, 999 user_auth_level_id,97    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1423   seq, 999 user_auth_level_id,98    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1424   seq, 999 user_auth_level_id,99    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1425   seq, 999 user_auth_level_id,100    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1426   seq, 999 user_auth_level_id,101    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1427   seq, 999 user_auth_level_id,102    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1428   seq, 999 user_auth_level_id,103    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1429   seq, 999 user_auth_level_id,104    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1430   seq, 999 user_auth_level_id,105    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1431   seq, 999 user_auth_level_id,106    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1432   seq, 999 user_auth_level_id,107    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1433   seq, 999 user_auth_level_id,108    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1434   seq, 999 user_auth_level_id,109    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1435   seq, 999 user_auth_level_id,110    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1436   seq, 999 user_auth_level_id,111    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1437   seq, 999 user_auth_level_id,112    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1438   seq, 999 user_auth_level_id,113    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1439   seq, 999 user_auth_level_id,114    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1440   seq, 999 user_auth_level_id,115    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1441   seq, 999 user_auth_level_id,116    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1442   seq, 999 user_auth_level_id,117    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1443   seq, 999 user_auth_level_id,118    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1444   seq, 999 user_auth_level_id,119    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1445   seq, 999 user_auth_level_id,120    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1446   seq, 999 user_auth_level_id,121    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   1447   seq, 999 user_auth_level_id,122    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   1448   seq, 999 user_auth_level_id,123    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   1449   seq, 999 user_auth_level_id,124    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   1450   seq, 999 user_auth_level_id,125    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1451   seq, 999 user_auth_level_id,126    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1452   seq, 999 user_auth_level_id,127    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1453   seq, 999 user_auth_level_id,128    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1454   seq, 999 user_auth_level_id,129    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1455   seq, 999 user_auth_level_id,130    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1456   seq, 999 user_auth_level_id,131    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   1457   seq, 999 user_auth_level_id,132    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   1458   seq, 999 user_auth_level_id,133    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   1459   seq, 999 user_auth_level_id,134    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   1460   seq, 999 user_auth_level_id,135    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1461   seq, 999 user_auth_level_id,136    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1462   seq, 999 user_auth_level_id,137    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1463   seq, 999 user_auth_level_id,138    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1464   seq, 999 user_auth_level_id,139    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1465   seq, 999 user_auth_level_id,140    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1466   seq, 999 user_auth_level_id,141    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1467   seq, 999 user_auth_level_id,142    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1468   seq, 999 user_auth_level_id,143    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1469   seq, 999 user_auth_level_id,144    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1470   seq, 999 user_auth_level_id,145    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1471   seq, 999 user_auth_level_id,146    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1472   seq, 999 user_auth_level_id,147    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1473   seq, 999 user_auth_level_id,148    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1474   seq, 999 user_auth_level_id,149    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1475   seq, 999 user_auth_level_id,150    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1476   seq, 999 user_auth_level_id,151    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1477   seq, 999 user_auth_level_id,152    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1478   seq, 999 user_auth_level_id,153    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1479   seq, 999 user_auth_level_id,154    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1480   seq, 999 user_auth_level_id,155    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1481   seq, 999 user_auth_level_id,156    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   1482   seq, 999 user_auth_level_id,157    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   1483   seq, 999 user_auth_level_id,158    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   1484   seq, 999 user_auth_level_id,159    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   1485   seq, 999 user_auth_level_id,160    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1486   seq, 999 user_auth_level_id,161    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1487   seq, 999 user_auth_level_id,162    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1488   seq, 999 user_auth_level_id,163    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1489   seq, 999 user_auth_level_id,164    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1490   seq, 999 user_auth_level_id,165    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1491   seq, 999 user_auth_level_id,166    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1492   seq, 999 user_auth_level_id,167    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1493   seq, 999 user_auth_level_id,168    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1494   seq, 999 user_auth_level_id,169    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1495   seq, 999 user_auth_level_id,170    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1496   seq, 999 user_auth_level_id,171    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1497   seq, 999 user_auth_level_id,172    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1498   seq, 999 user_auth_level_id,173    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1499   seq, 999 user_auth_level_id,174    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1500   seq, 999 user_auth_level_id,175    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1501   seq, 999 user_auth_level_id,176    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   1502   seq, 999 user_auth_level_id,177    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   1503   seq, 999 user_auth_level_id,178    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   1504   seq, 999 user_auth_level_id,179    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   1505   seq, 999 user_auth_level_id,180    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1506   seq, 999 user_auth_level_id,181    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1507   seq, 999 user_auth_level_id,182    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1508   seq, 999 user_auth_level_id,183    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1509   seq, 999 user_auth_level_id,184    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1510   seq, 999 user_auth_level_id,185    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1511   seq, 999 user_auth_level_id,186    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1512   seq, 999 user_auth_level_id,187    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1513   seq, 999 user_auth_level_id,188    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1514   seq, 999 user_auth_level_id,189    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1515   seq, 999 user_auth_level_id,190    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1516   seq, 999 user_auth_level_id,191    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1517   seq, 999 user_auth_level_id,192    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1518   seq, 999 user_auth_level_id,193    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1519   seq, 999 user_auth_level_id,194    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1520   seq, 999 user_auth_level_id,195    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1521   seq, 999 user_auth_level_id,196    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1522   seq, 999 user_auth_level_id,197    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1523   seq, 999 user_auth_level_id,198    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1524   seq, 999 user_auth_level_id,199    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1525   seq, 999 user_auth_level_id,200    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1526   seq, 999 user_auth_level_id,201    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   1527   seq, 999 user_auth_level_id,202    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   1528   seq, 999 user_auth_level_id,203    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   1529   seq, 999 user_auth_level_id,204    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   1530   seq, 999 user_auth_level_id,205    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1531   seq, 999 user_auth_level_id,206    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1532   seq, 999 user_auth_level_id,207    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1533   seq, 999 user_auth_level_id,208    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1534   seq, 999 user_auth_level_id,209    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1535   seq, 999 user_auth_level_id,210    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1536   seq, 999 user_auth_level_id,211    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1537   seq, 999 user_auth_level_id,212    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1538   seq, 999 user_auth_level_id,213    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1539   seq, 999 user_auth_level_id,214    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1540   seq, 999 user_auth_level_id,215    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1541   seq, 999 user_auth_level_id,216    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1542   seq, 999 user_auth_level_id,217    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1543   seq, 999 user_auth_level_id,218    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1544   seq, 999 user_auth_level_id,219    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1545   seq, 999 user_auth_level_id,220    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1546   seq, 999 user_auth_level_id,221    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1547   seq, 999 user_auth_level_id,222    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1548   seq, 999 user_auth_level_id,223    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1549   seq, 999 user_auth_level_id,224    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1550   seq, 999 user_auth_level_id,225    menu_function_seq, '' note, 0     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1551   seq, 999 user_auth_level_id,226    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   1552   seq, 999 user_auth_level_id,227    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   1553   seq, 999 user_auth_level_id,228    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   1554   seq, 999 user_auth_level_id,229    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   1555   seq, 999 user_auth_level_id,230    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1556   seq, 999 user_auth_level_id,231    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1557   seq, 999 user_auth_level_id,232    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1558   seq, 999 user_auth_level_id,233    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1559   seq, 999 user_auth_level_id,234    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1560   seq, 999 user_auth_level_id,235    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1561   seq, 999 user_auth_level_id,236    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1562   seq, 999 user_auth_level_id,237    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1563   seq, 999 user_auth_level_id,238    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1564   seq, 999 user_auth_level_id,239    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1565   seq, 999 user_auth_level_id,240    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1566   seq, 999 user_auth_level_id,241    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1567   seq, 999 user_auth_level_id,242    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1568   seq, 999 user_auth_level_id,243    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1569   seq, 999 user_auth_level_id,244    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1570   seq, 999 user_auth_level_id,245    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1571   seq, 999 user_auth_level_id,246    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1572   seq, 999 user_auth_level_id,247    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1573   seq, 999 user_auth_level_id,248    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1574   seq, 999 user_auth_level_id,249    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1575   seq, 999 user_auth_level_id,250    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1576   seq, 999 user_auth_level_id,251    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1577   seq, 999 user_auth_level_id,252    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1578   seq, 999 user_auth_level_id,253    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1579   seq, 999 user_auth_level_id,254    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1580   seq, 999 user_auth_level_id,255    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1581   seq, 999 user_auth_level_id,256    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   1582   seq, 999 user_auth_level_id,257    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   1583   seq, 999 user_auth_level_id,258    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   1584   seq, 999 user_auth_level_id,259    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--UNION ALL SELECT   1585   seq, 999 user_auth_level_id,260    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1586   seq, 999 user_auth_level_id,261    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1587   seq, 999 user_auth_level_id,262    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1588   seq, 999 user_auth_level_id,263    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1589   seq, 999 user_auth_level_id,264    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT   1590   seq, 999 user_auth_level_id,265    menu_function_seq, '' note, 1     use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip

) X
WHERE NOT EXISTS (SELECT * FROM public.setting WHERE classification='DB' AND key ='setting' AND attribute1='true');

SELECT pg_catalog.setval('public.auth_level_menu_seq', 1591, false)
WHERE NOT EXISTS (SELECT * FROM public.setting WHERE classification='DB' AND key ='setting' AND attribute1='true');

--메뉴관련 추가 작업 끝---------------------------

--연락처 정보
INSERT INTO public.staffcontact(seq, affiliation_id, name, phone, mobile, email, job_title_id, university_seq, department_seq, department_name, note, use_class, inserted, inserted_id, inserted_ip) 
SELECT X.*
FROM(
--운영위원회(1)
  		  SELECT  0  seq, 1 affiliation_id, '등록안됨'	"name", '' 							phone, '' 				mobile, '' 							email, 0 job_title_id, 0 		university_seq, 0  		department_seq, '' 					department_name, '등록되지 않는 열 추가' 		note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT  1  seq, 1 affiliation_id, '조성용' 	"name", '062-530-1862' 				phone, '010-9929-1862' 	mobile, 'syc@jnu.ac.kr' 			email, 11 job_title_id, 4 		university_seq, 0  		department_seq, '' 					department_name, '사업추진위원회,자체평가 위원회' note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT  2  seq, 1 affiliation_id, '김경석' 	"name", '' 							phone, '010-8611-9442' 	mobile, 'kyungbaekkim@gmail.com '	email, 5  job_title_id, 4 		university_seq, null 	department_seq, '' 					department_name, '' 					note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT  3  seq, 1 affiliation_id, '박승식' 	"name", '' 							phone, '010-6600-8162' 	mobile, '' 							email, 5  job_title_id, 4 		university_seq, null 	department_seq, '' 					department_name, '' 					note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT  4  seq, 1 affiliation_id, '유승환' 	"name", '' 							phone, '010-9636-7123' 	mobile, 'seunghwan.yoo@gmail.com' 	email, 5  job_title_id, 4 		university_seq, null 	department_seq, '' 					department_name, '' 					note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT  5  seq, 1 affiliation_id, '이민석' 	"name", '' 							phone, '010-6426-1507' 	mobile, 'leeminseok@jnu.ac.kr' 		email, 5  job_title_id, 4 		university_seq, null 	department_seq, '' 					department_name, '' 					note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT  6  seq, 1 affiliation_id, '이동휘' 	"name", '' 							phone, '010-8838-0331' 	mobile, 'dhclub@dsu.ac.kr' 			email, 5  job_title_id, 1 		university_seq, null 	department_seq, '' 					department_name, '' 					note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT  7  seq, 1 affiliation_id, '차주환' 	"name", '061-450-2008' 				phone, '010-3278-4276' 	mobile, 'jhcha@mokpo.ac.kr' 		email, 21 job_title_id, 2 	 	university_seq, null    department_seq, '인재개발원' 			department_name, '자체평가 위원회' 			note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT  8  seq, 1 affiliation_id, '선우훈' 	"name", '' 							phone, '010-8715-2536' 	mobile, 'uhun906@scnu.ac.kr' 		email, 5  job_title_id, 3 		university_seq, null    department_seq, '' 					department_name, '' 					note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT  9  seq, 1 affiliation_id, '정제평' 	"name", '' 							phone, '010-4001-2443' 	mobile, 'safecon@honam.ac.kr' 		email, 5  job_title_id, 5 		university_seq, null    department_seq, '' 					department_name, '' 					note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--실무자(조교 및 담당자)(2)
UNION ALL SELECT  10 seq, 2 affiliation_id, '오승하' 	"name", '062-530-1750' 				phone, '' 				mobile, 'osh0327@jnu.ac.kr' 		email, 19 job_title_id, 4 		university_seq, 29   	department_seq, '' 					department_name, '' 					note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT  11 seq, 2 affiliation_id, '오경아' 	"name", '062-530-1800' 				phone, '' 				mobile, 'oka@jnu.ac.kr' 			email, 19 job_title_id, 4 		university_seq, 29   	department_seq, '' 					department_name, '' 					note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT  12 seq, 2 affiliation_id, '김은미' 	"name", '062-530-1801' 				phone, '' 				mobile, 'cico98@jnu.ac.kr' 			email, 19 job_title_id, 4 		university_seq, null    department_seq, '소프트웨어학과' 		department_name, '' 					note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT  13 seq, 2 affiliation_id, '문은비' 	"name", '062-530-1751' 				phone, '' 				mobile, 'eb8916@jnu.ac.kr' 			email, 19 job_title_id, 4 		university_seq, null    department_seq, '컴퓨터정보통신공학과' 	department_name, '' 					note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT  14 seq, 2 affiliation_id, '김민재' 	"name", '062-530-3420' 				phone, ''	 			mobile, 'kimmin1210@jnu.ac.kr' 		email, 19 job_title_id, 4 		university_seq, null    department_seq, '소프트웨어공학과' 		department_name, '' 					note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT  15 seq, 2 affiliation_id, '최미진' 	"name", '841670' 					phone, '010-7610-3810'  mobile, 'mmmade@jnu.ac.kr' 			email, 19 job_title_id, 4 		university_seq, 31   	department_seq, '' 					department_name, '' 					note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT  16 seq, 2 affiliation_id, '' 		"name", '062-530-2150'  			phone, '' 				mobile, '' 							email, 3  job_title_id, 4 		university_seq, 32   	department_seq, '' 					department_name, '' 					note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT  17 seq, 2 affiliation_id, '임소연'  "name", '' 							phone, '010-2955-9192' 	mobile, 'limsy0803@gamil.com' 		email, 19 job_title_id, 4 		university_seq, 33   	department_seq, '' 					department_name, '' 					note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT  18 seq, 2 affiliation_id, '문보빈'  "name", '062-530-1957' 				phone, '' 				mobile, '' 							email, 19 job_title_id, 4 		university_seq, 34   	department_seq, '' 					department_name, '' 					note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT  19 seq, 2 affiliation_id, '이영현'  "name", '' 							phone, '010-9524-9963' 	mobile, '' 							email, 19 job_title_id, 4 		university_seq, 35   	department_seq, '' 					department_name, '' 					note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT  20 seq, 2 affiliation_id, '이지현'  "name", '' 							phone, '010-3519-8535' 	mobile, 'dldudgus27@naver.com' 		email, 19 job_title_id, 4 		university_seq, 36   	department_seq, '' 					department_name, '' 					note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT  21 seq, 2 affiliation_id, '이창수'  "name", '061-330-3198' 				phone, '010-9850-6477' 	mobile, 'ckdtn2867@naver.com' 		email, 19 job_title_id, 1 		university_seq, 2    	department_seq, '' 					department_name, '' 					note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT  22 seq, 2 affiliation_id, '' 		"name", '061-330-3364' 				phone, '' 				mobile, '' 							email, 3  job_title_id, 1 		university_seq, 3    	department_seq, '' 					department_name, '' 					note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT  23 seq, 2 affiliation_id, '' 		"name", '061-330-3950' 				phone, '' 				mobile, '' 							email, 3  job_title_id, 1 		university_seq, 4    	department_seq, '' 					department_name, '' 					note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT  24 seq, 2 affiliation_id, '' 		"name", '061-330-3348' 				phone, '' 				mobile, '' 							email, 3  job_title_id, 1 		university_seq, 5    	department_seq, '' 					department_name, '' 					note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT  25 seq, 2 affiliation_id, '' 		"name", '061-330-3178' 				phone, '' 				mobile, '' 							email, 3  job_title_id, 1 		university_seq, 6    	department_seq, '' 					department_name, '' 					note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT  26 seq, 2 affiliation_id, '' 		"name", '061-330-3120' 				phone, '' 				mobile, '' 							email, 3  job_title_id, 1 		university_seq, 7    	department_seq, '' 					department_name, '' 					note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT  27 seq, 2 affiliation_id, '허지숙'  "name", '061-450-2918' 				phone, '010-9583-8225' 	mobile, 'jsher@mokpo.ac.kr' 		email, 20 job_title_id, 2 		university_seq, null    department_seq, '인재개발원' 			department_name, '' 					note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT  28 seq, 2 affiliation_id, '' 		"name", '061-450-2440' 				phone, '' 				mobile, '' 							email, 3  job_title_id, 2 		university_seq, 9    	department_seq, '' 					department_name, '' 					note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT  29 seq, 2 affiliation_id, '송유나' 	"name", '061-450-2770' 				phone, '' 				mobile, 'software@mokpo.ac.kr' 		email, 3  job_title_id, 2 		university_seq, 10   	department_seq, '' 					department_name, '' 					note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT  30 seq, 2 affiliation_id, '' 		"name", '061-450-2710' 				phone, '' 				mobile, 'info@mokpo.ac.kr ' 		email, 19 job_title_id, 2 		university_seq, 11   	department_seq, '' 					department_name, '' 					note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT  31 seq, 2 affiliation_id, '' 		"name", '061-450-2430,061-450-6470' phone, '' 				mobile, '' 							email, 3  job_title_id, 2 		university_seq, 13   	department_seq, '' 					department_name, '' 					note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT  32 seq, 2 affiliation_id, '이명희'  "name", '' 							phone, '010-8226-2280' 	mobile, 'imissu@mokpo.co.kr' 		email, 19 job_title_id, 2 		university_seq, null    department_seq, '정보전자공학과' 		department_name, '' 					note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT  33 seq, 2 affiliation_id, '김민정'  "name", '061-450-2750' 				phone, '' 				mobile, 'alswjd129@mokpo.ac.kr ' 	email, 19 job_title_id, 2 		university_seq, 12   	department_seq, '' 					department_name, '' 					note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT  34 seq, 2 affiliation_id, '김지혜'  "name", '061-450-2370' 				phone, '010-5014-6110' 	mobile, '2019592@honam.ac.kr' 		email, 19 job_title_id, 2 		university_seq, 14   	department_seq, '' 					department_name, '' 					note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT  35 seq, 2 affiliation_id, '' 		"name", '061-450-2220' 				phone, '' 				mobile, '' 							email, 3  job_title_id, 2 		university_seq, 16   	department_seq, '' 					department_name, '' 					note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT  36 seq, 2 affiliation_id, '' 		"name", '061-450-2204,061-450-2720' phone, '' 				mobile, '' 							email, 19 job_title_id, 2 		university_seq, 17   	department_seq, '' 					department_name, '' 					note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT  37 seq, 2 affiliation_id, '이경자' 	"name", '061-750-3152' 				phone, '' 				mobile, 'leejg@scnu.ac.kr ' 		email, 20 job_title_id, 3 		university_seq, null    department_seq, '기획처' 				department_name, '' 					note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT  38 seq, 2 affiliation_id, '정가영' 	"name", '' 							phone, '010-7122-6512' 	mobile, '' 							email, 19 job_title_id, 3 		university_seq, 19   	department_seq, '' 					department_name, '' 					note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT  39 seq, 2 affiliation_id, '박성욱' 	"name", '' 							phone, '010-5878-1654' 	mobile, '411050@scnu.ac.kr' 		email, 19 job_title_id, 3 		university_seq, 20   	department_seq, '' 					department_name, '' 					note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT  40 seq, 2 affiliation_id, '이창욱' 	"name", '061-750-3540' 				phone, '' 				mobile, 'cuteoops@scnu.ac.kr' 		email, 19 job_title_id, 3 		university_seq, 21   	department_seq, '' 					department_name, '' 					note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT  41 seq, 2 affiliation_id, '권용철' 	"name", '061-750-3580' 				phone, '' 				mobile, 'dnfl4568@scnu.ac.kr' 		email, 19 job_title_id, 3 		university_seq, 22   	department_seq, '' 					department_name, '' 					note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT  42 seq, 2 affiliation_id, '' 		"name", '061-750-3290' 				phone, '' 				mobile, '' 							email, 3  job_title_id, 3 		university_seq, 25   	department_seq, '' 					department_name, '' 					note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT  43 seq, 2 affiliation_id, '장미' 	"name", '061-750-3230' 				phone, '' 				mobile, 'jangmi@scuu.ac.kr' 		email, 19 job_title_id, 3 		university_seq, 24   	department_seq, '' 					department_name, '' 					note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT  44 seq, 2 affiliation_id, '' 		"name", '061-750-3260' 				phone, '' 				mobile, '' 							email, 3  job_title_id, 3		university_seq, null    department_seq, '산업기계공학과' 		department_name, '' 					note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT  45 seq, 2 affiliation_id, '' 		"name", '061-750-3270' 				phone, '' 				mobile, '' 							email, 3  job_title_id, 3 		university_seq, 26   	department_seq, '' 					department_name, '' 					note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT  46 seq, 2 affiliation_id, '' 		"name", '' 							phone, '010-7374-1913' 	mobile, '' 							email, 19 job_title_id, 3 		university_seq, 27   	department_seq, '' 					department_name, '' 					note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT  47 seq, 2 affiliation_id, '황자옥' 	"name", '062-940-3910' 				phone, '010-2654-2577' 	mobile, '2004044@honam.ac.kr' 		email, 19 job_title_id, 5 		university_seq, 38   	department_seq, '' 					department_name, '' 					note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT  48 seq, 2 affiliation_id, '' 		"name", '062-940-5078' 				phone, '' 				mobile, '' 							email, 3  job_title_id, 5 		university_seq, 39   	department_seq, '' 					department_name, '' 					note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT  49 seq, 2 affiliation_id, '' 		"name", '062-940-5077' 				phone, '' 				mobile, '' 							email, 3  job_title_id, 5 		university_seq, 40   	department_seq, '' 					department_name, '' 					note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT  50 seq, 2 affiliation_id, '' 		"name", '062-940-5077' 				phone, '' 				mobile, '' 							email, 3  job_title_id, 5 		university_seq, 41   	department_seq, '' 					department_name, '' 					note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT  51 seq, 2 affiliation_id, '' 		"name", '062-940-5442' 				phone, '' 				mobile, '' 							email, 19 job_title_id, 5 		university_seq, 42   	department_seq, '' 					department_name, '' 					note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT  52 seq, 2 affiliation_id, '양지우'  "name", '062-940-5088' 				phone, '010-2580-1301' 	mobile, '2019288@honam.ac.kr' 		email, 19 job_title_id, 5 		university_seq, 43   	department_seq, '' 					department_name, '' 					note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT  53 seq, 2 affiliation_id, '임세연'  "name", '062-940-5080' 				phone, '' 				mobile, '2017055@honam.ac.kr' 		email, 19 job_title_id, 5 		university_seq, 44   	department_seq, '' 					department_name, '' 					note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT  54 seq, 2 affiliation_id, '박혜연'  "name", '' 							phone, '010-8000-3693' 	mobile, '2019592@honam.ac.kr' 		email, 12 job_title_id, 5 		university_seq, null   	department_seq, '취창업지원단' 			department_name, '' 					note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--사업추진 위원회(3)
UNION ALL SELECT  55 seq, 3 affiliation_id, '주정민'  "name", '062-530-1009' 				phone, '010-9113-9234' 	mobile, 'cmjoo@jnu.ac.kr' 			email, 8  job_title_id, 4 		university_seq, null    department_seq, '기획조정처' 			department_name, '' 					note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT  56 seq, 3 affiliation_id, '홍기학'  "name", '061-330-3010' 				phone, '010-4026-5751' 	mobile, 'hcsong@mokpo.ac.kr' 		email, 10 job_title_id, 1 	 	university_seq, null    department_seq, '기획협력처' 			department_name, '' 					note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT  57 seq, 3 affiliation_id, '송하철'  "name", '061-450-2007' 				phone, '010-9889-2767' 	mobile, 'hcsong@mokpo.ac.kr' 		email, 9  job_title_id, 2 	 	university_seq, null    department_seq, '기획처' 				department_name, '' 					note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT  58 seq, 3 affiliation_id, '강형일'  "name", '061-750-3008' 				phone, '010-8960-9172' 	mobile, 'kahng@scnu.ac.kr' 			email, 9  job_title_id, 3 	 	university_seq, null    department_seq, '기획처' 				department_name, '' 					note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT  59 seq, 3 affiliation_id, '윤천균' 	"name", '062-940-5800' 				phone, '010-2602-2322' 	mobile, 'chqyoun@honam.ac.kr' 		email, 9  job_title_id, 5 	 	university_seq, null    department_seq, '기획처' 				department_name, '' 					note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT  60 seq, 3 affiliation_id, '김준영' 	"name", '' 							phone, '' 				mobile, '' 							email, 7  job_title_id, null 	university_seq, null    department_seq, '광주 자치행정국' 		department_name, '' 					note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT  61 seq, 3 affiliation_id, '안상현' 	"name", '' 							phone, '' 				mobile, '' 							email, 7  job_title_id, null 	university_seq, null    department_seq, '전남 경제에너지국' 		department_name, '' 					note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT  62 seq, 3 affiliation_id, '이재철' 	"name", '' 							phone, '' 				mobile, '' 							email, 6  job_title_id, null 	university_seq, null    department_seq, '한전KPS' 			department_name, '' 					note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT  63 seq, 3 affiliation_id, '안병희' 	"name", '' 							phone, '' 				mobile, '' 							email, 18 job_title_id, null 	university_seq, null    department_seq, '한국농수산식품유통공사'	department_name, '' 					note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT  64 seq, 3 affiliation_id, '전완표' 	"name", '' 							phone, '' 				mobile, '' 							email, 1  job_title_id, null 	university_seq, null    department_seq, '한국전파통신진흥원' 		department_name, '' 					note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT  65 seq, 3 affiliation_id, '양일신' 	"name", '' 							phone, '' 				mobile, '' 							email, 13 job_title_id, null 	university_seq, null    department_seq, '㈜에너지와공조' 		department_name, '' 					note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT  66 seq, 3 affiliation_id, '강대권' 	"name", '' 							phone, '' 				mobile, '' 							email, 14 job_title_id, null 	university_seq, null    department_seq, '한전KDN' 			department_name, '' 					note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT  67 seq, 3 affiliation_id, '김병삼' 	"name", '' 							phone, '' 				mobile, '' 							email, 17 job_title_id, null 	university_seq, null    department_seq, '에너지밸리기업개발원' 	department_name, '' 					note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
--자체평가 위원회(4)
UNION ALL SELECT  68 seq, 4 affiliation_id, '조성준' 	"name", '062-530-1011' 				phone, '010-3464-3528' 	mobile, 'sjcho@jnu.ac.kr' 			email, 15 job_title_id, 4 	 	university_seq, null    department_seq, '기획조정처' 			department_name, '' 					note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT  69 seq, 4 affiliation_id, '김희영' 	"name", '062-530-1120' 				phone, '010-4611-0695' 	mobile, 'yeong21@jnu.ac.kr' 		email, 4  job_title_id, 4 	 	university_seq, null    department_seq, '기획조정처' 			department_name, '' 					note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT  70 seq, 4 affiliation_id, '안현순' 	"name", '061-330-3011' 				phone, '010-4103-3896' 	mobile, '' 							email, 15 job_title_id, 1 	 	university_seq, null    department_seq, '기획협력처' 			department_name, '' 					note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT  71 seq, 4 affiliation_id, '윤재응' 	"name", '061-330-3013' 				phone, '010-4376-2580' 	mobile, 'jeyoon@dsu.ac.kr' 			email, 4  job_title_id, 1 	 	university_seq, null    department_seq, '기획협력처' 			department_name, '' 					note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT  72 seq, 4 affiliation_id, '김동문' 	"name", '061-450-2940' 				phone, '010-9448-8396' 	mobile, 'bedulpo@gmail.com' 		email, 17 job_title_id, 2 	 	university_seq, null    department_seq, '인재개발원' 			department_name, '' 					note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT  73 seq, 4 affiliation_id, '김혁주' 	"name", '061-750-3014' 				phone, '010-5743-7973' 	mobile, 'agrihj@scnu.ac.kr' 		email, 15 job_title_id, 3 	 	university_seq, null    department_seq, '기획처' 				department_name, '' 					note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT  74 seq, 4 affiliation_id, '황선환' 	"name", '061-750-3180' 				phone, '010-9332-3019' 	mobile, 'hsh@scnu.ac.kr' 			email, 4  job_title_id, 3 	 	university_seq, null    department_seq, '기획처' 				department_name, '' 					note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT  75 seq, 4 affiliation_id, '최우성' 	"name", '062-940-5568' 				phone, '010-4624-6395' 	mobile, '' 							email, 5  job_title_id, 5 	 	university_seq, null    department_seq, '취창업지원센터' 		department_name, '' 					note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
UNION ALL SELECT  76 seq, 4 affiliation_id, '박창우' 	"name", '062-940-5893' 				phone, '010-5196-3271' 	mobile, '' 							email, 2  job_title_id, 5 	 	university_seq, null 	department_seq, '기획조정과' 			department_name, '' 					note, 1 use_class, Now() inserted, 2 inserted_id, '127.0.0.1' inserted_ip
) X
WHERE seq <> 0
AND NOT EXISTS (SELECT * FROM public.setting WHERE classification='DB' AND key ='setting' AND attribute1='true');

SELECT pg_catalog.setval('public.staffcontact_seq', 77, false)
WHERE NOT EXISTS (SELECT * FROM public.setting WHERE classification='DB' AND key ='setting' AND attribute1='true');

----학과 null 처리
--UPDATE staffcontact SET department_seq = null WHERE department_seq =0 
--AND NOT EXISTS (SELECT * FROM public.setting WHERE classification='DB' AND key ='setting' AND attribute1='true');

--메일계정
INSERT INTO public.account(seq, service, server, port, id, password) 
SELECT 1, 'standalone', null, 25, 'postmaster@imrbiz.co.kr', 'imr8922'
WHERE NOT EXISTS (SELECT * FROM public.setting WHERE classification='DB' AND key ='setting' AND attribute1='true');
INSERT INTO public.account(seq, service, server, port, id, password, limits, usage) 
SELECT 2, 'gmail', null, 465, '', '', 100, 0
WHERE NOT EXISTS (SELECT * FROM public.setting WHERE classification='DB' AND key ='setting' AND attribute1='true');

SELECT pg_catalog.setval('public.account_seq', 3, false)
WHERE NOT EXISTS (SELECT * FROM public.setting WHERE classification='DB' AND key ='setting' AND attribute1='true');

--시스템 정보
INSERT INTO public.system(seq, id, name, name_en, business_name, business_name_en, business_manager_name, business_manager_name_en, 
						  business_manager_image,
						  business_team_sign_image, 
						  phone, fax, email, zip_code, address, business_start_date, business_end_date, key, super_key, description,
						  note, use_class, inserted, inserted_id, inserted_ip, updated, updated_id, updated_ip)
SELECT 1, '', '전남대학교 광주·전남권 지역선도 대학육성사업단', '', '지역선도대학 육성사업','',  '조성용','', 
      'data:image/png;base64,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',
      'data:image/png;base64,iVBORw0KGgoAAAANSUhEUgAAAFwAAABcCAYAAADj79JYAAAAGXRFWHRTb2Z0d2FyZQBBZG9iZSBJbWFnZVJlYWR5ccllPAAAA2ZpVFh0WE1MOmNvbS5hZG9iZS54bXAAAAAAADw/eHBhY2tldCBiZWdpbj0i77u/IiBpZD0iVzVNME1wQ2VoaUh6cmVTek5UY3prYzlkIj8+IDx4OnhtcG1ldGEgeG1sbnM6eD0iYWRvYmU6bnM6bWV0YS8iIHg6eG1wdGs9IkFkb2JlIFhNUCBDb3JlIDUuMy1jMDExIDY2LjE0NTY2MSwgMjAxMi8wMi8wNi0xNDo1NjoyNyAgICAgICAgIj4gPHJkZjpSREYgeG1sbnM6cmRmPSJodHRwOi8vd3d3LnczLm9yZy8xOTk5LzAyLzIyLXJkZi1zeW50YXgtbnMjIj4gPHJkZjpEZXNjcmlwdGlvbiByZGY6YWJvdXQ9IiIgeG1sbnM6eG1wTU09Imh0dHA6Ly9ucy5hZG9iZS5jb20veGFwLzEuMC9tbS8iIHhtbG5zOnN0UmVmPSJodHRwOi8vbnMuYWRvYmUuY29tL3hhcC8xLjAvc1R5cGUvUmVzb3VyY2VSZWYjIiB4bWxuczp4bXA9Imh0dHA6Ly9ucy5hZG9iZS5jb20veGFwLzEuMC8iIHhtcE1NOk9yaWdpbmFsRG9jdW1lbnRJRD0ieG1wLmRpZDpCNDczNUE5NUMyQUFFQTExQTg0REExMTY1NDI3NUFGOCIgeG1wTU06RG9jdW1lbnRJRD0ieG1wLmRpZDpFNTE0ODM0OUFBRTYxMUVBQTE3QkU1NzRGQzIzQzI3MCIgeG1wTU06SW5zdGFuY2VJRD0ieG1wLmlpZDpFNTE0ODM0OEFBRTYxMUVBQTE3QkU1NzRGQzIzQzI3MCIgeG1wOkNyZWF0b3JUb29sPSJBZG9iZSBQaG90b3Nob3AgQ1M2IChXaW5kb3dzKSI+IDx4bXBNTTpEZXJpdmVkRnJvbSBzdFJlZjppbnN0YW5jZUlEPSJ4bXAuaWlkOjFENUYyMEI4REFBQUVBMTFBODREQTExNjU0Mjc1QUY4IiBzdFJlZjpkb2N1bWVudElEPSJ4bXAuZGlkOkI0NzM1QTk1QzJBQUVBMTFBODREQTExNjU0Mjc1QUY4Ii8+IDwvcmRmOkRlc2NyaXB0aW9uPiA8L3JkZjpSREY+IDwveDp4bXBtZXRhPiA8P3hwYWNrZXQgZW5kPSJyIj8+LBuaMwAARGtJREFUeNrsvWeUJNd1JviFTW/Ku672HuiGawCEI0CAhCFAACQIgCAoWmlJSiRXqxlpj8SzO5qZc1Yj7Y4MVxJBSfQECUfYhiW860Z77011V5fPqkqf4TLe3vsiK011g8Ro+G8ZOIUuExnx4r1rvu/e+24oI7gAfKR/8F++5o1lvlWdzC4TrmdCA/yKDbg+FPq7PZWDX7SgmAYiA11wJ2bpb1X4VR9esQx4HkDf67EotHQUHv0HIQCrCiWkw9cUmJ0paKEQ8pv3QvcU6Iv7obXF4c0UoNC1jPY4bMuCStdQIjqqtotwPAZndAbV6QK8fBbRNUvgZovI7d4HTTMQ0nQUi7PQFB0iHAEGeqCPjEN3HRorjSMRQXTZQujhEFB2AFWFc3qMrm3ReDrhZ/MojQ0j0tYNrasdlXH6W7mEUGc3IssXwikUkDt6DGEjjPDyxaC5gT+SocmheaFrei7NiWFAGDo9fxWqaSK+Yims4QzsiQnHSKaPmxeu/IfqTx76Hs+zzv9LfvfbP7P2HrvfOzMDP1OAX7ZosqrwcjmawyoNNgprehKGEUJ4oBeF7XvhTWXg0aD1aAyhSIzvT8+iwLfK8KZ9urdLD0ULJnwafCc8mnvQxCkhk65fpgXQYU1N0WdpZUMavGwWqu9C1TUIz6cHM4AKXaPowD05CjVkwFcFnNkshOMhNTAI33FQmRpHlMbl0ATHu3oRumg5HJpk1RFQNBOuQf+aOrR4FMXMLKILe0hwolDdEI1FgxqnBVm4EIiaUFP0eytJCx5BZM0iqOEwNKtCzxiGoHGHetIkaDNwqiWYZgSarsAmYatYHnouvADO8Diqrk1zlYFQHcR62s1qsbJm5tkXHohde+01+htvfE77rz/616+6h0//hXVinC6gS0mwhseg0QyqNEvjk6ehqLQo/YNywquFPMr5GZiGiUhHJ0LdHajS4uhtaZiDPSRlJk2WK798HlBIQTiRhEkPr9K1je420pA+mlyStGIBdr6E+MI+uNOzKJw8DpRowcpFVHNFoFCUi24Xs4hfvApqIgrnzCQtio4QTZzekYSTI+0gqRKkQYqpQKN7aLT4vqbCowkNdbVBiYWhkNYp0ZCcEHtmFuFkAuWxMTjCQWhZPymoC607jfBgL12fhIKk1c5koesGXU/Az5PwzZKW0cIKEiK3yhoMkm4TZiwGNRKGQwIRTqdRPnOGzs1CI21yVReOXQFm8+vj3/zchF4dn/5fK7tPkjSoUFIxeJYDh+RemCrMUAwxux2xvn4pCfaJaZRJogyaQCPZTlJVkSrp2zRojSaTJMmZceDP0u9ILT3Flzf17QwUhf7e2UXSX4JFKk+/JcnvgFOxkHtnFyrTZAboIZ1sAQ7IVNHndE2jz9GZpGVTb7xHEu1Ctz24NOH5k0N0bdIGWiDLKcFn8zWbgUkmgc2LSwoV6xqAmqlA7U2RqQvDn6QFPnqKTGUes+4waa+HOGmKO0aLfeQIwiR0xpJBlO0SUoN9EJNZ5I+eoAkryzFoJABgjRcqmbqE1FY2UaZBpjCTQ3TdEpJyMjdlG16phDxphyjmSYNJm9IJVHYd/ZYy8Yd/ZVVPTYUE2WuVJCByyerdfjx2d+VP/+Yofnf8u4/wf/7WCjE58+iJH/7kglAojM6+5dAuW2OrpdGpUGhBJzkKm1Z6hhxZ7+8m+7dwWP/pO0dFKnE3Ww4+XNImLR4KqeG2pLRNBnlahRQ996X/47cy2f1i1//vJ935v7571KwK6Q9tpwLXsslMkvdXZsoQCXI2qQj7gcZx+ZXC7EhIiOeNk6N0CIXQh91cVkInc3aKESP8DZeK+IblKD/wC6V03irRdul5/GvF/PjNwj85CS9G8O2CRbC//4hyroFF/vj3xOQ7e8hZjyIVaYN58og8z7j3DmFt3Q87N4OyVYRBDkwnW22zTWWnxZJUJfhHvyOXTEhWgdGzAImJjPy8tWih8MlHKAzhvKp0hq5nSTushmOITE7I89RbrhfFQ8ehpzugDbRD2/iy/L1+z8eFs/ck+Z0pQmQ2gQoTBpmHmdIsUqEEcnYB6fY+ZGfG5Fj6br4e7sMbW56RcBDCJiG5WBoGAQrdH5mFe5o8f0ccTr4Mo/nk/hRhTR2qrcCZGCfP7CO5fh38KMGsSoKc1JQ8r3LkMKKr+uX3+cMHkeztwczLW8TUSy8imuyBuWABsi9sRvvX7hMVWpT5E17cfBgJW0M0mgIIvsmH/dwdIrPxVaSWrkB8UR8tLqERQh8K4WC9nJMoyHMIswtXIolYOBE83vIFwMTbgR29cDUtEuHzkgMvk4dOjr+SmYFXKcJMtQGTEwh94VNi8iePItmzCJHLF0GQcNi1cY2/+DoMAhGhRDviS1aSQMbIAZroo2v6ZCLChEoYbibaLwOTleGfP4XkHdcL86lXG8+osWMlFEKQuTpTJP6RIQ+fzyPa0Y781FDLhPc8/ldK5eiwKP/X70M3QxARkqMlnUj93bcQW7tQGVUuDE6km4qwJr9liOjTzCiHJ1H2bLR99FL4jzyjKAsWCZTc+rX1L94pqsMzcEenoSSJlGzeomhN9/YODMOmiQlduBj2Dx5X9Ka/hc6pwNngn1NDwTm/f48oHxsFXn+7/vCsE0btCzgp/2//+HGF+IMwb7sM1r89Xj9Xv/8TwnjudaQuuxSh82kM3/0Fr/dZR7V5vv6Xe8TEwxvR2XwCaxNzC4aWJeItNi2ASbPvOTaxJaPlYhP3fFvknn8TDsEuhWyNTudVjh6F88OH0fOhq9j6yAGGly0ixpgKHoAmXJCKq0sIW5MEqGSq5EBpuHxjaSruv11Ymw4jsmElnKEz8PYfg3nvx4VBTNT6p0AD9DUDEPt2IPPErxA7/zxpGqrFIlxaBE0hlkqQUCXIyJJuEzb2aezRtWugvbdNft4jrZ3esgU9H75auLRajM090mCNJFSjhc9PjiIxPqZon/ioqGx8FpXXdyDy6TuEtoDG8Pc/oUVQSTs7gLc2KfZbmz6QzdbF2RZT0IQrpIFGe1qyat0k6q4TUywVsgglU60y86t3kVq5GhpJdZWIgUrkghgMPaiOyo7jmJNIjym+E0hvmCaCmaqXICLAzNEKFLRaIBY7PCG/L7+5nTDrKjgPPqXEbr9enHrueUw/PoI4XbHt4x8R/nOvKd6DzygDtAjl0xOk/u0oEx6uEuFQib7PEhFi0YhG46hEiewgCpdYZ3Ebma3FS0Vo6LTS8+LfK8ljI8IjdutmS2RJSag49ECmM2REkOpNILqkB6Mf/QYsEgw9lSD+QDh9IgPGFappSEI1dyjXXC1Ekez/zmBB1TtvFlPPPI+OqlKfZXdiComlS+ic/fXPGcx2PTJLNEcem0PBNJ4uHu3vBkHEVixJtstY1Qv7F88ojDqsl/cIkQyj/N9/guLQMcwtj0IPJK9DR8Ikekzsy58qIMQUtRq4YVUziO4HCugTw/RKwfnFoRFEiEj13n4bKrtPIPvmJiTnFvLh5xSzZgrM2hcf0bkBlrOINY3XvfhikduzE6k/+pwgc6dEv3U/Mg9upMXOycWS+khjMmIpdHz6JmT/5RHgI9fQgpEKbN+rmH/6JVF9+1BtjBXSiBnMmTIxNgmHWPbcGNxSgeg7XbPaMITV6Rxyhw6gu3lM5NTj5GwVQyPNpDtVSWIF2XBlGpL4NB8G2fW540TfTSLSMwgRjWBm/06EO+myIyPybyZR4iqxTT5i6Xao6Rg9ZJmeT5HeXapbVwfccCAMHCIQWjBQhxiZRabK+vEvldifflGUDu6p39O8/SZRGh6DGUmSWpKjqpIWTRFz66QlefcdJZjkdSI/lUHH8JgSX7MYuZ3bSFLL8vOjj/0KUS2M8KJeWmwan0Z2lNhiYSaDqY1vIiH9TwieX5VhJZcca2bvrsAGk0QWctMIz00csU/RZLG9UgUOTSLcZu/voTrPqjRLeIX8kso31GNx8vYKYuzhmw+ym96Z2WBiCBFEPkJwb9NbSnu+qERHRuqXzhJK8fKlQDJIw7RYBEZfG0k4LWYhkGRjxUK4RvARQdhfr6ERZmHqnHEikmDqwaLrf/BpMbxxI0pEuZEr0XSoUkA5yueVKw0QMJWDOzsTTIJlEcWvylBD9Ct3i+L4GaRuuhLq0cOKceKkYhwdUkLjGTJVnyRElqvZXRURUdNCR0jJlb8ns2k5dsMWk3b6ogGadTI3ZrUFRJMf0ZDsG2z9nfCgEoT1dYKzdE893NsGxeHBErZtReFQmnBDvH+hDM+e66hapH6nMlL9yGVKjxxuT8GkQaskyVUZ3p1BrLtbmgcO8mhWcC2d7HBIZzkix0wPoNRMoj2TI3jmo6dkKYI0yqnjWkYiTQ+kK4gm0iRd5B/IgglydoK1lgZj0rUqI6NnjZefg8c4J1RhKHOzQwtQe3bSOpXhXA2a6JFIEIKeG0ecBEVla9+YM3osiFxuvtck3kACMkyms6cfaiiZ4JklImOhsne45VyPYJ154aKAnFyxFs6JMegfu04YV14llKs+JMxv3CfvllyxEmMHdyPTlhDOzIycOD+TQ5mkDclAklmK829ugdMzIIonT0KJB5LsM9ScQ0fsfOeesOIgbJi/ERlwUMiMx4NnIxTk00QxMqh871Elsmgxht/ZBHegX2DJMqFsuFio560X2RffQLI/eC7XtVGpz6oKrzb3VZ7cGi2X9wmFoMYaHsPZeqjFqQZWoELEptWmFEncSL4RicRRykxB9aeLQfA/QlI2k219mgXtNHH5QOL+9WElctlyicWz+/ZhePM7qJwMUIexdbcyeOfNUFJxYn40ySEViZsvUtpXnE9wKHCtxuYdirlsGYRSRfdlH4J4/KU5gw6jpkk+scFqDe2wbawK9TdPODtoKzAx1Uop0DA3sLWJEyPKwNXXwRwYJL+SJiRCpnOwEx2fugXmscNK4LRPwVYCKWUW7dVBh0Dz3VUzJMWmLrh0J1NvnXBz7WJUQ3rr+JpiKaGeTuiFPcfoMlVEVyyqI4e62rz+jmI3/Vz6bz+Qo4nJL5qkZ19t/PHhF5T+r98rZp99ByrhTSZFNETFOny4fkpi9UJ4xNbYbGhfuEsI0oSpl98myQnXH5ghGuuEyNnkA3S0eqWzD9VRUcyMQizvFcVNW1ElKVU0XSq6dsM1Qqu4EOkIOV16cNIAhrY+4Xl87BphHTgGb3QESWaD0tYRa2U0U/MpRpOFLYwOw2jrqKMWtudqqwUG3ys/NU5z05h0GUtRg1hKPDlIKKVEEq4FJoWD883ro91+i9BX9MD+7z9SfmM48uv3CeuNfYh298H+x4C8+OvWifIkmSHPl9I3+8iTEIznabAKYWEPrP4O2rrOr0k1OZiaTfRys/Lc33S4VTKFdA2HJo7lWpBEqdXA9I689RbCdG81FJGTw1moCnEDTv2FyT6bnBojO+zVbDhLbZjtMn3eOjIiU2Zzk1/OzaAt1dGYG7Lp7kyrgObIZLb3LKqjt/mxlNyRk7TmhME18urV4XGUp8ZaaHN533GkBtuCB1u1ViiEn0uFDCqVMkkKPRiRHJPwtSY0FH6ykeBbHMnbroK9bSv0e24TI798CuneBYhduIKQhYW4FqS0FEOX2RdWUw4OVcvlGjmqyKQAq27iwuWwx86g4LnCJBjpkU3lJACbHKOtC7HMpJwlJUxj8Bnx+Siz9mq8iMFCDdx9h8zW8L043+rbxEptS65GuJOTEiFUDg1j7I035XRLHzBnUmiR9CQ549kAtXDET2vi9mzP/exM/ef8oj6RPDWmIJufJ/aNWEo0TuhMMVRYuSIE0fd01wB98nhDHRZ0Q0tEArKxdIFUOW8kSjaf1D0aRTQcgzM+BY2wd3jdElg//6Vi/+ixmtNzydNr5GwvgPfYCwpq/rw6T0KZ5ns7jwRqSrZXrUEt9+Fnle6v3SOc46Pwc2VSTcjsirAc6DQu//mXg88QMwwRRm+7+GKUclkUjh8Lkt98L2Ky8+83Z4Wd2lf4m/eLxHbiG9Y0DHaMUqJpDDu2KOnmeSMhqZJpmPt8duQ0WQPyGFcT2To1jGhHH6GnsbNVsDmWQhqmu0Q8bJcwdqqNCIBoCV4VTg8jtGYgmIDnAycXrn3NBW6kwg0Pwdq7o/XBCg5NEklVtvTrbQL5Dc5b8nU01oAmKGo/EIRzm+0Zf+/vrd3j1htFiaSz55Yb4T7+spL+/G3CPXICquvLsUX+5POisncIWqkKpZN8RypK2kGOM0yOljTCJ6Eok+lou/4KOI9slFl9XZx7mIJsklvM1ednATHVoV8+g/L2rfRHBenhqXOa3eZYSnlyiia8WCJ1VBCOEpszoi0nJ1YvQ2X/GUS/8GlRJSkThGh8LhPghCtJA6soJGWuSlXmEIHZ0wXnsWcUP6xJplnatgvJj35YqO1J6Sy5ZIKz7rwQqlVF7o2ttNCeNGVKiOg/Obw5vBv5g3uFOzxNjm0K9viINEGh/gHCwMRkx7MovbYJHevWy8mWwpS1pOlh5xghyc3+4iXMjrMkkjqTbDqkcUY8LTPwBpkEQdodvmAFT3YQ8MoXYJNPSNBojM/fKSpbD8i4f6E4DadMf8tl4C9bLNKrl8MlCG0SBPSVwFz412wQkaWD0oc4P3hUORfTDMcSxDvSHeScyIbTzc1wCM0hSOWFV5XIV+8V9okpYDKP8sSYDMAbxEx9Yn9cJsGT75I5IsMuTU6ZpDpGWN174WUlMrBQ+Pks7O0HgkgkLVIk3ibDweXsBBSaHIckIH7RhcAWkpQEsV4mMXaGTM0dYvrRX0kbXCXjWSVOwD7Ep0kB+410G9ruuQnWjx6rP5zC0FkxSZIT8GaKktmlOnqJ+cZBU4xYVxpaf6eEn5xs0boSsL7z8/rn/TJjck8GgJ2j45g9tFcmNtjsmjSRuidQOnkMZfoKqWxQ6D8mSMQkZ995B/l3afJTaTSbIo7VM2qyRsYktldOb/iyCPd3yJBqYe8xRIZO/kZE8rvjgx+VzjYRHhyEN50nzeZkCZEBhbw1VzG1Qv3fHb+NQw0noKZSMLwgDKA7E9MyIBTu6yYM3QMMNVCKuOoqYdKJ1gx58FiSWKYGvb9dZverQ2dgqAaKVh6Jj30I1V88LTVDu/tWkdtzkEiLIW24fujQWRqjXXO1dE1VMktOKY9Qd7f05NW33m451/jULaIyPg393S2Bjb38QyK3bQs6qg3+7PX2ifzUGYQkulGRNchecxkYmQCXzRGZvDghiMT0jPxMrr9bpG+4HOKnzyj2ZReIsR3bsNgLomrqfbeJ3MvvoEpAQneqsu7FYyxDeJyjgB6ZD66TEVUu//Olb2BOwTEXVyFyw9CVPtPnafXxiSTBR9uTlV2MdNQwQTqOf6gxA57utc4M/c6ZmoJL5EhYFspHj6K0dT/M/jSU7nZ4poZwdy/Z3QA6qvd/Qow/8SxM8v6hrg7Yxw5htivd4ve91WuFNzSK6kweOtl0kxxndvcuTO/cCVx2ecu57rFRZHY3sv+qy/WLDe7rX3GJmJw8BYtYZGTZSsTWrUOiowORzg5E0ylEkglE6PmM3kaEukTYHuMBtrYIRyue00i4kAMvT49zjAFGqp2eoZ8wfIyYcxpqMimrzUI0oTotphaKEvlJElAgB048IZTugkG4Pd7eM4+ZEfafnCD3ZkFn7K9HTFmg6J6ZJofUCuGUl16vQ0ExehptX7lHFImoOI89qzQbH/tAEMOe3X8MKj1A6pqLUHnwaSU9uERM5Ccb17viClHeS6ilWFHmcox8pGpSP0uT2377jcJ7OoCgHDNX1Madqk5ZVmXNZSU5w2LOsUsyjeHPfxJi015kJ04gUXEkEgldezkW/5+/X8+/miSRYjaIvQgZQ2mssUaU3yEH2WORBlmcjJlC/P1shT2H5OdYoo1A7Mqt9SkENFIrVsPoayeSZkKvHD9J+JIIw8GKfJTmcEzkK4RQ3j5IyI+8K0Exe9cJIkYFuMtXEessoxozSaqWw3vyRTlBbSsXI3/wqIwLywmKEassNnC1deIkkucTjd+89ewQL5mTxIUXCvfomTruFoR8hO81Bf1nYehmfaU0krow+R6HVD67ayvc3dtlmRuX2BU4/0qWQiHNCW/dV8+/2vSUFbskJyemx2l6GguqkknQ/d+uDXcJNofXL4E/UyCSOMN1KTHouWlElyyAo9OYRsYbKvbqTjoxg+Ta80gMw9B60zC4KnaKTEytNK6y9wRCJJU+S6VdZRxEQL+WzbFKsiakbgIcGz6p//u5Zn1JL6pcm1ePx0PCskbkTZF2dU4qPRqLQYQtff4aVEczsoATRDAYXgqrgvw+WoDZHPKbttUlVXqWWraJYaTaRKu0vkUInziIkq4In8yHobKGESTluktOELOf8HxYpMUcRiYAigpzCPJlHcvXwzu062yExwWdE7PwJrI01jjZ/WhYxg8MgoZurtAaDyfb3fbhy+E887yCc8TteCr19RcJZzjI/ankTEJmECsJtKssHUvdCUZisiL3/Y7qEy8ouOsmgW21CSb7qTWdblnloICylolRiehEF66A9/ompcveKirvHMT0Q29B9ERhvvIW4rZC86NIHFwPV/AUewHh1+jZtaYFNY8fUSK33iTEWA5eIU+kJ4fs9Ch0i6Q01YlQe5sMWXAxEg/M1EJIROh5aWIKZ06SineKyGymZdJTMTKYRUcumDdbpPngMt4JgoQzZZKGYiuakA/dMDLmH31GVF7dh+LhfTJQpdHACwd2o/fu2+Hu3AY1EYaumrJkTn6eWJaiNJbJJZapER59X6B/zVVCTJfrf9eX96F6cDcK8YjQuSBpmqQkkpaGQQqEz6w30KD8n/w9pn+6EW6F8K5JqIEe0KBxRLoXIPWRK+A+9GwtBUgEpuaBVNJartJtZnvVZwPWqta+2q65VOQ3b0M01QNx/LDSHI8RTf+yiXI7+4S36jyhH97fVAsjZHmHX7SRJ4esioiBcFuXLHYPLR+YZ38klwom75O3iMzjb5AnTqF9w4cQWb0aoWWr0Hndh+H+4smAWhcsDrjWEwCCyy70hnQZg30ojw8j8qW7zynm/pkMwl1tDQ17+Bml+5M3I7R4EHmvjKJwZB14vSCIVFmUag6QBMYr5RBOxEgAbkGi7CjJsqtEJ2YUmuwGTKPJro4FQabykSMSddRN1k03CO22G1vGpr+1XeHKq+J0a6pu/nkywLdiKSpjp1p+l89PozxyWoYrmFzqglREpYFz5sWtzoOFCmFRklr+LcdN9Daixe+90xg8/+9Ak7mic22rACMfaIqghzfLbD0Du6y/uUkRa84TYw8+CT2VFgwpOfFRmJ6W9Dl13jJUvtcohePSjOzGrfAzP4U2NYwqQVOtaYK8QhZqpCo1gqWVNxRUyW/4Jev9M0ThCGzyWcUoQZTMlFy0ORG3N+2CZprQ5pthMh22b7em0zbvhR1PiWgx15DmyQw8p9JyXog3Mfg0d13tiJEJUz0OzTK+LXuY3bq79UYlUu+azTV620nfXIT/t8+/rxH2CC0UCQFwhVMwUJ0cT2sayji4X+m68ybEunqhcAkFPXd87SAiitky2XwMXfMHYujeP8TMe9tpHERoFLbADZvL6bBKDcVYD/xCSZy/DhbBtbGnX0AxERbldFKUOjuEuOqK+ph7b/sYNMLonF3iBLerN64nyzf8sx+P60nikfS8KKCQ1V8t+UvSAsuz5yXiCVYTmtJTMeIs7USoyJtHuIwtHka6vRcYnWyCSSQ9brD6zg8eUYxVa4V7Zub9MRCjFIJBolptyjkamP8I7iMbZZifh+ucPvm+l4sovEHg8sbnzpwhEtbAudHFnGMlCZ2oxaG371T6PnWrsI+dgj2VQZWQlENmRp+aridWnEeeVTq++Vnhb3wVRTIteqNwSiY4hHL2hAveVtIWhz822pTTJLbZ1UU2ozEf7lnRfsiCU7tCmnfyJDndbuixgW6CYhMS9qHYCvOrne3ww41VjF2/nuBX7v3jBoRSOJXFsFACX3KSXGhUdzJXXCkc3irSQSu9uEtKmEIkpDR0WtaSCDsoPWZUwXuqkhz2JTNUl8BrriCcPtRYzJ1blfkO2H38JekSI82/PHKkNaD0//5cMdetFFXvDKJk9riCS2qJZ0ElKTfmSzgnPhKtoWvWK64Yaz5YC6xSK9ILcSUal1ETq65WCLWZHSlM7z2IkLcIWmeiJTyrEjVmdlS3W999SNE/c7uwunuEvrAPsUtWwP5eI/bLNlyjyVLCgVRz+YPf9Hm3UJQ31WYUVGfzcpufGqUBEdJwioReiLRIKk7Y2i3nMbV1G5mAj4pqrV6ba1B8Q/+NZCP6tfuES4jLnS5I7F+lL5ZkjWApj8s+dRrFg4cQVgg/X3kZ3GdfCsZPk6KFImfbfRIg3v/ULPuc01SIhDX/zuzoIE4zKXOzdaElvxgJJRCixSnPZDlJ7cEkNKEnoygOjbckkaePHyX7urx1ZR96WlEGF4rRbZsR3r8PkWRKpK66lFNeCicQJB2PRmrFNPTlNNTM3LdH1goil0Wz422uGwTX7I2ckuMI9XYJ59CphhOjB1SbShOqK1YJc8UCVJ97pb7o1SUrxeyPnpRBJk94cH1Hbn1kcKOoPEGKvF44mkLikgt5shslyrGErIs8S3NZcGZbJVeLRFGgcTbbBKkF0q43JtxhokiTLsg8c7GV7lu2LEVmNQ7Hk2jGKfGegSABO+9I3XUt7CeDIv3p4gyiRHD4NtbxM7A4h0f+QGbQedMsB4L+nbTYIuKV7G5AVd5q2Ey9q7wTYrI1aaudPFJP0plnZTKbno5QV/W1t1phqXpuFuzlc+Dc/nz04ovWOABrgSphcMNxxuJpWVJRymakBOpsAvzsLErbDgdMquloGz6jVH965uyJ+PufKmy9ov/xi8IvOxJ3l8TlYnLLe4jGUzDSsYCVpiIwwt0t0PGDHOYdt4jcu9vh5zMwL1gMZ08QMfRNrlrNNcqkmXKPjP+7F/Qs50gG1cnPtth//f7bRf6x5xHrv6AVFvJ5KUIu4w1HylogRKvTjQ4M0vxXoPV2QBRcrlnUZTxckVG3ebbwy/cKm7d4szpGQpLU8PlKOiJ3BouCLWsKizv2YjozLLdCd9xyDcp/HRQMqe0xcshWgznedpMokr9QCcXwBgB0tiF96fmy5KK45yTc0yOy2N7bcZBodwz9V66H89MnG7ifd0eXG2w4ecNlOPPwRiTaO0S0hxBD2UKZFkSxPSl9OtljTglWZSrQo3HHCGeHZbWwZkYQOm853Bca20Ni5y/DxMuvIXbllSK0fjFENoep19+GJQj/jxxD6trLhUF+zSVHr9FCJ4g3WEcPNTSO/ZLbKvU+3Zv3UXGixyHnrHOdh09IQutMojrPekz+7Ck4XF9Ig5RRr2gCiSUr4C9MwkzH5UbT0uETMNrbsfC8FdBW9sD5XlOOkQs5i5W6X3D2D9Hn2hBaE1SYap3BHiIuooxtWAll3TIyrjqs79YKiU61QkYhaw8bEuT926PK4BfvIhg4BndyGh455FBHDzRCGgrZU60rCZm/zxQI//r0nPRFJtQicmRw/SFpkaOpoq2W0Kg+85LS/fEbRW7XXtLK/QSJnWATFglBaTaD0jtMlEwZeIwNLoH15LOtICmeIOgSkQs/d8yeOY6OJbSwkzl4xRKUibv+XOQ2b0N81XJUeafXm+/9Lqf5WzwOx4RY1E8IkD2KRpLOpkJ2YTB1uV/zd1nN3+6R0EKEAtNBNYkeIqdPxCa+dhXZb3J80xNIz//ER64W3ukxWbSPiAmX6X1fFwTDPcK6jGnZTnHcV5aieY6MGELafPLt/V2I7dwbFPRc9iExc3S/rBnkvUWMi41uYl+EUZnjKCVb7r+0O6MI1TZHyc9df51gclacPA2TnHJ4ZLRFC9U7bxT+yXG4lVJQD8hbCi0LhdwMLJdMIgEDncMMQpc/85Y/Nk7dS1fDPDGvSoGet7LvUFAaR+dVKkVZMcXkpyq4+lCR1WE9XBfNZu7G64TaGYf4+UZF+9RNYvrF15Eu2fVrRmIpMHR1i5asxdG5PtCZyqEwOQxneroV5nyIJmjze+i+6DIog50cByQmWZXVS2xKRUcCgmGjEthrP1uUcEvltF2U7PcUOadwg6GJLZv/cwsOshxatNk6Hp+zzqHjTcxxcJlQDw0hdPFKpBeSY2RUVSuyjxDBGfrxozB+9RY6169HuLddOke/XCGFJRJFYsXFR26+SOMgB8qdL4gMcciiOHIaI6cPEzsMia5KsP1Mv/1jYvi5F6ATueq+aAO0RAKxTFbunFO41p1RhSxMJQEbCdCbe5CEYLAv8CkkgFalWE8BzuUArEIBhh6SlW0kjLr0/iHy6FVJKhrRLvvMCBSSbPfdd1qkwDonpGpNTDTHlP+nDpKu1J3XovjPPz3Lt+Rf2wG1UkHPXTfB/WXDgSnzYtX6PBRerVH/tsULRUk65gAIVvYdJk0jVppOyH1KjEi4RYhJzFFhssKFoiTY3Oaj8nc/Da5vqrJvi3zWZEgWCDXT9VA6TWN0IWgxmJ3qHGji/TYqmRaNi853N0BzaMUSzGx+F+XuThFr64Yg0+EwNSeWpUejwaMx7uSqKkOV3YFY7eTWvOXdsP/l8ZZJynW1/6fZ6XGke/vRsXYtysNjEBYRkFJZhlU5QSw3H9GDdZedv5ybMvfkhMTDXFhqP/Bw/ZqlDDFjXT9HiegHO7j+m+M59ZXgUjwyHXaxgNk330My3U+Tn5aRRc7k+24ZxfFTCHcO1BdRI/PJ1cOSMaeJnXDowWuMR4uStudKsMbGIbjUzctVgjq/qF4bfJPUvvam0nvztcI5copgoStFRU0QliUJ4DpC3gPEeUYOznClLP+O03TOqVEU9+0DFvSK+Jnx+gSlpmaUFHvr0Qyqo2++z45iBLvLmhLJpW27US7OkvT5aPvEjcJ7JqDj6csvwOhLr2L8+VeQXLxYqPRAGlFzjXusEPZV01EOSMu9pexf1JIlo59VGmNlbAR5MguG1khKG9IUKNDb0+j48HVwH3pG8ebxvsgFq0V27wEMfOUzwvr+I4rC5rOWNGemCSaPI428bHUqS/JIZlvWr8gNvQrCXeQqDQXWvHiBPF54QzHfx4SIJhVtkRwmTffeLE4//SJCq9YK4/CBRrzi1uvF5HvbJR6OGmRX40mapCiRFXIqEbK7V50P58dPNCKE5FRj15yPcKGEmeffwMzbm+v7OPHcm8rgPZ8Q5d3HiKQUZQ26yw0QePccP1wuHuzLISlzZmbhTY7BLmRRIm7B2pxasBDJDevgPfZiLYxoSefaMVpQaLIR+/pnBXcKkilDInn+TB65nbuks0dtj5Lmq0F7qFrCWEOr0BbpnunOLrkBSw/HiPjYjnQ0MopGTnN+rEy79zbhn54h1uLJ3WHm8j6Z51RoAO5MAaG1C1D+22CHhHLfJwRrjPbcy4r78AtKfLBXVEuFugvxLttAXvwVdC5fC2NJv2xYxuyPg16MLrj+rvDqdoRuvl6gxgC5tqR8dBh4Y5OSvPYKMb7lPTQHRauPPK+Efi1dbwiBUbPWaQ4OcESvNAouSmrEFIIdEdKcfvU+MfXwi4itWAGVTK578AQx1opsPpa8eTWsfwh8SpXMDzpqm61IAw0zMi8vrMj2TrztUtC5Op/kzuYQ6u9ApL0bGJtowK27bhWF9w7IvYwenRyOp+HyJPWmYLgCTPuN5Y2qJkYASraRIIiRra7ONuLnleMnZEBMHDqoOIcOnjsFtmKVyG/fW59UZ2ISZs8yqfV6NEJ21AXmhZG0T94sKrtOyL8xkODNTrwP33WsIGBEaENuQuaESiQMtSclS/bsH7S2E/G4ZVItEOFmSGNogqOXLEfpn3+m1AEAQWf3cBOdJ7Zs0rWklpNWRXp7gJNNDJlYujnQT9DZDnKabqlCq1SGKTpkLKQZbVR2H0fyojXwnng2MCt0M3HqcKANNe9v7dxePz+8tFe217C3bAkGnc1BcRpZe5X3LLpFJL72aeE88NhZqMO85zZReu4t6FyaNhVsQy/NjMGoLg6klbSgOQUW/ePfE6UnN2HmmRdlHaOZaIOIR5AbG4bGO/NIQHgfqEXOtTQ1JvutGGTn7WMu0fsiqbgu+u+4Cd7DAcIpVbIyVsRGPdSbRIi3+r13CObv3y20ZERuseEdyLwzzfrHoMw5Sppaeu+g9Ef2lpMQmUJLVYLZ1QOlMwlxHLIOUTdjURS4IVi+BLtcqO9uCFZ5kjR98QevFNUJ82YrrUHRpgmPf+hCTL/8Kk7/60OkeobgMgruP2KQGvNCFZ58ARoRm+glq4BjQWMiSzS2EvK/3A0ClQB3VXYNwTpzCimPcbRA7Kt3CEGIIvtUEHZN33olmbufKun/+AURfupdRK5cC/vHTylsAKJ/dL+YfeZNZF54o072iqU8eD+RvPY/Paikv3m/sPeegfXiVljFLCFUF3YlL1HZgi/fJawf/FLxHn1a0VasEHliQ/7WtxEdXNxSvcZaVhyZkKXKmhkn/0IDjISisjyB49ctEJgVzKtCfNCyLjIxs1t2182BuYTMxziZlPEg5yiee13p/71PCevAGVoYergYwyhN7hOt5ogAEXGJXrmaMW5dSBL9C0h1ao9A/5o0VlSCiCE3mIz2LoY4EyyOnycTQj5ELdqynZ9zKgPjc3cSyhqnxWIW3FQKSBMa/cZnhPPo6/SZ4HodS1YGTRCOna6l4h6U44j/2ZeEOZuHMz6N2DQhOmLRPNl1IHD0qNJ13x0i/9pmWKV8y4QbBDu53aCqJuAnTLIKxJwq3LqDJtboam9BHIm1RH2XdsP6gBOu0Ye98XH4H75McKjTOnQa6oIO+LV+BeYX7pQNGGLnL5b7a2T0z/ZkAwTh22wCYZ2egPElOo+MsTeZR5zgnFdDBEQLpVrW7T3b4w4D1Rp0yz7+Jqr5Wala3qyP/NiorPziffO27yDz6Gm0n3+BaL91A0p//X0GtYibLB5BeV/46NA5A3flv/lhSwHQOfPnv9iohD56tbC3tVY+mKZJGHxCboqNnDfICQhDemzn9KTcr9gczGemJUZziP3xF5iTgjcGV7lZARf68GZ/IjvuvzTlNGMhSWGt/cfIcUzDtguIr15Zv17mqVdQymVkGiud7iXcH5KU2fNd2RuQGywohzUZVWN0wpuRohevkpl6yR7Ldi1JW6vsItuo1TZQSZx/+9WoEq3n+hT+ABeVKrKwQoFPK82dRyff3oL4qcV1E5UrTbbEj8J/9FlRee8YAYAswukuQmIZ4gJl+Vw+mYdSYUqikagRgxgcQPiG9bJbUBCgpzFrrekQM5mUbJiT6+5EjhafJNx3bXhT03BJmppP5zrwwhNvyOCUFdKQXLYcMwf3ESssS2mshHQs+9ZnhV3bJ1M+NIrwoqUwDhDunp4hW3y5KB06UfcLyWxBSbJ74SrfyYmmer/Wqt1gdWpOMxYTel9brS5JBJumamczi5tr1SHt/b88dM4ayOYjSfbWrzXN4W5CTqmRXzW+/Ckx8vNnyHKFkN5wEYy+Dhh2j9zOKINzZJNSXIyqsfZlkd+5B5WfPIW2r39G2N99iObakLnUlszQdIaYaadskmNP0oRzxzY9lSY1J0maypFEN3BphWBT7GufEWKqhFiUCEV3Ar2XEkQjewbOhYZCsJs2JZX27EHipmuBAwdqpCWNiSP7Whzx/3C5Ly2c0pWUQJDj9VyUM+dUfOIGsJ0Pnrr7+A0EOXch0Xux1Apu+xq0TQouyFsMy+QcO1xNcZ/9FX7TPmh2vuWoKayDpwNk4guppa3jnyIwkuewIdnzCBkKriAlsefsSHl4HPOLEOwHHmq0GPp19puwMJ59BXi6kQXn7m/R9k5iaaV/12R7H7pcgBY3cfEylF95k8xMNGgpUptw3k4S6kph/pSHSEi4ztEZnUZ4QTcxQR25d/Zg+vkX0XXlh2HV4jFc1iZLC2pGKUQOmXc1i6svF8rbvzkRY9xD+H/jy0i0peQVVDJhRjRB8LnRWalEGqSJOBI9RBgJAencfpm3lDinphDWwi1Ze96li+kyfJMoayqKCj2AfTqDUIwWiex3fmgYvGWF29Nx7WH7fbfB/fETjUVIRGQlQH0ivvhpUd50GEYqQQ46RcRpRtYKcr8sbiKmcrMaunZpZgrptcuCjsc9a1D+vwOnZSSishcVLLceGuU9+/X73fRR4R8awexjr8qYWiWfQTTWRqZtHaLnL6WFWwH7wacbPocxvePUiVT4gsWI7t6J6c3voWvVOmGuGJCVXQqdx0WkskScTIM3NonKmWHMPvI4Otp7EVnSg2ItSsn7+VutODnmVDv5glmyCFES6JAu21Uzq9IirZZ09pdvkY0kKLR+HSIXL5HszUgQc+pIwR3OwCG7z4kJ7ZWt57SdzmwBlex0PRglShai162VVJ6hVXRdX7ClxOdcoxsM7s9/HwkadLSvo9Gmb27o6TAxxH7gRFChyg0jZaHNnEZx/vSSpWjvvECGUrmok1tTW9/9OdfeY16pKkoE+7SuboGpIA9Q+qefKR1fIXz95n7ZZcjZkSPg0Cab1XAimguWPEJBZZJak4Rj4LwNiH7sQhRroQ1Z+t3bBYw2+s5wVDeUTNO/PqyyBWX8C38p7M0HSfV6ZfWs0tTnD3d/XEiJ/sSN6P/2p8+agN8dv/mYjioi0t4lYzIaabbOtXyV3IwMJIWXLmiV0kefk4Gh/s3/8ruZ+3ceHJ0R3Djn6HHE2nqD9h1caMh5O+99PH72f/8HIYiyRz53l4wt86Yl9/utsZAoYXUxXYA1noX41astfwt/437Z849Ln7W2GKlya/ZG3P4xoTz9K/m7wlUbRLyD1Lj2s3P5BqETg6xyc4FMRuYr2QSaG84nB/1CozZ7+QoaY1aWc8jxTE8rY/GQaFfI4PDmq0UDUJPBdphqpoDcqZOIrSWpe/mt4BoXXiLKQyfk51O5oObbIPPCOxcYQzs7hyQsLeWnIMiUWZUcvGrQN53DrpGOHi65gJFOw9ixo1F6pysIcwP4QoEgLZlvtVbpytkaoz1xlsc37rpNFJ7diZnjB6BzQMgkp6YJtF95uTDeDTy58dV7hXWU6HumBCeXb3EaoS/cJUo7T0B23Tx4SuZF479/t3D/rUGY8tsP1HsgTh08BD+Skj87V18m8vsPoi3ahlJmjPew0N/CaEu3IbaoC3PYR7/uw0JhhHXeSjgVBzFGNQ88hFhvL0LRNLHlfjhEYDK7tqNt7fkwF3agc5DQUzQUPO9N14qxV15D++BiwvZxovpBhDPz5GtIXbQO6qIO6F1p6W+iqRAJZglhY6HMl3Jjdm4DFV6yEGG6HvdLdZsaaxjEchmbc8ZMTaSCaCFHyKLM9+c5Tf3Ld4ni3lNIX70GiavWyC4QPGEdXFJMdNt6970g6PPaHkRWDMrdEc2THb7vk2LmsZcQ4QbBT72gJO+7S2Rf24ypl99D/599WZT/JqjQCoUazbsGFq+AqLX8UMay6L/ySjjPvljrXeIGRTbEAksH9jY0hCYi8rGLeZJl+XJ5S7AtMXnslMIt4Jw9uyHu/ojABDGCV99R5gtVYfd+WVodOnm6RfMS7d2IXbgUpf/nhy350paGyHMaduDIOa0D43yFNXLlYggGKByjNSJRmb6q7D/dElrkusHY4t6zdibMPxynjKh2dqRh9pXNSFx0IapvB2pr/eKXCpOg6I3Xi+kfPV9HF0Y/efYTwYC5cWS09rMgbeF22nMTFP3TLwo2B5zWsv65MaZKZhb60s5zjq28bJnsZFR5dQs8sqVWe1J4bNribYiMBhOsEpQgYArv+kuF/urWxnU5EEVw2SQmKTP/rpDt8yRCGhqX5snoTAZzJlTYP3/qrHmSZR9WCer4OEILyYZzHJnjKZWpSTj5fEtrUWvHMSiFIqK8lW6mTEx0GsaCHujLukl8SML/7ifBhtiPXUbnDkG/4BIRIvho/zCw7xrZM3PDElTebq1SNRZ2QRsiEzEZRBEjK/vgvF2TlOlZRK5aL3+2+R0TNczNO+hmvr8RBtlCrvqIXH0VkZNaNUGxjNIv34S6Yo1QV/QBzwU+pLRqhbCHhpAmE2VG0rCJ6ZXp4UNVbhp2FGJwmYgOn1EYu/GmWE7fta9dK/QDwW61yLLFmHljM51cQNm1ZHlFRNVlQKzk2+DdmhwY8ziaSTCx79M3CeWxF1smnevS44m07FRaOHAi2HJodrXLsmROA80/IpedB3NNv6StRnFQ7pOsHD4DcaRxrvevjyrGvbcJLlq09rZqyVxH5V9blrxrqB6J49rDuZ9ZMjiNJwWInFf86g3wyFFyP5bcngP1MHD0ktUyrlIlx1w8eLLRsYiEpev2G1F99FmFu11znUFUxkxuF8UnnofnB2FZ3VfJsYUk68wOD9XbUatvvat0kX/yj0+hjWtcIoYsn+BeK20cHLOcoNTb1CXK41CD+MPPCOefG+zcIJ8Q7u6GTWSJrYjOu9QU6TCjiPGexzOt2+PUgbZ6+7z6Ivzh/SL38o5GwOkTHxVcHOSQDdWvu07MRe+MJX31nrQtBCaiz6vLVuoTXiHzFFJT8mduJGNng/K7Kvfe7g9cq9nZhrjdoDH+KdK861bB/vEvldCN1wnj4lXC/dkTCmfqde6Dy6bqglWiOHyaeB4hsideIc21kFhOSGdkJzHiNDoIseDVTUphyUKBwulGaON7D3/gWkvzD+4WM796r6VI3yOTUuCOc7aNxMBiTiarcn+lNTyBqtM6OWF+eVBTc4HQfXeI0Jc+LSc7fN6SxgMPZ2UXevk9wTblKtlbHO7JMajn2CLCv9O7GzVY3Hmea82lo+vuCTrRSw+vSHstH/wUjW8iX4uhOC27xTwSElFbAH+cOEUs+IzBgKBIin/7R8TooX2winn6IvNAz9l16VVQtu4Mmixwbc5gV6AtsUZLb4ak0T/7Uj0A7wwsFIVYTGTCupjUhJglEGml0yJCUi3vTebPy+fnVfx6CJsRxGPtKM9mglgKv4NGlLh3SaUla88qitq2JXHL9aKwPXBs2vmDBK0664kJfpcOahtWuTXTnDevEi6294+cbULGZmAfOVm/l0qq6ozMyq723p5T8md+At7jGOoOnKY3O03jsyQqYDPFfWnniui4NUa0Eth6n9skvXVAIgmVJpbpvnyvDtnOzuUr0X3T1Sj/3c8UbNrckMxInMxBtYab662H4QwNo3rF6oAxhgwRJZPb/Zlb5UYDziF4Z6bBVQi5F9+V2s4VWFBbFSJKcFCJR2Hxm71o3LpMiFqkxvH4WR3eXZL60NKg/wdLSuKK80htySEeOdiSBeJmtlEzkGS71umY7WhkckzJH40KtbtPhPv74BKkE3Rjc98Z+be6FGz8leLffavw3j2N4tgQcBQyKWD75OEPDCH0mVtE/lkyAz0DwXZ0Qk9GUzLZr1Tka3HmUEF9XFy4SeYrtngxenZ0EL4uw88QCPj6faLKye4aFzB62mX3el5YJdEQOX671lz/Wb5v4qLzUJn34hByrCJbmEaXFLay3MnXAhAIe3NmSmtLI9LbCZ0To5x4NQh++e7ZJWNzLZz1sg87Xzyn7ZIlADUJcWsWaM5xxU4cV5xFy0T5+AkZP09ecj68l189Gz6RY4t+/XOi/FLtHrOzRBa6MEOmQD9+CHlidb1EYHDspMw72twIva62bt2MiHyjLIM79LMd522CPX/yeeGcmUJh837kT51AkRBQ//oNwtizR6mGNfkGEjmOQtNOYm7rVzOp7VdegdLpUSTJTstNVjNFlE6NIL9jJ9ouWEeIa7fc8WfK6GWuqfSCFnmsTGw0IutbdF5pv0BsqUIetjwvbs3b5ebaO5PJ0MeKZ0XcZKqxo4swe02l9bPxuHnqeFBmQYDDe3nifZ1O+bs/UyIfvz644/GjMMdHlc4rrhaVsTNIE/41XgpgIDewabvxGoGXCG5yO6d9h+DMObdSY8J6b7gBfq1JZflvAwjLpmbBN+8XHplLoyOJ8p49mN17CO0hsxaRbFT7WoaPZK1O0H/tTSXxe58Uxbf3y5bVVmZChgGSa9dC37I7yD+MzdZ38DUkPIncqeOIJttpMZja0yryy9y4CbprlVtKbBSbJMcKpli9kvD1S/vO7Z0vWQqnpkpKUzN1tvvK86/+Ri/vLF8tzGNBb6y5XWlz4xCbNivNzSnrjvclIlPXXS2yO3ah++Yb4DzyVDBJbqWuYf4rb57z3nPZ+LlAnULY3z4xLu1wtWmffri7S75KoD7Onz5RZ9J1hLa7MSfZPTuROG89MNQoBNJ6CFGZy5G8bI1875yu0QUjyTbZ9cGMxFrLJNpi8MOBxNp//zPFWbpchNdfJvw9W1oepEoIQSd14qWJ9gW10piYgJohVbrhBuG7DrTlPaieyMBYStYuHGBWLprnZLHzyCuNi000tlLbPf0iNNEovlcuulQohEJk0rkwC3/HPnTefB1PdiPL5LfqoNvTK/jVlFzswdsCTaLZsgsFJ6+ZN5CQcb2hWQzKG/ypRo28kq/UW0BF/sPnBfsJroRVchVZ6auRNHMrEDbFM+9upxknM7ieBHPbjiZzS6avp1vusNaJqepVLhdmxpSOwEhGUD3QKEEzuJtm0z7N2I2XoPL0Joj2HsEet+P+j5HH/7FS3HUUaWKHshxtca3J1i5uh2ohe/wYIt190Ff2wifxcHJFuGMkRQVyfJ0JaB3EAtcQBn432ONv14wWK7bGm5RqFoirnyxCHyrbROLHics2wH39NcXjFqYtkLMmgyQE1kqi9cNjaL/7VllRIHcUk2AoplaPjJSI/Y08/yKMcgBrhdXwUy4jnLlG+puOE+ril50SsePmyFVP9kIJ6waRzASiRNiit3wYdlO9ipzwiVnkDhMK2K7A5EIgDkZxfbiejKF08FRLYKY6RE+7qrEx1X3gYdnRm7tmVgjasQc3PnunyL/2HtH5wHtbu4/VVVpd3IXO69ai8sDPFfvQ3npxpdZUuM85d+ULnxLi3Zoa9/QG3xBJcXjn7pw6E6KY8w6yq/jro+c0T5GVK4JvduxBfugEes+jhfnFM+9r1vgPsWRSMCwO33GLmHzphboz5q3gYq6D0bvvyA23ybMKUrzAb5AW2cfPDmDlxk6hVC0TBNbR0ddOUk5QzeL3qlVsVDlW0mybjxxU3CNnF126Dz4lJ97vbBeFlzchuW4VUGv60uy02GRoH4CniaYOFfpMubGLgitq164XIYJUMgzal5Z9tnzuKpRzZQyFW7GK7rSsCReb31VCO/bU7xgiU2kX879246zx5TuE8+ATZOUiMiVXlb4ouESVWHh1soj4n31FyFcl0D0UwvvuTD6g9Gwi2NmSieQ+W8W//eFZT9u5/gKoRw/KFoCszew2UQ2H4JL6M+9vkRbCq4LYHTNR3q/OETWl7EHhzVRZsqWvbUW8byH0CxfDeqMWoGrqIWJz7ca+w4gPLBWWXZRvWyW9Qmz1CvLeZLv3HZcROIUQzhyq9mcaNjRKKMVr7/iglXaoDi4V3ANcP3lUPnjPvbegso3uccN1gt8CUDx0TC4Ax4W4o7RJLtB78BnZNzxyxcVQBztq7xoK9Cp58XKU3j4Et+IQoODay2LQKK3qynADv9uBy5N1fl1vqh2RW24S3vOtwSuZSA/R39UqmaNxmrs//46ojMyQva3AG56Csm17I4uydp1QycYbA92yqzJnPAximErUkBReJQpufe+hlhs4F10kJ8jcGdDmyuAiEQnF5cuZ+a2wjqEgNjBAUpKV3S9jS2ixXm8gGcbsc1DyfzSdFb7vToJtgenShxufD33js4Kbg3kE27i0T+WsFZEUFLnLXBUh3l7+b8EmgNLq5SJ26Fjjs18joZvKy3oTLsvgSgLuzhaEGLyAidegML9iwfnX1tjLzKIeor5FJBPtyJNGKtlv/yNN+DQhiAmiquNI3HPjSuu/ffd3LzD9LRyJf/vLZVN//ZNjxcyIfNFUct35XJoh7OpUjiTclrXTsCqPpB/662W/m67/uaPtwb9aXXnv8GMqWYL2BYtlz6vI6gFHR9g8QbZ2TYLxsGfBHp+6UNujH4t9+w/kDjXeKyNLuDiuLdvqVyU2FSVbRv14Gwq/Wkut1YWwV2fzw8nmMDkJDrGWeRcaFw9xWw+CdPLttK4vY91c5M7FoVxsr5K90/jN3HRtr0AkjOs8ONrIG5I4nylLp32pxlyi6ZNtVeRrXBT4jJmZpPBLk7gkTr59vCpDz5zVqnIJs4SaIXlelbA0h470rkSQWCaH6WbLMOMRGTXlUAf/nt/DycVJDCshX6ZE96XxcfmISU6cm/HwheTuC8uhL0/uwii8tAXFTfvhlgsILVmAMHfYUJTjut7f9Z3Iop7vcrNyjWPFOZr0Q6OyUIe3AiocGfOD/nv8RmtOBptphpDDCBGL4qbn/EDlQyPBW2UHOsHhAg6rmvGYfC1teSQjt6iEFnWBd+26MyV4e86geOyIzMBHBhbIh1PpXk5IA3dUBqGmxJolsosFh2aJocHjDj+KTw/QC+v0FKrjU9ATKckjXH4BBk2WQYhG505ttLjZg4eg2jZMfts4h2azGZnwZXBQILLDkDi9aAmiiwfBWj5LsE7nt8oSHE0NLoVB98lv2U2gwkSosxORzjYYvWnk39oFd2IcoVgS5sql0PraMLN1h9z+KAt/ZJODEPmsSUTpHO/MFMILexFZOvAd7RtPH9qW/PpdK5yx6fX2/iGoFVuWZXmZGSkdLIkOlz7k6WIkJVxKwd3aRMWRnR2kdBPKyL+9gxYrKwfPC8EoxKVV59fVRKJRWjsdGpeL8R6d2TKsoZHgleXhsGRh3NevWqkE+43SSeiRsHyFF0fguHCUX6TBL0jSaREVU0VlZEROJr8KxyEExFuzI528Jd0hckUIKl8kuJuXTc6Sl54ntcsiJsjvRuO20vxKmQhNDNdt21NTsGlyuH1q1anI8gduTqaRxhohfjFTiZBaDpUzdE+fjML5i0iodZRnpiQ0VYjEcc/bKL8QkKAjt5XisIDmci38SqgdaYQuXvFg8Vt//RfKCILGK4nv/MXXMz984ZteLrPMCJumPT4qJykysIQ8cyTo1qbr8tVZBj20NzENKz8jezmxKuVHhmAQ+DK6ehDlVScEU+USNjIbxcPHOV+G1KKl8m2I1ZkcLZiF0EC/3EtZOXhctiSVtTH0sPx+T37fA8d4irMBAw0xJQ9F5eu3uH6PNUCjhfI49SX30htyfNzfSlGCvaMO0XedTGW0p4/gIN2TFojLFrjNB+/3l5teyQRVuK11LcPOW2QqbFrp751dfTLkMTs1hniqjUweCYIWRqSnQ5bxga9PkE/uRKY5YVPn0u+1rhRpQopNnlPtTR7XFvZ8x/sPf/sAP8f/J8AAZH91HbS0hF4AAAAASUVORK5CYII=', 
      '062-530-5350~2', '062-530-5353', 'admin@system-clu.co.kr','61186','광주광역시 북구 용봉로 77 산학협력공학관(1호관) 306호, 308호',null, null,'jnuris_staff7','jnuris_master7','전남대학교 광주·전남권 지역선도 대학육성사업단입니다.',
      '',1, Now(), null, '127.0.0.1', null, null, ''
WHERE NOT EXISTS (SELECT * FROM public.setting WHERE classification='DB' AND key ='setting' AND attribute1='true');
--설정
INSERT INTO public.setting(seq, classification, key, attribute1, attribute2, attribute3, attribute4, attribute5, attribute6,note, use_class, inserted, inserted_id, inserted_ip, updated, updated_id, updated_ip)
SELECT nextval('setting_Seq'), 'DB', 'businessteam', '지역선도대학 육성사업', '조성용', '062-530-5350~2', '062-530-5353', 'admin@system-clu.co.kr','광주광역시 북구 용봉로 77 산학협력공학관(1호관) 306호, 308호','사업단 기본 정보',1, Now(), null, '127.0.0.1', null, null, ''
WHERE NOT EXISTS (SELECT * FROM public.setting WHERE classification='DB' AND key ='setting' AND attribute1='true');
INSERT INTO public.setting(seq, classification, key, attribute1, attribute2, attribute3, attribute4, note, use_class, inserted, inserted_id, inserted_ip, updated, updated_id, updated_ip)
SELECT nextval('setting_Seq'), 'SERVICE', 'sms', 'https://apis.aligo.in/send/', 'xljas6f3xqsxdautpft41llnfv9r9z81', 'imrbiz01', '0624179522','sms 정보',1, Now(), null, '127.0.0.1', null, null, ''
WHERE NOT EXISTS (SELECT * FROM public.setting WHERE classification='DB' AND key ='setting' AND attribute1='true');
INSERT INTO public.setting(seq, classification, key, attribute1, note, use_class, inserted, inserted_id, inserted_ip, updated, updated_id, updated_ip)
SELECT nextval('setting_Seq'), 'DB', 'setting', 'true', 'DB 기본 데이터 최초 셋팅',1, Now(), null, '127.0.0.1', null, null, ''
WHERE NOT EXISTS (SELECT * FROM public.setting WHERE classification='DB' AND key ='setting' AND attribute1='true');


