package com.chonnam.clu.sms.service;


import static java.util.Objects.nonNull;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.UnsupportedEncodingException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chonnam.clu.program.models.Setting;
import com.chonnam.clu.program.models.StaffContact;
import com.chonnam.clu.program.models.Student;
import com.chonnam.clu.program.repositories.SettingRepository;
import com.chonnam.clu.program.repositories.StaffContactRepository;
import com.chonnam.clu.program.repositories.StudentRepository;
import com.chonnam.clu.sms.model.SMSTemplate;

@Service
public class SMSSerivce implements SMSServiceInf{
    private static Logger LOG = LogManager.getLogger(SMSSerivce.class);

    private static SMSTemplate smsTemplate;

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private StaffContactRepository staffContactRepository;

    @Autowired
    private SettingRepository settingRepository;

    @Override
    public String getQuery(HashMap<String, String> params) throws UnsupportedEncodingException {
        StringBuilder result = new StringBuilder();
        boolean first = true;

        for(Map.Entry<String, String> entry : params.entrySet()){
            if (nonNull(entry.getValue())) {
                if (first)
                    first = false;
                else
                    result.append("&");

                result.append(URLEncoder.encode(entry.getKey(), "UTF-8"));
                result.append("=");
                result.append(URLEncoder.encode(entry.getValue(), "UTF-8"));
            }
        }

        LOG.debug("keyval : " + result.toString());

        return result.toString();
    }

    //type(0 : 사용자 seq 목록, 1 : 사용자 전화번호 목록)
    //mode(0:정상 모드 , 1:test 모드)
    @Override
    public Boolean sendSMS(SMSTemplate smsTemplate, Integer type, Integer mode) throws IOException {
        try {

            //메세지 전송 데이터 Parameter 셋팅 Start--------------------------------------------------
            //문자 기본 정보 가져오기
            String sender = "";
            Setting setting = settingRepository.findBySeq(2L);
            if(setting != null && setting.getAttribute4()!= null && !"".equals(setting.getAttribute4())) {
                sender = setting.getAttribute4();
            }
            HashMap<String, String> getParams = new HashMap<>();
            URL url = new URL("https://apis.aligo.in/send/"); // 호출할 url
            String key = "xljas6f3xqsxdautpft41llnfv9r9z81";
            String user_id = "imrbiz01";

            smsTemplate.setSender(sender);	//임시고정 나중에 DB select 처리
            getParams.put("key", key);
            getParams.put("user_id", user_id);
            getParams.put("sender", smsTemplate.getSender());
            String userPhones = smsTemplate.getUsers();

            //user seq 목록
            if(type == 0) {

                /* 사용자 seq 정보 Phone 정보로 변환  */
                String userSeqs[] = smsTemplate.getUsers().split(",");
                List<String> userPhoneList= new ArrayList<String>();
                for (int i = 0; i < userSeqs.length; i++) {
                    Student student = studentRepository.getOne(Long.parseLong(userSeqs[i]));
                    if(student != null && student.getPhone() != null && !"".equals(student.getPhone()) && student.getUseClass() != 0){
                        userPhoneList.add(student.getPhone().replace("-",""));
                    }
                }
                userPhones = String.join("," , userPhoneList);
                //Phone 목록
            } else {
                userPhones = smsTemplate.getUsers();
            }
            LOG.debug("userPhones : " + userPhones);
            //정상 모드 아니면
            if(mode !=0) return true;

            getParams.put("receiver", userPhones);
            getParams.put("msg", smsTemplate.getBody());
            if (smsTemplate.getDestination().length() != 0)
                getParams.put("destination", smsTemplate.getDestination());
            getParams.put("msg_type", smsTemplate.getMsg_type());
            getParams.put("title", smsTemplate.getSubject());
            getParams.put("rdate", smsTemplate.getRdate());
            getParams.put("rtime", smsTemplate.getRtime());
            if(smsTemplate.getTestmode_yn() == null) {
                smsTemplate.setTestmode_yn("N");		//테스트 전송 아님으로 처리
            }
            getParams.put("testmode_yn", smsTemplate.getTestmode_yn());
            getParams.put("image", smsTemplate.getImage());
            //메세지 전송 데이터 Parameter 셋팅 End--------------------------------------------------

            //메세지 전송 Start--------------------------------------------------
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("POST");
            conn.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");
            conn.setDoOutput(true);
            LOG.debug("getQuery : " + getParams);
            OutputStream os = conn.getOutputStream();
            BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(os, "UTF-8"));
            writer.write(getQuery(getParams));
            writer.flush();
            writer.close();
            os.close();

            BufferedReader in = new BufferedReader(new InputStreamReader(conn.getInputStream(), "euc-kr"));

            String inputLine;
            while ((inputLine = in.readLine()) != null) { // response 출력
                LOG.debug(inputLine);
            }

            in.close();
            //메세지 전송 End--------------------------------------------------
            return true;
        } catch (RuntimeException e) {
            e.printStackTrace();
            return false;
        }
    }

    //연락망 sms 보내기
    //type(0 : 사용자 seq 목록, 1 : 사용자 전화번호 목록)
    //mode(0:정상 모드 , 1:test 모드)
    @Override
    public Boolean sendSMS2(SMSTemplate smsTemplate, Integer type, Integer mode) throws IOException {
        try {

            //메세지 전송 데이터 Parameter 셋팅 Start--------------------------------------------------
            //문자 기본 정보 가져오기
            String sender = "";
            Setting setting = settingRepository.findBySeq(2L);
            if(setting != null && setting.getAttribute4()!= null && !"".equals(setting.getAttribute4())) {
                sender = setting.getAttribute4();
            }
            HashMap<String, String> getParams = new HashMap<>();
            URL url = new URL("https://apis.aligo.in/send/"); // 호출할 url
            String key = "xljas6f3xqsxdautpft41llnfv9r9z81";
            String user_id = "imrbiz01";

            smsTemplate.setSender(sender);	//임시고정 나중에 DB select 처리
            getParams.put("key", key);
            getParams.put("user_id", user_id);
            getParams.put("sender", smsTemplate.getSender());
            String userPhones = smsTemplate.getUsers();

            //user seq 목록
            if(type == 0) {
                /* 사용자 seq 정보 Phone 정보로 변환  */
                String userSeqs[] = smsTemplate.getUsers().split(",");
                List<String> userPhoneList= new ArrayList<String>();
                for (int i = 0; i < userSeqs.length; i++) {
//            	Student student = studentRepository.getOne(Long.parseLong(userSeqs[i]));
                    StaffContact staffContact = staffContactRepository.getOne(Long.parseLong(userSeqs[i]));
                    if(staffContact != null && staffContact.getMobile() != null && !"".equals(staffContact.getMobile())){
                        userPhoneList.add(staffContact.getMobile().replace("-",""));
                    }
                }
                userPhones = String.join("," , userPhoneList);

                //Phone 목록
            } else {
                userPhones = smsTemplate.getUsers();
            }

            LOG.debug("userPhones : " + userPhones);
            //정상 모드 아니면
            if(mode !=0) return true;
            getParams.put("receiver", userPhones);
            getParams.put("msg", smsTemplate.getBody());
            if (smsTemplate.getDestination().length() != 0)
                getParams.put("destination", smsTemplate.getDestination());
            getParams.put("msg_type", smsTemplate.getMsg_type());
            getParams.put("title", smsTemplate.getSubject());
            getParams.put("rdate", smsTemplate.getRdate());
            getParams.put("rtime", smsTemplate.getRtime());
            if(smsTemplate.getTestmode_yn() == null) {
                smsTemplate.setTestmode_yn("N");		//테스트 전송 아님으로 처리
            }
            getParams.put("testmode_yn", smsTemplate.getTestmode_yn());
            getParams.put("image", smsTemplate.getImage());
            //메세지 전송 데이터 Parameter 셋팅 End--------------------------------------------------

            //메세지 전송 Start--------------------------------------------------
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("POST");
            conn.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");
            conn.setDoOutput(true);
            LOG.debug("getQuery : " + getParams);
            OutputStream os = conn.getOutputStream();
            BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(os, "UTF-8"));
            writer.write(getQuery(getParams));
            writer.flush();
            writer.close();
            os.close();

            BufferedReader in = new BufferedReader(new InputStreamReader(conn.getInputStream(), "euc-kr"));

            String inputLine;
            while ((inputLine = in.readLine()) != null) { // response 출력
                LOG.debug(inputLine);
            }

            in.close();
            //메세지 전송 End--------------------------------------------------
            return true;
        } catch (RuntimeException e) {
            e.printStackTrace();
            return false;
        }
    }

