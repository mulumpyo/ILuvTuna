package com.example.demo.user.service.impl;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.example.demo.user.mapper.UserMapper;
import com.example.demo.user.service.CustomUserDetail;
import com.example.demo.user.service.UserDTO;
import com.example.demo.user.service.UserService;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Service
public class UserServiceImpl implements UserService, UserDetailsService {

	private final UserMapper userMapper;
	
	@Override
	public UserDTO getUser(String loginId) {
		// TODO Auto-generated method stub
		return userMapper.getUser(loginId);
	}

	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		
		UserDTO user = userMapper.getUser(username);
		
		if(user == null) {
			throw new UsernameNotFoundException("not found id");
		}
		
		return new CustomUserDetail(user);
	}
	

}
