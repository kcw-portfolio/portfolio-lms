package com.chonnam.clu.program.models;

import lombok.SneakyThrows;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.data.jpa.domain.Specification;

import javax.persistence.EntityManager;
import javax.persistence.criteria.*;
import java.net.URLDecoder;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;

public class CommonSpec {

    private static final Logger LOG = LogManager.getLogger(CommonSpec.class);

    public static Specification<Program> findProgramByFilter(Map<String,String> params){
        return new Specification<Program>() {
            @SneakyThrows
            @Override
            public Predicate toPredicate(Root<Program> root, CriteriaQuery<?> query, CriteriaBuilder criteriaBuilder) {

                Predicate predicate;
                List<Predicate> predicateList = new ArrayList<>();

                Join<Program, University> pu = root.join("university", JoinType.LEFT);
                Join<Program, Course> pc = root.join("course", JoinType.LEFT);

                for(Map.Entry<String,String> entry: params.entrySet()){
                    String k =  entry.getKey();
                    String v= entry.getValue();

                    switch (k){
                        case "university":
                            String v2 = URLDecoder.decode(v, "UTF-8");
                            predicate = criteriaBuilder.like(pu.get("name"),"%"+v2+"%");
                            predicateList.add(predicate);
                            break;
                        //name -> writer로 변경
                        case "course":
                            String v3 = URLDecoder.decode(v, "UTF-8");
                            predicate = criteriaBuilder.like(pc.get("name"),"%"+v3+"%");
                            predicateList.add(predicate);
                            break;
                        case "program":
                            predicate = criteriaBuilder.like(root.get("name"),"%"+v+"%");
                            predicateList.add(predicate);
                            break;
                        default:
                            break;
                    }
                };

                return criteriaBuilder.and(predicateList.toArray(new Predicate[0]));
            };
        };
    }

    public static Specification<ProgramReview> findProgramReviewByFilter(Map<String,String> params){
        return new Specification<ProgramReview>() {
            @SneakyThrows
            @Override
            public Predicate toPredicate(Root<ProgramReview> root, CriteriaQuery<?> query, CriteriaBuilder criteriaBuilder) {

                Predicate predicate;
                List<Predicate> predicateList = new ArrayList<>();

                Join<ProgramReview, ProgramApply> pp = root.join("programApply", JoinType.LEFT);
                Join<ProgramApply, Program> pap = pp.join("program", JoinType.LEFT);

                for(Map.Entry<String,String> entry: params.entrySet()){
                    String k =  entry.getKey();
                    String v= entry.getValue();

                    switch (k){
                        case "university":
                            String v2 = URLDecoder.decode(v, "UTF-8");
                            predicate = criteriaBuilder.like(pp.get("university_name"),"%"+v2+"%");
                            predicateList.add(predicate);
                            break;
                        //name -> writer로 변경
                        case "course":
                            predicate = criteriaBuilder.like(pp.get("course_name"),"%"+v+"%");
                            predicateList.add(predicate);
                            break;
                        case "program":
                            predicate = criteriaBuilder.like(pap.get("name"),"%"+v+"%");
                            predicateList.add(predicate);
                            break;
                        default:
                            break;
                    }
                };

                return criteriaBuilder.and(predicateList.toArray(new Predicate[0]));
            };
        };
    }

    public static Specification<Notice> findNoticeByFilter(Map<String,String> params){
        return new Specification<Notice>() {
            @SneakyThrows
            @Override
            public Predicate toPredicate(Root<Notice> root, CriteriaQuery<?> query, CriteriaBuilder criteriaBuilder) {

                Predicate predicate;
                List<Predicate> predicateList = new ArrayList<>();

                for(Map.Entry<String,String> entry: params.entrySet()){
                    String k =  entry.getKey();
                    String v= entry.getValue();

                    switch (k){
                        case "title":
                            String v2 = URLDecoder.decode(v, "UTF-8");
                            predicate = criteriaBuilder.like(root.get("title"),"%"+v2+"%");
                            predicateList.add(predicate);
                            break;
                        //name -> writer로 변경
                        case "name":
                            predicate = criteriaBuilder.like(root.get("writer"),"%"+v+"%");
                            predicateList.add(predicate);
                            break;                            
                        case "inserted":
                            String[] dateArr = v.split("~");
                            String replaceFrom = dateArr[0];
                            String replaceTo = dateArr[1];

                            SimpleDateFormat transFormat = new SimpleDateFormat("yyyy-MM-dd");
                            Date from = transFormat.parse(replaceFrom);
                            Date to = transFormat.parse(replaceTo);
                            Date toTomorrow = new Date(to.getTime() + (24*60*60*1000));

                            predicate = criteriaBuilder.between(root.get("inserted"),from,toTomorrow);
                            predicateList.add(predicate);
                            break;
                        default:
                            break;
                    }
                };

                return criteriaBuilder.and(predicateList.toArray(new Predicate[0]));
            };
        };
    }

