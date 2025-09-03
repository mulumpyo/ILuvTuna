package com.example.demo.board.service;

import java.util.List;

public interface BoardService {

	// 게시글 목록 조회
	List<BoardVO> getBoardList(BoardVO board);
	
	// 게시글 단건 조회
	BoardVO getBoardByBno(Long bno);
}
