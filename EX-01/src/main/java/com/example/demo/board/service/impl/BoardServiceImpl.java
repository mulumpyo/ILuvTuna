package com.example.demo.board.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.demo.board.mapper.BoardMapper;
import com.example.demo.board.service.BoardService;
import com.example.demo.board.service.BoardVO;
import com.example.demo.common.aop.PrintExecutionTime;

import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;

@Transactional
@RequiredArgsConstructor
@Service
public class BoardServiceImpl implements BoardService {

	final BoardMapper boardMapper;

	@Override
	public List<BoardVO> getBoardList(BoardVO board) {
		
		return boardMapper.selectBoardList(board);
	}

	@Override
	@PrintExecutionTime
	public BoardVO getBoardByBno(Long bno) {
		
		return boardMapper.selectBoardByBno(bno);
		
	}

	@Override
	public boolean addBoard(BoardVO board) {
		
		return boardMapper.insertBoard(board) > 0;
	}

	@Override
	public int getTotalCount() {
		
		return boardMapper.selectTotalCount();
	}

	@Transactional
	@Override
	public boolean removeBoard(Long bno) {
		
		// 댓글 삭제
		
		// 첨부파일 삭제
		
		// 게시글 삭제
		
		return false;
	}
	
}
