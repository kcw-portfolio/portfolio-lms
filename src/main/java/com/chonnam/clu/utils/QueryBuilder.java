package com.chonnam.clu.utils;

import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import javax.persistence.EntityManager;
import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Expression;
import javax.persistence.criteria.Order;
import javax.persistence.criteria.Path;
import javax.persistence.criteria.Predicate;
import javax.persistence.criteria.Root;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/*
    map key 값
    ex) "aa.bb.cc&" + QueryBuilder.~
    map.put("department.university.name&" + QueryBuilder.LIKE ,"순천");
 */
public class QueryBuilder {

    private static final Logger LOG = LoggerFactory.getLogger(QueryBuilder.class);
    public static final int EQUAL = 0;
    public static final int NOT_EQUAL = 1;
    public static final int LIKE = 2;
    public static final int IN_LONG = 3;
    public static final int IN_STRING = 4;
    public static final int IN_SUBQUERY = 5;
    public static final int EXITST_SUBQUERY = 6;
    public static final int NOT_IN_SUBQUERY = 7;
    public static final int NOT_IN_LONG = 8;    
    public static final int NOT_IN_STRING = 9;
    public static final int NOT_EXITST_SUBQUERY = 10;
    public static final int GREATER_THAN = 11;
    public static final int GREATER_THAN_EQUAL = 12;
    public static final int LESS_THAN = 13;
    public static final int LESS_THAN_EQUAL = 14;
    public static final int IS_NULL = 15;
    public static final int IS_NOT_NULL = 16;
    public static final int NUMBER_GREATER_THAN = 17;

    public static final String SPLIT_KEY = ",";

    //조건  포함 전체 쿼리
    public static <T> CriteriaQuery<T> getList(EntityManager em, Class<T> clazz, SearchParam searchParam,
                                               Map<String, Object> andMap, Map<String, Object> orMap) throws Exception {

        CriteriaBuilder criteriaBuilder = em.getCriteriaBuilder();
        CriteriaQuery<T> criteriaQuery = criteriaBuilder.createQuery(clazz);
        Root<T> root = criteriaQuery.from(clazz);

        List<Predicate> andPredicates = getPredicates(root, criteriaBuilder, andMap);
        List<Predicate> orPredicates = getPredicates(root, criteriaBuilder, orMap);
        orPredicates.addAll(getSearchParamPredicates(root, criteriaBuilder, searchParam));

        criteriaQuery.select(root);

        return setOrderCriteriaQuery(setAndOrCriteriaQuery(criteriaQuery, criteriaBuilder, orPredicates, andPredicates),
                criteriaBuilder, root, searchParam);
    }

    public static <T> CriteriaQuery<T> getList(CriteriaBuilder criteriaBuilder, CriteriaQuery<T> criteriaQuery, Root<T> root, SearchParam searchParam,
                                               Map<String, Object> andMap, Map<String, Object> orMap,
                                               List<Predicate> joinAndPredicates, List<Predicate> joinOrPredicates) throws Exception {
        List<Predicate> andPredicates = getPredicates(root, criteriaBuilder, andMap);
        andPredicates.addAll(joinAndPredicates);
        List<Predicate> orPredicates = getPredicates(root, criteriaBuilder, orMap);
        orPredicates.addAll(getSearchParamPredicates(root, criteriaBuilder, searchParam));
        orPredicates.addAll(joinOrPredicates);
        criteriaQuery.select(root);
        return setOrderCriteriaQuery(setAndOrCriteriaQuery(criteriaQuery, criteriaBuilder, orPredicates, andPredicates),
                criteriaBuilder, root, searchParam);
    }

    //조건 포함 전체 Count 반환
    public static <T> CriteriaQuery getCount(EntityManager em, Class<T> clazz, SearchParam searchParam,
                                             Map<String, Object> andMap, Map<String, Object> orMap) throws Exception {

        CriteriaBuilder criteriaBuilder = em.getCriteriaBuilder();
        CriteriaQuery criteriaQuery = criteriaBuilder.createQuery();
        Root<T> root = criteriaQuery.from(clazz);

        List<Predicate> andPredicates = getPredicates(root, criteriaBuilder, andMap);
        List<Predicate> orPredicates = getPredicates(root, criteriaBuilder, orMap);
        orPredicates.addAll(getSearchParamPredicates(root, criteriaBuilder, searchParam));

        criteriaQuery.select(criteriaBuilder.count(root));

        return setAndOrCriteriaQuery(criteriaQuery, criteriaBuilder, orPredicates, andPredicates);
    }

