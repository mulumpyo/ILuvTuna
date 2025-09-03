package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller // 라우터
public class HomeController {
	
	@Autowired
	Animal animal;
	
	@PostMapping
	@PutMapping
	
	@GetMapping("/")
	@ResponseBody
	public String home() {
		animal.sound();
		return "<h1>떡볶이각?</h1><br /><h5>배고프다.</h5>";
	}
	
	@GetMapping("/main")
	public String main() {
		return "main";
	}
}
