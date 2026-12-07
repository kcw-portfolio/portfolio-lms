package com.chonnam.clu.utils;

import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.github.bohnman.squiggly.Squiggly;
import com.github.bohnman.squiggly.util.SquigglyUtils;

import net.minidev.json.JSONArray;
import net.minidev.json.JSONObject;

public class JsonUtil {
	 
	private static final Logger LOG = LoggerFactory.getLogger(JsonUtil.class);
	
    /**
     * Map을 json으로 변환한다.
     *
     * @param map Map<String, Object>.
     * @return JSONObject.
     */
    public static JSONObject getJsonStringFromMap( Map<String, Object> map )
    {
        JSONObject jsonObject = new JSONObject();
        for( Map.Entry<String, Object> entry : map.entrySet() ) {
            String key = entry.getKey();
            Object value = entry.getValue();
            jsonObject.put(key, value);
        }
        
        return jsonObject;
    }
    
    /**
     * List<Map>을 jsonArray로 변환한다.
     *
     * @param list List<Map<String, Object>>.
     * @return JSONArray.
     */
    public static JSONArray getJsonArrayFromList( List<Map<String, Object>> list )
    {
        JSONArray jsonArray = new JSONArray();
        for( Map<String, Object> map : list ) {
            jsonArray.add( getJsonStringFromMap( map ) );
        }
        
        return jsonArray;
        
    }
    
    /**
     * List<Map>을 jsonString으로 변환한다.
     *
     * @param list List<Map<String, Object>>.
     * @return String.
     */
    public static String getJsonStringFromList( List<Map<String, Object>> list )
    {
        JSONArray jsonArray = getJsonArrayFromList( list );
        return jsonArray.toJSONString();
    }
 
    /**
     * JsonObject를 Map<String, String>으로 변환한다.
     *
     * @param jsonObj JSONObject.
     * @return Map<String, Object>.
     */
    @SuppressWarnings("unchecked")
    public static Map<String, Object> getMapFromJsonObject( JSONObject jsonObj )
    {
        Map<String, Object> map = null;
        
        try {
            
            map = new ObjectMapper().readValue(jsonObj.toJSONString(), Map.class) ;
            
        } catch (JsonParseException e) {
            e.printStackTrace();
        } catch (JsonMappingException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        }
 
        return map;
    }


    /**
     * JsonArray를 List<Map<String, String>>으로 변환한다.
     *
     * @param jsonArray JSONArray.
     * @return List<Map<String, Object>>.
     */
    public static List<Map<String, Object>> getListMapFromJsonArray( JSONArray jsonArray )
    {
        List<Map<String, Object>> list = new ArrayList<Map<String, Object>>();
        
        if( jsonArray != null )
        {
            int jsonSize = jsonArray.size();
            for( int i = 0; i < jsonSize; i++ )
            {
                Map<String, Object> map = JsonUtil.getMapFromJsonObject( ( JSONObject ) jsonArray.get(i) );
                list.add( map );
            }
        }
        
        return list;
    }
    
    //json 데이터 key 유효성 체크
  	public static String getJsonString(org.codehaus.jettison.json.JSONObject json, String key) {
  		String outValue = null;
  		if (json.has(key)) {
  			try {
  				outValue = json.getString(key);
  			} catch (org.codehaus.jettison.json.JSONException e) {
  				e.printStackTrace();
  			}
  		}
  		return outValue;
  	}
  	
  	 
    /**
     * 반환 데이터중 지정 항목만 Return 
     *
     * @param object Object : 대상 객체
     * @param filterStirng String : 반환 항목 리스트
     * @param pageing int : 페이징 사용을  위한 구분자(0:비사 용, 1:사용)
     * @return String
     */
    public static String getFilterJsonString(Object object,String filterStirng, int pageing )
    {
     
    	String jsonString = null;
		ObjectMapper mapper = null;
		String rtnMessage ="";
    	try {
    		if(pageing > 0) {
    			filterStirng = "total,data["+filterStirng+"]";
    		}
    		mapper = Squiggly.init(new ObjectMapper(), filterStirng);
			jsonString = SquigglyUtils.stringify(mapper, object);
			
		} catch (Exception e) {
			e.printStackTrace();
			rtnMessage = "getFilterJsonString error : " + e.getMessage();
			LOG.error(rtnMessage);
		}    	
    	return jsonString;
    }
}

