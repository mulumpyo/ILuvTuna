package com.example.demo.security;

import java.io.IOException;

import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.web.access.AccessDeniedHandler;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class CustomAccessDeniedHandler implements AccessDeniedHandler {

	@Override
	public void handle(
				HttpServletRequest req,
				HttpServletResponse res,
				AccessDeniedException accessDeniedException
	) throws IOException, ServletException {
		
		res.setContentType("text/html; charset=utf-8");
		res.getWriter().append(
				"<script>"
				+ "alert('접근 권한 없음');"
				+ "location.href='/';"
				+ "</script>"
		);
	}
	
}
