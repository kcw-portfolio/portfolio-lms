package com.chonnam.clu.sms.model;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import javax.persistence.*;
import java.util.ArrayList;

@Getter
@Setter
@NoArgsConstructor
public class SMSTemplate {
    private String sender;
	private String users;		//다중

    @Column(nullable = true)
    private String destination;

    private String body;
    private String name;

    @Column(nullable = true)
    private String msg_type;

    @Column(nullable = true)
    private String subject;

    @Column(nullable = true)
    private String rdate;

    @Column(nullable = true)
    private String rtime;

    @Column(nullable = true)
    private String testmode_yn;

    @Column(nullable = true)
    private String image;

    private ArrayList<String> receivers = new ArrayList<>();
    private ArrayList<String> destinations = new ArrayList<>();

    public void setReceiver(String number) {
    	this.users = number;
    }

	public SMSTemplate setReceiver(String number, String user) {
        this.receivers.add(number);
        this.destinations.add(number + "|" + user);
        return this;
    }

	public String getUsers() {
    	if(getDestination().length() != 0)
			return String.join(",", this.receivers);
    	else
    		return users;
	}

	public String getDestination() {
		return String.join(",", this.destinations);
	}
}
