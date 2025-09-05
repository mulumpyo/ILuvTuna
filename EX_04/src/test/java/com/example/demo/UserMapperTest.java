package com.example.demo;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.example.demo.user.mapper.UserMapper;
import com.example.demo.user.service.UserDTO;
import com.example.demo.user.service.UserService;

import lombok.extern.log4j.Log4j2;

@SpringBootTest
@Log4j2
public class UserMapperTest {
	
	@Autowired
	UserMapper userMapper;
	
	@Autowired
	UserService userService; 
	
//	@Test
	public void getUser() {
		UserDTO dto = userMapper.getUser("user");
		log.info(dto);
	}
	
	@Test
	public void getUserService() {
		UserDTO dto = userService.getUser("user");
		log.info(dto);
	}
	
}