    public static <T> CriteriaQuery getCount(CriteriaBuilder criteriaBuilder, CriteriaQuery<Long> criteriaQuery, Root<T> root, SearchParam searchParam,
                                             Map<String, Object> andMap, Map<String, Object> orMap,
                                             List<Predicate> joinAndPredicates, List<Predicate> joinOrPredicates) throws Exception {

        List<Predicate> andPredicates = getPredicates(root, criteriaBuilder, andMap);
        andPredicates.addAll(joinAndPredicates);
        List<Predicate> orPredicates = getPredicates(root, criteriaBuilder, orMap);
        orPredicates.addAll(getSearchParamPredicates(root, criteriaBuilder, searchParam));
        orPredicates.addAll(joinOrPredicates);

        criteriaQuery.select(criteriaBuilder.count(root));

        return setAndOrCriteriaQuery(criteriaQuery, criteriaBuilder, orPredicates, andPredicates);
    }

    /*
     *
     * Private Method
     *
     */

    private static List<Predicate> getSearchParamPredicates(Root root, CriteriaBuilder criteriaBuilder,
                                                            SearchParam searchParam) {
        List<Predicate> orPredicates = null;
        try {
            orPredicates = new ArrayList<Predicate>();

            if (searchParam != null) {
                if (searchParam.getTarget().length > 0 && searchParam.getTarget()[0] != null
                        && searchParam.getKeyword() != null && !"".equals(searchParam.getKeyword())
                        && !"".equals(searchParam.getTarget()[0].trim())) {

                    for (int i = 0; i < searchParam.getTarget().length; i++) {
                        if (!searchParam.getTarget()[i].trim().contains(".")) {
                            orPredicates.add(
                                    criteriaBuilder.like(criteriaBuilder.lower(root.get(searchParam.getTarget()[i].trim()).as(String.class)),
                                            "%" + searchParam.getKeyword().toLowerCase() + "%"));
                        } else {
                            String[] conditions = searchParam.getTarget()[i].trim().split("\\.");
                            orPredicates.add(
                                    criteriaBuilder.like(criteriaBuilder.lower(root.get(conditions[0]).get(conditions[1]).as(String.class)),
                                            "%" + searchParam.getKeyword().toLowerCase() + "%"));
                        }
                    }
                }
            }
        } catch (Exception e) {
            e.getStackTrace();
            LOG.error("getOrPredicates error : " + e.getMessage());
        }
        return orPredicates;
    }

