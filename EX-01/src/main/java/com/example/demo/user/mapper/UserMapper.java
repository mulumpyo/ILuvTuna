package com.example.demo.user.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import com.example.demo.user.service.RoleDTO;
import com.example.demo.user.service.UserDTO;

@Mapper
public interface UserMapper {
	
	UserDTO getUser(String loginId);
	List<RoleDTO> getRole(Long id);
	
}