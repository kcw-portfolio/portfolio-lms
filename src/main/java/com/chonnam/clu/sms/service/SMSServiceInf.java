package com.chonnam.clu.sms.service;


import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.HashMap;

import com.chonnam.clu.sms.model.SMSTemplate;

public interface SMSServiceInf {

    String getQuery(HashMap<String, String> params) throws UnsupportedEncodingException;
    Boolean sendSMS(SMSTemplate smsTemplate, Integer type, Integer mode) throws IOException;
    Boolean sendSMS2(SMSTemplate smsTemplate, Integer type, Integer mode) throws IOException;
    Boolean sendNewPassword(SMSTemplate smsTemplate) throws IOException;
}