    private static List<Predicate> getPredicates(Root root, CriteriaBuilder criteriaBuilder, Map<String, Object> map) {
        List<Predicate> predicates = null;
        try {
            predicates = new ArrayList<Predicate>();
            for (String key : map.keySet()) {
                if (!"".equals(map.get(key)) && map.get(key) != null) {
//                    if (!key.trim().contains(".")) {
                    String[] keys = key.split(SPLIT_KEY);
                    String[] keyArray = keys[0].trim().split("\\.");
                    if (keys.length == 1) {
                        predicates.add(criteriaBuilder.equal(getExpressionInKeyArray(root, keyArray), map.get(key)));
                    } else {
                        switch (Integer.parseInt(keys[1])) {
                            case EQUAL:
                                predicates.add(criteriaBuilder.equal(getExpressionInKeyArray(root, keyArray), map.get(key)));
                                break;
                            case NOT_EQUAL:
                                predicates.add(criteriaBuilder.notEqual(getExpressionInKeyArray(root, keyArray), map.get(key)));
                                break;
                            case LIKE:
                                predicates.add(criteriaBuilder.like(criteriaBuilder.lower(getExpressionInKeyArray(root, keyArray).as(String.class)), "%" + ((String) map.get(key)).toLowerCase() + "%"));
                                break;
                            case IN_LONG:
                                predicates.add(getExpressionInKeyArray(root, keyArray).in((List<Long>) map.get(key)));
                                break;
                            case IN_STRING:
                                predicates.add(getExpressionInKeyArray(root, keyArray).in((List<String>) map.get(key)));
                                break;
                            case IN_SUBQUERY:
                            	//predicates.add((getExpressionInKeyArray(root, keyArray).in("in subquery not yet").not()));
                                break;   
                                
                            case EXITST_SUBQUERY:
                            	//predicates.add((getExpressionInKeyArray(root, keyArray).in("exists subquery not yet").not()));
                                break;
                            case NOT_IN_LONG:
                            	if(((List<Long>) map.get(key)).size() > 0) {
                            		predicates.add(criteriaBuilder.not(getExpressionInKeyArray(root, keyArray).in((List<Long>) map.get(key))));
                            	}
                                break;
                            case NOT_IN_STRING:
                            	predicates.add((getExpressionInKeyArray(root, keyArray).in((List<String>) map.get(key)).not()));
                                break;
                            case NOT_IN_SUBQUERY:
                            	//predicates.add((getExpressionInKeyArray(root, keyArray).in("not in subquery not yet").not()));
                                break;
                            case NOT_EXITST_SUBQUERY:
                            	//predicates.add((getExpressionInKeyArray(root, keyArray).in("not exists subquery not yet").not()));
                                break;

                            case GREATER_THAN:
                            	predicates.add(criteriaBuilder.greaterThan(getExpressionInKeyArray(root, keyArray),(Date) map.get(key)));
                            	break;
                            case GREATER_THAN_EQUAL:
                            	predicates.add(criteriaBuilder.greaterThanOrEqualTo(getExpressionInKeyArray(root, keyArray),(Date) map.get(key)));
                            	break;
                            case LESS_THAN:
                            	predicates.add(criteriaBuilder.lessThan(getExpressionInKeyArray(root, keyArray),(Date) map.get(key)));
                            	break;
                            case LESS_THAN_EQUAL:
                            	predicates.add(criteriaBuilder.lessThanOrEqualTo(getExpressionInKeyArray(root, keyArray),(Date) map.get(key)));
                            	break;
                            case IS_NULL:
                            	predicates.add(criteriaBuilder.isNull(getExpressionInKeyArray(root, keyArray)));
                            	break;
                            case IS_NOT_NULL:
                            	predicates.add(criteriaBuilder.isNotNull(getExpressionInKeyArray(root, keyArray)));
                            	break;
                            case NUMBER_GREATER_THAN:
                            	predicates.add(criteriaBuilder.greaterThan(getExpressionInKeyArray(root, keyArray),Double.parseDouble(map.get(key).toString())));
                            	break;
                            default:
                            	break;
                        }
                    }
                }
            }
        } catch (
                Exception e) {
            e.getStackTrace();
            LOG.error("getPredicates error : " + e.getMessage());
        }
        return predicates;
    }

    private static CriteriaQuery setAndOrCriteriaQuery(CriteriaQuery criteriaQuery, CriteriaBuilder criteriaBuilder,
                                                       List<Predicate> orPredicates, List<Predicate> andPredicates) {

        if (andPredicates.size() > 0 && orPredicates.size() > 0) {
            criteriaQuery.where(criteriaBuilder.and(andPredicates.toArray(new Predicate[]{})),
                    criteriaBuilder.or(orPredicates.toArray(new Predicate[]{})));
        } else if (andPredicates.size() > 0 && orPredicates.size() <= 0) {
            criteriaQuery.where(criteriaBuilder.and(andPredicates.toArray(new Predicate[]{})));
        } else if (andPredicates.size() <= 0 && orPredicates.size() > 0) {
            criteriaQuery.where(criteriaBuilder.or(orPredicates.toArray(new Predicate[]{})));
        }

        return criteriaQuery;
    }

    private static CriteriaQuery setOrderCriteriaQuery(CriteriaQuery criteriaQuery, CriteriaBuilder criteriaBuilder,
                                                       Root root, SearchParam searchParam) {
        List<Order> orderList = new ArrayList<Order>();
        if (searchParam != null && searchParam.getSort() != null) {
            Iterator<String> keys = searchParam.getSort().keySet().iterator();
            String key = "";
            orderList = new ArrayList<Order>();
            while (keys.hasNext()) {
                key = keys.next();
                String[] keyArray = key.trim().split("\\.");
                if ("desc".equals(searchParam.getSort().get(key))) {
                    orderList.add(criteriaBuilder.desc(getExpressionInKeyArray(root, keyArray)));
                } else {
                    orderList.add(criteriaBuilder.asc(getExpressionInKeyArray(root, keyArray)));
                }
            }
        } else {
            //default 정렬 처리
            orderList.add(criteriaBuilder.asc(root.get("inserted")));
        }
        criteriaQuery.orderBy(orderList);
        return criteriaQuery;
    }

    private static Expression getExpressionInKeyArray(Root root, String[] keyArray) {
        Path path = null;
        for (String key : keyArray) {
            if (path != null) {
                path = path.get(key);
            } else {
                path = root.get(key);
            }
        }
        return path;
    }

}
