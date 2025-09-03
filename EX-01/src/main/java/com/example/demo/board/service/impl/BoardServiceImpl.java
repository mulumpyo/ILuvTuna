package com.example.demo.board.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.board.mapper.BoardMapper;
import com.example.demo.board.service.BoardService;
import com.example.demo.board.service.BoardVO;

import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Service
public class BoardServiceImpl implements BoardService {

	final BoardMapper boardMapper;

	@Override
	public List<BoardVO> getBoardList(BoardVO board) {
		
		return boardMapper.selectBoardList(board);
	}

	@Override
	public BoardVO getBoardByBno(Long bno) {
		
		return boardMapper.selectBoardByBno(bno);
	}
}
