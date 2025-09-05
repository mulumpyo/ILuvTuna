package com.example.demo;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.example.demo.board.service.BoardService;
import com.example.demo.board.service.BoardVO;

import lombok.extern.log4j.Log4j2;

@Log4j2
@SpringBootTest
public class BoardServiceTest {

	@Autowired
	BoardService svc;
	
	@Test
	public void svcTest() {
		
		BoardVO board = new BoardVO();
		board.setTitle("제목");
		board.setContent("내영");
		board.setWriter("작성자");
		
		log.info(svc.addBoard(board));
	}
	
}
