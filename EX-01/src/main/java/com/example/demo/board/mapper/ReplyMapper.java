package com.example.demo.board.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import com.example.demo.board.service.ReplyVO;

@Mapper
public interface ReplyMapper {
	
	Long insertReply(ReplyVO reply);
	
	ReplyVO selectReplyByRno(Long rno);
	
	int deleteReplyByRno(Long rno);
	
	int updateReply(ReplyVO reply);
	
	List<ReplyVO> selectListByBno(ReplyVO reply);
	
	int selectCountByBno(Long bno);

}
