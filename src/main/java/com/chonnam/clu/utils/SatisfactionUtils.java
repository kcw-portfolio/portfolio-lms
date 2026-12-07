package com.chonnam.clu.utils;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.codehaus.jettison.json.JSONArray;
import org.codehaus.jettison.json.JSONException;
import org.codehaus.jettison.json.JSONObject;

public class SatisfactionUtils {

	private final static Logger LOG = LogManager.getLogger(SatisfactionUtils.class);
	
	//프로그램 내 만족도 템플릿json 데이터의 항목 수 반환
    public static Integer getSatisfationListCount(String templateJosnpSatisfaction) {
    	Integer count = 5;		//default(5 항목)
    	JSONObject jsonObjectSatisfactionTemplate = null;
    	try {
    		jsonObjectSatisfactionTemplate = new JSONObject(templateJosnpSatisfaction);
			if(JsonUtil.getJsonString(jsonObjectSatisfactionTemplate, "satisfactionTemplateDetails")!= null) {
				JSONArray jsonArraySatisfactionTemplateList = (JSONArray) jsonObjectSatisfactionTemplate.get("satisfactionTemplateDetails");
				count = jsonArraySatisfactionTemplateList.length();				
			}
		} catch (JSONException e) {
			e.printStackTrace();
			LOG.error("error : " + e.getMessage());
		}
    	
    	return count;
    }
    
}
