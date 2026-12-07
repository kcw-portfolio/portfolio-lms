package com.chonnam.clu.utils;

import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class SearchParameterSet {
private static final Logger LOG = LogManager.getLogger(SearchParameterSet.class);
	
	//parameter 셋팅
	public SearchParam setParams(Map<String, String> parameters,String sortColName) {
		SearchParam searchParam = new SearchParam();
		Map<String,String> sort = new LinkedHashMap<>();
		HashMap<String,String> defaultSort = new HashMap<String,String>();
		String[] defaultTarget = new String[1];
		searchParam.setPage("1");					//기본 페이지 설정
		defaultTarget[0]= "id";						//기본 Target 값
		try {
			if(sortColName != null && !"".equals(sortColName)) {
				defaultSort.put(sortColName, "asc");			//기본 Sort 값
				defaultTarget[0]= sortColName;
			} else {
				defaultSort.put("inserted", "desc");			//기본 Sort 값
			}
			searchParam.setSort(defaultSort);				//기본 Sort 설정
			searchParam.setTarget(defaultTarget);			//기본 Target 설정
			searchParam.setKeyword("");						//기본 keyword 설정
			Iterator<String> mapIter = parameters.keySet().iterator();
			while (mapIter.hasNext()) {
				String key = mapIter.next();
				switch (key) {
					case "limit":
						searchParam.setLimit((String) parameters.get(key));
						break;
					case "page":
						searchParam.setPage((String) parameters.get(key));
						break;
					case "sort":
						String[] arraySort = ((String) parameters.get(key)).trim().split(",");
						for (String temp: arraySort) {
							String[] tempSplit = (temp).trim().split(":");
							if(tempSplit.length == 2) {
								sort.put(tempSplit[0].trim(), tempSplit[1].trim());
							} else {
								sort.put(tempSplit[0].trim(), "asc");
							}
						}
						searchParam.setSort(sort);
						break;
					case "target":
						String[] arrayTarget = ((String)parameters.get(key)).split(",");
						searchParam.setTarget(arrayTarget);
						break;
					case "keyword":
						searchParam.setKeyword((String) parameters.get(key));
						break;
					case "path":
						String[] arrayPath = ((String)parameters.get(key)).split("/");
						searchParam.setPath(arrayPath);					
						break;
					case "filter":
						searchParam.setFilter((String) parameters.get(key));
						break;
					default:
						break;
				}
			}


			Iterator<String> keys = searchParam.getSort().keySet().iterator();
			String key ="";
			while( keys.hasNext() ){
				key = keys.next();
			}

			String targetList = "";
			for (int i = 0; i < searchParam.getTarget().length; i++) {
				targetList +=(searchParam.getTarget()[i] + (i < searchParam.getTarget().length-1 ? "|":""));
			}

			LOG.debug("setParams Params : [limit="+searchParam.getLimit()+",  "
					+ "page="+searchParam.getPage()+",  "
					+ "sortColName="+key+",  "
					+ "sortDirection="+searchParam.getSort().get(key) + ",  "
					+ "target="+targetList + ",  "
					+ "keyword="+searchParam.getKeyword()+"], "
					+ "path="+searchParam.getPath() + ", " 
					+ "filter="+searchParam.getFilter());



		} catch (Exception e) {
			// TODO: handle exception
			LOG.debug(e.getMessage());
		}
		return searchParam;
	}

	public SearchParam setParams(Map<String, String> parameters,String sortColName, String defaultOrderString) {
		SearchParam searchParam = new SearchParam();
		Map<String,String> sort = new LinkedHashMap<>();
		String[] defaultTarget = new String[1];
		searchParam.setPage("1");					//기본 페이지 설정
		defaultTarget[0]= "id";						//기본 Target 값
		try {
			if(sortColName != null && !"".equals(sortColName)) {
				defaultTarget[0]= sortColName;
			}
			searchParam.setTarget(defaultTarget);			//기본 Target 설정
			searchParam.setKeyword("");						//기본 keyword 설정
			if(!parameters.containsKey("sort")){
				if(defaultOrderString != null || !defaultOrderString.equals(""))
					parameters.put("sort", defaultOrderString);
			}
			Iterator<String> mapIter = parameters.keySet().iterator();
			while (mapIter.hasNext()) {
				String key = mapIter.next();
				switch (key) {
					case "limit":
						searchParam.setLimit((String) parameters.get(key));
						break;
					case "page":
						searchParam.setPage((String) parameters.get(key));
						break;
					case "sort":
						String[] arraySort = ((String) parameters.get(key)).trim().split(",");
						for (String temp: arraySort) {
							String[] tempSplit = (temp).trim().split(":");
							if(tempSplit.length == 2) {
								sort.put(tempSplit[0].trim(), tempSplit[1].trim());
							} else {
								sort.put(tempSplit[0].trim(), "asc");
							}
						}
						searchParam.setSort(sort);
						break;
					case "target":
						String[] arrayTarget = ((String)parameters.get(key)).split(",");
						searchParam.setTarget(arrayTarget);
						break;
					case "keyword":
						searchParam.setKeyword((String) parameters.get(key));
						break;
					case "path":
						String[] arrayPath = ((String)parameters.get(key)).split("/");
						searchParam.setPath(arrayPath);
						break;
					case "filter":
						searchParam.setFilter((String) parameters.get(key));
						break;
					default:
						break;
				}
			}


			Iterator<String> keys = searchParam.getSort().keySet().iterator();
			String key ="";
			while( keys.hasNext() ){
				key = keys.next();
			}

			String targetList = "";
			for (int i = 0; i < searchParam.getTarget().length; i++) {
				targetList +=(searchParam.getTarget()[i] + (i < searchParam.getTarget().length-1 ? "|":""));
			}

			LOG.debug("setParams Params : [limit="+searchParam.getLimit()+",  "
					+ "page="+searchParam.getPage()+",  "
					+ "sortColName="+key+",  "
					+ "sortDirection="+searchParam.getSort().get(key) + ",  "
					+ "target="+targetList + ",  "
					+ "keyword="+searchParam.getKeyword()+"], "
					+ "path="+searchParam.getPath() + ", "
					+ "filter="+searchParam.getFilter());



		} catch (Exception e) {
			// TODO: handle exception
			LOG.debug(e.getMessage());
		}
		return searchParam;
	}



	public SearchParam setParams1(Map<String, String> parameters, String sortColName) {

		SearchParam searchParam = new SearchParam();


		HashMap<String,String> sort = new HashMap<String,String>();
		HashMap<String,String> defaultSort = new HashMap<String,String>();
		String[] defaultTarget = new String[1];
		searchParam.setPage("1");					//기본 페이지 설정
		defaultTarget[0]= "id";						//기본 Target 값

		try {
			if(sortColName != null && !"".equals(sortColName)) {
				defaultSort.put(sortColName, "asc");			//기본 Sort 값
				defaultTarget[0]= sortColName;
			} else {
				defaultSort.put("seq", "desc");			//기본 Sort 값
			}
			searchParam.setSort(defaultSort);				//기본 Sort 설정
			searchParam.setTarget(defaultTarget);			//기본 Target 설정
			searchParam.setKeyword("");						//기본 keyword 설정

			Iterator<String> mapIter = parameters.keySet().iterator();
			while (mapIter.hasNext()) {
				String key = mapIter.next();
				switch (key) {

					case "limit":
						searchParam.setLimit((String) parameters.get(key));
						break;

					case "page":
						searchParam.setPage((String) parameters.get(key));
						break;

					case "sort":
						String[] arraySort = ((String) parameters.get(key)).split(":");
						sort.put(arraySort[0].trim(), arraySort[1].trim());
						searchParam.setSort(sort);
						break;

					case "target":
						String[] arrayTarget = ((String)parameters.get(key)).split(",");
						searchParam.setTarget(arrayTarget);
						break;

					case "keyword":
						searchParam.setKeyword((String) parameters.get(key));
						break;

					default:
						break;
				}
			}

			Iterator<String> keys = searchParam.getSort().keySet().iterator();
			String key ="";
			while( keys.hasNext() ){
				key = keys.next();
			}

			String targetList = "";
			for (int i = 0; i < searchParam.getTarget().length; i++) {
				targetList +=(searchParam.getTarget()[i] + (i < searchParam.getTarget().length-1 ? "|":""));
			}

			LOG.debug("setParams Params : [limit="+searchParam.getLimit()+",  "
					+ "page="+searchParam.getPage()+",  "
					+ "sortColName="+key+",  "
					+ "sortDirection="+searchParam.getSort().get(key) + ",  "
					+ "target="+targetList + ",  "
					+ "keyword="+searchParam.getKeyword()+"]");
		} catch (Exception e) {
			// TODO: handle exception
			LOG.debug(e.getMessage());
		}
		return searchParam;
	}
	
	
	public SearchParam setParams2(Map<String, String> parameters, String sortColName) {

		SearchParam searchParam = new SearchParam();


		HashMap<String,String> sort = new HashMap<String,String>();
		HashMap<String,String> defaultSort = new HashMap<String,String>();
		String[] defaultTarget = new String[1];
		searchParam.setPage("1");					//기본 페이지 설정
		defaultTarget[0]= "id";						//기본 Target 값

		try {
			if(sortColName != null && !"".equals(sortColName)) {
				defaultSort.put(sortColName, "asc");			//기본 Sort 값
				defaultTarget[0]= sortColName;
			} else {
				defaultSort.put("seq", "desc");			//기본 Sort 값
			}
			searchParam.setSort(defaultSort);				//기본 Sort 설정
			searchParam.setTarget(defaultTarget);			//기본 Target 설정
			searchParam.setKeyword("");						//기본 keyword 설정

			Iterator<String> mapIter = parameters.keySet().iterator();
			while (mapIter.hasNext()) {
				String key = mapIter.next();
				switch (key) {

					case "limit":
						searchParam.setLimit((String) parameters.get(key));
						break;

					case "page":
						searchParam.setPage((String) parameters.get(key));
						break;

					case "sort":
						String[] arraySort = ((String) parameters.get(key)).split(",");
						sort.put(arraySort[0].trim(), arraySort[1].trim());
						searchParam.setSort(sort);
						break;

					case "target":
						String[] arrayTarget = ((String)parameters.get(key)).split(",");
						searchParam.setTarget(arrayTarget);
						break;

					case "keyword":
						searchParam.setKeyword((String) parameters.get(key));
						break;

					default:
						break;
				}
			}

			Iterator<String> keys = searchParam.getSort().keySet().iterator();
			String key ="";
			while( keys.hasNext() ){
				key = keys.next();
			}

			String targetList = "";
			for (int i = 0; i < searchParam.getTarget().length; i++) {
				targetList +=(searchParam.getTarget()[i] + (i < searchParam.getTarget().length-1 ? "|":""));
			}

			LOG.debug("setParams Params : [limit="+searchParam.getLimit()+",  "
					+ "page="+searchParam.getPage()+",  "
					+ "sortColName="+key+",  "
					+ "sortDirection="+searchParam.getSort().get(key) + ",  "
					+ "target="+targetList + ",  "
					+ "keyword="+searchParam.getKeyword()+"]");
		} catch (Exception e) {
			// TODO: handle exception
			LOG.debug(e.getMessage());
		}
		return searchParam;
	}

}
