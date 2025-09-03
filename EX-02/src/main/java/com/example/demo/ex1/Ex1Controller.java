package com.example.demo.ex1;

import java.util.Date;
import java.util.Map;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.ModelAndView;

import com.example.demo.vo.UserListVO;
import com.example.demo.vo.UserVO;

import lombok.extern.log4j.Log4j2;

@Log4j2
@RequestMapping("/api")
@Controller
public class Ex1Controller {
	
	@GetMapping("/main")
	public void main() {
		
	}
	
	@GetMapping("/sample")
	public ModelAndView sample() {
		ModelAndView mv = new ModelAndView("sample");
		mv.addObject("today", new Date());
		return mv;
	}
	
	// 스프링 커맨드 (객체) : 객체의 필드명과 동일할 경우 자동으로 매칭
	@GetMapping("/ex1")
	public String ex1(@ModelAttribute("user") UserVO user, Model model) {
		log.info(user);
		return "sample";
	}
	
	@PostMapping("/ex1post")
	public String ex1post(UserVO user) {
		log.info(user);
		return "sample";
	}
	
	// 인덱스 배열 객체
//	@GetMapping("/ex2")
//	public String ex2(UserListVO list) {
//		log.info(list);
//		return "sample";
//	}
	
	// request.getParameter() 원시 데이터형 (String, int)
	@GetMapping("/ex3")
	public String ex3(
			@RequestParam String name,
			@RequestParam(required = false, defaultValue = "20") Integer age
	) {
		log.info(name + ":" + age);
		return "sample";
	}
	
	// Map 모든 파라미터
	@GetMapping("/ex4")
	public String ex4(@RequestParam Map<String, Object> map) {
		log.info(map);
		return "sample";
	}
	
	// uri path : express에서 :name. :age 느낌
	@GetMapping("/ex5/{name}/{age}")
	public String ex5(
			@PathVariable String name, 
			@PathVariable Integer age
	) {
		log.info(name + " " + age);
		return "sample";
	}
	
	//첨부파일
	@PostMapping("/ex6")
	public String ex6(UserVO user, MultipartFile pic) {
		log.info(pic.getOriginalFilename());
		log.info(pic.getSize());
		log.info(user);
		return "sample";
	}
}