    public static Specification<PDSPublic> findPDSPublicByFilter(Map<String,String> params){
        return new Specification<PDSPublic>() {
            @SneakyThrows
            @Override
            public Predicate toPredicate(Root<PDSPublic> root, CriteriaQuery<?> query, CriteriaBuilder criteriaBuilder) {

                Predicate predicate;
                List<Predicate> predicateList = new ArrayList<>();

                for(Map.Entry<String,String> entry: params.entrySet()){
                    String k =  entry.getKey();
                    String v= entry.getValue();

                    switch (k){
                        case "title":
                            String v2 = URLDecoder.decode(v, "UTF-8");
                            predicate = criteriaBuilder.like(root.get("title"),"%"+v2+"%");
                            predicateList.add(predicate);
                            break;
                          //name -> writer로 변경
                        case "name":
                            predicate = criteriaBuilder.like(root.get("writer"),"%"+v+"%");
                            predicateList.add(predicate);
                            break;
                        case "inserted":
                            String[] dateArr = v.split("~");
                            String replaceFrom = dateArr[0];
                            String replaceTo = dateArr[1];

                            SimpleDateFormat transFormat = new SimpleDateFormat("yyyy-MM-dd");
                            Date from = transFormat.parse(replaceFrom);
                            Date to = transFormat.parse(replaceTo);
                            Date toTomorrow = new Date(to.getTime() + (24*60*60*1000));

                            predicate = criteriaBuilder.between(root.get("inserted"),from,toTomorrow);
                            predicateList.add(predicate);
                            break;
                        default:
                            break;
                    }
                };

                return criteriaBuilder.and(predicateList.toArray(new Predicate[0]));
            };
        };
    }

    public static Specification<PDSPrivate> findPDSPrivateByFilter(Map<String,String> params){
        return new Specification<PDSPrivate>() {
            @SneakyThrows
            @Override
            public Predicate toPredicate(Root<PDSPrivate> root, CriteriaQuery<?> query, CriteriaBuilder criteriaBuilder) {

                Predicate predicate;
                List<Predicate> predicateList = new ArrayList<>();

                for(Map.Entry<String,String> entry: params.entrySet()){
                    String k =  entry.getKey();
                    String v= entry.getValue();

                    switch (k){
                        case "title":
                            String v2 = URLDecoder.decode(v, "UTF-8");
                            predicate = criteriaBuilder.like(root.get("title"),"%"+v2+"%");
                            predicateList.add(predicate);
                            break;
                          //name -> writer로 변경
                        case "name":
                            predicate = criteriaBuilder.like(root.get("writer"),"%"+v+"%");
                            predicateList.add(predicate);
                            break;
                        case "inserted":
                            String[] dateArr = v.split("~");
                            String replaceFrom = dateArr[0];
                            String replaceTo = dateArr[1];

                            SimpleDateFormat transFormat = new SimpleDateFormat("yyyy-MM-dd");
                            Date from = transFormat.parse(replaceFrom);
                            Date to = transFormat.parse(replaceTo);
                            Date toTomorrow = new Date(to.getTime() + (24*60*60*1000));

                            predicate = criteriaBuilder.between(root.get("inserted"),from,toTomorrow);
                            predicateList.add(predicate);
                            break;
                        default:
                            break;
                    }
                };

                return criteriaBuilder.and(predicateList.toArray(new Predicate[0]));
            };
        };
    }

