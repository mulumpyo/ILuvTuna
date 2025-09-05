package com.example.demo.board.service;

import java.io.File;
import java.util.Date;

import com.example.demo.common.PageDTO;

import lombok.Data;

@Data
public class BoardVO extends PageDTO {
	
	// 필드명
	private Long bno;
	private String title;
	private String content;
	private String writer;
	private Date regdate;
	private Date updatedate;
	private String attach;
	
	
}
