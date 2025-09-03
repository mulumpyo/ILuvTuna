package com.example.demo.board.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import com.example.demo.board.service.BoardVO;

@Mapper
public interface BoardMapper {
	
	// 전체 게시물 조회
	List<BoardVO> selectBoardList(BoardVO board);
	
	// 게시물 단건 조회
	BoardVO selectBoardByBno(Long bno);

}