    public static Specification<Report> findReportByFilter(Map<String,String> params){
        return new Specification<Report>() {
            @SneakyThrows
            @Override
            public Predicate toPredicate(Root<Report> root, CriteriaQuery<?> query, CriteriaBuilder criteriaBuilder) {

                Predicate predicate;
                List<Predicate> predicateList = new ArrayList<>();

                for(Map.Entry<String,String> entry: params.entrySet()){
                    String k =  entry.getKey();
                    String v= entry.getValue();

                    switch (k){
                        case "title":
                            String v2 = URLDecoder.decode(v, "UTF-8");
                            predicate = criteriaBuilder.like(root.get("title"),"%"+v2+"%");
                            predicateList.add(predicate);
                            break;
                          //name -> writer로 변경
                        case "name":
                            predicate = criteriaBuilder.like(root.get("writer"),"%"+v+"%");
                            predicateList.add(predicate);
                            break;
                        case "inserted":
                            String[] dateArr = v.split("~");
                            String replaceFrom = dateArr[0];
                            String replaceTo = dateArr[1];

                            SimpleDateFormat transFormat = new SimpleDateFormat("yyyy-MM-dd");
                            Date from = transFormat.parse(replaceFrom);
                            Date to = transFormat.parse(replaceTo);
                            Date toTomorrow = new Date(to.getTime() + (24*60*60*1000));

                            predicate = criteriaBuilder.between(root.get("inserted"),from,toTomorrow);
                            predicateList.add(predicate);
                            break;
                        default:
                            break;
                    }
                };

                return criteriaBuilder.and(predicateList.toArray(new Predicate[0]));
            };
        };
    }

    public static Specification<University> findUniversityByFilter(Map<String,String> params){
        return new Specification<University>() {
            @SneakyThrows
            @Override
            public Predicate toPredicate(Root<University> root, CriteriaQuery<?> query, CriteriaBuilder criteriaBuilder) {

                Predicate predicate;
                List<Predicate> predicateList = new ArrayList<>();

                for(Map.Entry<String,String> entry: params.entrySet()){
                    String k =  entry.getKey();
                    String v= entry.getValue();

                    switch (k){
                        case "name":
                            String v2 = URLDecoder.decode(v, "UTF-8");
                            predicate = criteriaBuilder.like(root.get("name"),"%"+v2+"%");
                            predicateList.add(predicate);
                            break;
                        case "id":
                            predicate = criteriaBuilder.like(root.get("id"),"%"+v+"%");
                            predicateList.add(predicate);
                            break;
                        case "useClass":
                            predicate = criteriaBuilder.equal(root.get("useClass"),v);
                            predicateList.add(predicate);
                            break;
                        default:
                            break;
                    }
                };
                return criteriaBuilder.and(predicateList.toArray(new Predicate[0]));
            };
        };
    }

    public static Specification<Department> findDepartmentByFilter(Map<String,String> params){
        return new Specification<Department>() {
            @SneakyThrows
            @Override
            public Predicate toPredicate(Root<Department> root, CriteriaQuery<?> query, CriteriaBuilder criteriaBuilder) {

                Predicate predicate;
                List<Predicate> predicateList = new ArrayList<>();

                Join<Department, University> du = root.join("university", JoinType.LEFT);
                Join<Department, Course> dc = root.join("course", JoinType.LEFT);

                for(Map.Entry<String,String> entry: params.entrySet()){
                    String k =  entry.getKey();
                    String v= entry.getValue();

                    switch (k){
                        case "university.seq":
                            predicate = criteriaBuilder.equal(du.get("seq"),v);
                            predicateList.add(predicate);
                            break;
                        case "course.seq":
                            predicate = criteriaBuilder.equal(dc.get("seq"),v);
                            predicateList.add(predicate);
                            break;
                        case "name":
                            predicate = criteriaBuilder.like(root.get("name"),"%"+v+"%");
                            predicateList.add(predicate);
                            break;
                        case "useClass":
                            predicate = criteriaBuilder.equal(root.get("useClass"),v);
                            predicateList.add(predicate);
                            break;
                        case "kind":
                            predicate = criteriaBuilder.equal(root.get("kind"),v);
                            predicateList.add(predicate);
                            break;
                        default:
                            break;
                    }
                };
                return criteriaBuilder.and(predicateList.toArray(new Predicate[0]));
            };
        };
    }

