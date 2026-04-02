package com.kh.chap04.model.vo;

import java.io.Serializable;

public class Message implements Serializable{

	private String name;
	private String to;
	
	public Message(String name, String to) {
		super();
		this.name = name;
		this.to = to;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getTo() {
		return to;
	}
	public void setTo(String to) {
		this.to = to;
	}
	@Override
	public String toString() {
		return "Message [name=" + name + ", to=" + to + "]";
	}
	
	
}
