package com.chonnam.clu.file.models;

import com.chonnam.clu.program.models.*;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.data.jpa.domain.Specification;

import javax.persistence.criteria.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class ProgramApplySpec {

    private static Logger LOG = LogManager.getLogger(ProgramApplySpec.class);

    public static Specification<ProgramApply> likePredicate(Map<String,String> filters){




//        return ((root, query, criteriaBuilder) -> {
//
//            List<Predicate> predicates = new ArrayList<>();
//
//            Join<ProgramApply,Program> pg = root.join(ProgramApply_.program,JoinType.LEFT);
//            Join<Program,University> un = pg.join(Program_.university,JoinType.LEFT);
//            Join<Course,Program> cu = pg.join(Program_.courseName.getName(),JoinType.LEFT);
//            filters.forEach((k,v)->{
//                String likeValue = v+"%";
//
//                switch (k){
//                    case "university":
//                        LOG.info("key: "+k);
//                        LOG.info("val: "+likeValue);
//                        predicates.add(criteriaBuilder.like(un.get("name"),likeValue));
//                        break;
//                    case "track":
//                        LOG.info("key: "+k);
//                        LOG.info("val: "+likeValue);
//                        predicates.add(criteriaBuilder.like(cu.get("name"),likeValue));
//                        break;
//                    case "program":
//                        predicates.add(criteriaBuilder.like(pg.get("name"),likeValue));
//                    default:
//                        break;
//                }
//            });
//            return criteriaBuilder.or(predicates.toArray(new Predicate[0]));
//        });
        return null;
    }

}
