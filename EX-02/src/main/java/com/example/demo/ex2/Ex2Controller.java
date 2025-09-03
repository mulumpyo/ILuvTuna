package com.example.demo.ex2;

import java.util.Arrays;
import java.util.Date;
import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.reactive.function.client.WebClient;

import com.example.demo.vo.UserVO;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.log4j.Log4j2;

@Tag(name = "회원관리 API", description = "게임사이트 회원 가입")
@Log4j2
@RestController // @Controller + @ResponseBody
public class Ex2Controller {

	@Tag(name = "회원관리 API")
	@Operation(summary = "회원조회")
	// UserVO 단건조회
	@GetMapping("/rest1")
	public UserVO getMethodName() {
		
		return new UserVO(
				"홍길", 
				20,
				new Date(), 
				Arrays.asList("운동", "게임")
		);
		
	}
	
	@Tag(name = "회원관리 API")
	@Operation(summary = "회원단건조회")
	@GetMapping("/rest2") // json 스트링은 get 방식은 x
	public UserVO rest2(@ModelAttribute("user") UserVO user) {
		
		return user;
		
	}
	
	@Tag(name = "회원관리 API")
	@PostMapping("/rest3") // @RequestBody json string 형태로 받아옴
	public UserVO rest3(@RequestBody UserVO user) {

		return user;
		
	}
	
	@Tag(name = "회원관리 API")
	@GetMapping("/rest4")
	public Map rest4() {
		RestTemplate rt = new RestTemplate();
		String uri = "https://jsonplaceholder.typicode.com/todos/1";
		return rt.getForObject(uri, Map.class);
	}
	
	@Tag(name = "회원관리 API")
	@GetMapping("/rest5")
	public String getPost() {
		WebClient wc = WebClient.create();
		String res = wc
				.get()
				.uri("https://jsonplaceholder.typicode.com/posts/1")
				.retrieve()
				.bodyToMono(String.class)
				.block();
		return res;
	}
}
