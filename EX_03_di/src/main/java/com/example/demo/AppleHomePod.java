package com.example.demo;

import org.springframework.stereotype.Component;

@Component
public class AppleHomePod implements Speaker {

	public AppleHomePod() {
		System.out.println("Apple HomePod 생성");
	}

	@Override
	public void volumeUp() {
		System.out.println("Apple Speaker 소리 올림");
	}

	@Override
	public void volumeDown() {
		System.out.println("Apple Speaker 소리 내림");
	}
	
}
