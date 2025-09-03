package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

@Component
@Scope("singleton")
//@AllArgsConstructor
@RequiredArgsConstructor
@Lazy
public class SamsungTV implements TV  {
	
//	@Autowired
	final Speaker speaker;
	
//	public SamsungTV(Speaker speaker) {
//		this.speaker = speaker;
//	}
	
//	@Autowired
//	public void setSpeaker(Speaker speaker) {
//		this.speaker = speaker;
//	}

	@Override
	public void powerOn() {
		System.out.println("삼성 TV--전원 on");
	}

	@Override
	public void powerOff() {
		System.out.println("삼성 TV--전원 off");
	}
	
	@Override
	public void volumeUp() {
		speaker.volumeUp();
	}
	
	@Override
	public void volumeDown() {
		speaker.volumeDown();
	}
}