    public static Specification<Course> findCourseByFilter(Map<String,String> params){
        return new Specification<Course>() {
            @SneakyThrows
            @Override
            public Predicate toPredicate(Root<Course> root, CriteriaQuery<?> query, CriteriaBuilder criteriaBuilder) {

                Predicate predicate;
                List<Predicate> predicateList = new ArrayList<>();

                for(Map.Entry<String,String> entry: params.entrySet()){
                    String k =  entry.getKey();
                    String v= entry.getValue();

                    switch (k){
                        case "name":
                            String v2 = URLDecoder.decode(v, "UTF-8");
                            predicate = criteriaBuilder.like(root.get("name"),"%"+v2+"%");
                            predicateList.add(predicate);
                            break;
                        case "id":
                            predicate = criteriaBuilder.like(root.get("id"),"%"+v+"%");
                            predicateList.add(predicate);
                            break;
                        case "useClass":
                            predicate = criteriaBuilder.equal(root.get("useClass"),v);
                            predicateList.add(predicate);
                            break;
                        default:
                            break;
                    }
                };
                return criteriaBuilder.and(predicateList.toArray(new Predicate[0]));
            };
        };
    }

    /**
    * @text
    * @author cjy
    * @since 2020-07-07 오전 9:04
    * @comments 관리자 -> 관리자 목록 검색처리
    *
    **/


    public static Specification<Staff> getStaffSpecByFilter(Map<String,String> filters){

        return new Specification<Staff>() {
            @Override
            public Predicate toPredicate(Root<Staff> root, CriteriaQuery<?> cq, CriteriaBuilder cb) {


//                Join<Staff,Department> staffDepartmentJoin = root.join("department",JoinType.INNER);
//                Join<Staff,AuthLevel> staffLevelJoin = root.join("level",JoinType.INNER);

                List<Predicate> predicates = new ArrayList<>();
                Predicate predicate;
                for(Map.Entry<String,String> keyValue: filters.entrySet()){

                    String k = keyValue.getKey();
                    String v= keyValue.getValue();
                    Long longValue = Long.parseLong(v);

                    switch (k){
                        case "level":
                            predicate = cb.equal(root.get("level").get("id"),longValue);
                            predicates.add(predicate);
                            break;
                        case "department":
                            predicate = cb.equal(root.get("department").get("seq"),longValue);
                            predicates.add(predicate);
                            break;
                        case "university":
                            predicate = cb.equal(root.get("department").get("university").get("seq"),longValue);
                            predicates.add(predicate);
                            break;
                        default:
                            break;
                    }

                }
                predicate = cb.equal(root.get("useClass"),1);
                predicates.add(predicate);
                return cb.and(predicates.toArray(new Predicate[0]));
            };

        };
    }


    public static Specification<ProgramReport> getReportSpecification(Map<String,String> params,ReportType type){



        return new Specification<ProgramReport>() {
            @Override
            public Predicate toPredicate(Root<ProgramReport> root, CriteriaQuery<?> query, CriteriaBuilder cb) {

                List<Predicate> predicates = new ArrayList<>();
                Predicate predicate;
                for(Map.Entry<String,String> param: params.entrySet()){

                    String k=param.getKey();
                    String v=param.getValue();

                    switch (k){

                        case "university":
                            predicate = cb.equal(root.get("program").get("university").get("seq"),Long.parseLong(v));
                            predicates.add(predicate);
                            break;
                        case "course":
                            predicate = cb.equal(root.get("program").get("course").get("seq"),Long.parseLong(v));
                            predicates.add(predicate);
                            break;
                        case "programName":
                            predicate = cb.like(root.get("program").get("name"),v+"%");
                            predicates.add(predicate);
                            break;
                    }
                }
                predicate = cb.equal(root.get("reportType"),type); // 중간보고서 조건
                predicates.add(predicate);
                return cb.and(predicates.toArray(new Predicate[0]));
            }
        };
    }
}