//    @Override
////    public Boolean sendSMS(SMSTemplate smsTemplate) throws IOException {
////        //type(0 : 사용자 seq 목록, 1 : 사용자 전화번호 목록)
////        //mode(0:정상 모드 , 1:test 모드)
////        @Override
////        public Boolean sendSMS(SMSTemplate smsTemplate, Integer type, Integer mode) throws IOException {
////            try {
////
////                //메세지 전송 데이터 Parameter 셋팅 Start--------------------------------------------------
////                //문자 기본 정보 가져오기
////                String sender = "";
////                Setting setting = settingRepository.findBySeq(2L);
////                if(setting != null && setting.getAttribute4()!= null && !"".equals(setting.getAttribute4())) {
////                    sender = setting.getAttribute4();
////                }
////                HashMap<String, String> getParams = new HashMap<>();
////                URL url = new URL("https://apis.aligo.in/send/"); // 호출할 url
////                String key = "xljas6f3xqsxdautpft41llnfv9r9z81";
////                String user_id = "imrbiz01";
////
////                smsTemplate.setSender(sender);	//임시고정 나중에 DB select 처리
////                getParams.put("key", key);
////                getParams.put("user_id", user_id);
////                getParams.put("sender", smsTemplate.getSender());
////                String userPhones = smsTemplate.getUsers();
////
////                //user seq 목록
////                if(type == 0) {
////
////                    /* 사용자 seq 정보 Phone 정보로 변환  */
////                    String userSeqs[] = smsTemplate.getUsers().split(",");
////                    List<String> userPhoneList= new ArrayList<String>();
////                    for (int i = 0; i < userSeqs.length; i++) {
////                        Student student = studentRepository.getOne(Long.parseLong(userSeqs[i]));
////                        if(student != null && student.getPhone() != null && !"".equals(student.getPhone())){
////                            userPhoneList.add(student.getPhone().replace("-",""));
////                        }
////                    }
////                    userPhones = String.join("," , userPhoneList);
////                    //Phone 목록
////                } else {
////                    userPhones = smsTemplate.getUsers();
////                }
////                LOG.debug("userPhones : " + userPhones);
////                //정상 모드 아니면
////                if(mode !=0) return true;
////
////                getParams.put("receiver", userPhones);
////                getParams.put("msg", smsTemplate.getBody());
////                if (smsTemplate.getDestination().length() != 0)
////                    getParams.put("destination", smsTemplate.getDestination());
////                getParams.put("msg_type", smsTemplate.getMsg_type());
////                getParams.put("title", smsTemplate.getSubject());
////                getParams.put("rdate", smsTemplate.getRdate());
////                getParams.put("rtime", smsTemplate.getRtime());
////                if(smsTemplate.getTestmode_yn() == null) {
////                    smsTemplate.setTestmode_yn("N");		//테스트 전송 아님으로 처리
////                }
////                getParams.put("testmode_yn", smsTemplate.getTestmode_yn());
////                getParams.put("image", smsTemplate.getImage());
////                //메세지 전송 데이터 Parameter 셋팅 End--------------------------------------------------
////
////                //메세지 전송 Start--------------------------------------------------
////                HttpURLConnection conn = (HttpURLConnection) url.openConnection();
////                conn.setRequestMethod("POST");
////                conn.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");
////                conn.setDoOutput(true);
////                LOG.debug("getQuery : " + getParams);
////                OutputStream os = conn.getOutputStream();
////                BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(os, "UTF-8"));
////                writer.write(getQuery(getParams));
////                writer.flush();
////                writer.close();
////                os.close();
////
////                BufferedReader in = new BufferedReader(new InputStreamReader(conn.getInputStream(), "euc-kr"));
////
////                String inputLine;
////                while ((inputLine = in.readLine()) != null) { // response 출력
////                    LOG.debug(inputLine);
////                }
////
////                in.close();
////                //메세지 전송 End--------------------------------------------------
////                return true;
////            } catch (RuntimeException e) {
////                e.printStackTrace();
////                return false;
////            }
////        }
////    }

    @Override
    public Boolean sendNewPassword(SMSTemplate smsTemplate) throws IOException {
        try {

            //메세지 전송 데이터 Parameter 셋팅 Start--------------------------------------------------
            //문자 기본 정보 가져오기
            String sender = "";
            Setting setting = settingRepository.findBySeq(2L);
            if(setting != null && setting.getAttribute4()!= null && !"".equals(setting.getAttribute4())) {
                sender = setting.getAttribute4();
            }
            HashMap<String, String> getParams = new HashMap<>();
            URL url = new URL("https://apis.aligo.in/send/"); // 호출할 url
            String key = "xljas6f3xqsxdautpft41llnfv9r9z81";
            String user_id = "imrbiz01";

            smsTemplate.setSender(sender);	//임시고정 나중에 DB select 처리
            getParams.put("key", key);
            getParams.put("user_id", user_id);
            getParams.put("sender", smsTemplate.getSender());
            String userPhones = smsTemplate.getUsers();

            LOG.debug("userPhones : " + smsTemplate.getSender());
            getParams.put("receiver", smsTemplate.getUsers());
            getParams.put("msg", smsTemplate.getBody());
            if (smsTemplate.getDestination().length() != 0)
                getParams.put("destination", smsTemplate.getDestination());
            getParams.put("msg_type", smsTemplate.getMsg_type());
            getParams.put("title", smsTemplate.getSubject());
            getParams.put("rdate", smsTemplate.getRdate());
            getParams.put("rtime", smsTemplate.getRtime());
            if(smsTemplate.getTestmode_yn() == null) {
                smsTemplate.setTestmode_yn("N");		//테스트 전송 아님으로 처리
            }
            getParams.put("testmode_yn", smsTemplate.getTestmode_yn());
            getParams.put("image", smsTemplate.getImage());
            //메세지 전송 데이터 Parameter 셋팅 End--------------------------------------------------

            //메세지 전송 Start--------------------------------------------------
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("POST");
            conn.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");
            conn.setDoOutput(true);
            LOG.debug("getQuery : " + getParams);
            OutputStream os = conn.getOutputStream();
            BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(os, "UTF-8"));
            writer.write(getQuery(getParams));
            writer.flush();
            writer.close();
            os.close();

            BufferedReader in = new BufferedReader(new InputStreamReader(conn.getInputStream(), "euc-kr"));

            String inputLine;
            while ((inputLine = in.readLine()) != null) { // response 출력
                LOG.debug(inputLine);
            }

            in.close();
            //메세지 전송 End--------------------------------------------------
            return true;
        } catch (RuntimeException e) {
            e.printStackTrace();
            return false;
        }
    }
}