package com.example.demo.vo;

import java.util.Date;
import java.util.List;

import org.springframework.format.annotation.DateTimeFormat;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Schema(description = "회원정보")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserVO {
	
//	@JsonProperty("username")
	@Schema(description = "회원 이름")
	private String name;
	
//	@JsonIgnore
	@Schema(description = "회원 나이")
	private int age;
	
	@Schema(description = "가입 일자")
	@DateTimeFormat(pattern = "yyyy-MM-dd hh:mm")
	@JsonFormat(pattern = "yyyy-MM")
	private Date wdate;
	
	@Schema(description = "관심 분야")
	List<String> hobby;
}
