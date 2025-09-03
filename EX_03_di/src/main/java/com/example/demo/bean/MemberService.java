package com.example.demo.bean;

import org.springframework.stereotype.Component;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@Data
public class MemberService {
	
	MemberMapper memberMapper;
	
	public void print() {
		System.out.println(memberMapper + " 서비스 호출");
	}
}
