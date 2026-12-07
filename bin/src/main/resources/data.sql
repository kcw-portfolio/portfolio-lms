INSERT INTO configure (seq, id, name, page_limit, file_limit, file_size_limit, use_comment, use_attach, use_link, articles_count, comments_count, updated_count, inserted_by, inserted, Updated_by, updated, use_class)
SELECT nextval('configure_seq'), 'b1', '자료실', '24', 1, 100, true, true, false, 0, 0, 0, 1, NOW(), 1, NOW(), 1
WHERE NOT EXISTS (SELECT * FROM configure WHERE id ='b1');

INSERT INTO member (seq, name, password, username, phonenumber, birthdate, email, address, level, area, updated_count, inserted_by, inserted, Updated_by, updated, use_class)
SELECT nextval('member_seq'), 'hyper-admin', 'hyper1910', 'kim', '01077337937', '1999-11-12', 'aaa@naver.com', 'kwangju', 990, 1, 0, 1, NOW(), 1, NOW(), 1
WHERE NOT EXISTS (SELECT * FROM member WHERE name ='hyper-admin');

INSERT INTO member (seq, name, password, username, phonenumber, birthdate, email, address, level, area, updated_count, inserted_by, inserted, Updated_by, updated, use_class)
SELECT nextval('member_seq'), 'hyper-user', 'user1910', 'kim', '01077337937', '1999-11-12', 'aaa@naver.com', 'kwangju', 600, 2, 0, 1, NOW(), 1, NOW(), 1
WHERE NOT EXISTS (SELECT * FROM member WHERE name ='hyper-user');

INSERT INTO area (seq, name, name_en, arrange, depth, remark, ins_date, upt_date, use_class) 
SELECT 1, '미분류', 'Uncategorized', 0,  0,'',Now(), null, 1
WHERE NOT EXISTS (SELECT * FROM area WHERE seq=1);
INSERT INTO area (seq, name, name_en, arrange, depth, remark, ins_date, upt_date, use_class)
SELECT 2, 'SI', '', 100,  0,'',Now(), null, 1
WHERE NOT EXISTS (SELECT * FROM area WHERE name='SI');
INSERT INTO area (seq, name, name_en, arrange, depth, remark, ins_date, upt_date, use_class)
SELECT 3, 'Customer', '', 200,  1,'',Now(), null, 1
WHERE NOT EXISTS (SELECT * FROM area WHERE name='Customer');
INSERT INTO area (seq, name, name_en, arrange, depth, remark, ins_date, upt_date, use_class)
SELECT 4, 'Store', '', 300,  2,'',Now(), null, 1
WHERE NOT EXISTS (SELECT * FROM area WHERE name='Store');
INSERT INTO area (seq, name, name_en, arrange, depth, remark, ins_date, upt_date, use_class)
SELECT 5, 'Area', '', 400,  3,'',Now(), null, 1
WHERE NOT EXISTS (SELECT * FROM public.area WHERE name='Area');

