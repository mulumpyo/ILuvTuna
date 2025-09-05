package com.example.demo.board.service;

import java.util.List;

public interface BoardService {

	int getTotalCount();
	
	// 게시글 목록 조회
	List<BoardVO> getBoardList(BoardVO board);
	
	// 게시글 단건 조회
	BoardVO getBoardByBno(Long bno);
	
	// 게시글 등록
	boolean addBoard(BoardVO board);
	
	// 게시글 삭제
	boolean removeBoard(Long bno);
}
