package com.example.demo.board.web;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.board.mapper.ReplyMapper;
import com.example.demo.board.service.ReplyVO;

@RestController
public class ReplyController {

	@Autowired
	ReplyMapper replyMapper;
	
	// 등록
	@PostMapping("/reply")
	public Long addReply(@RequestBody ReplyVO reply) {
		return replyMapper.insertReply(reply);
	}
	
	// 수정
	@PutMapping("/reply/{rno}")
	public int modifyReply(
			@PathVariable Long rno, 
			@RequestBody ReplyVO reply
	) {

		ReplyVO vo = new ReplyVO();
		vo.setRno(rno);
		vo.setReply("dsadsadasdasdasdsada");
		
		return replyMapper.updateReply(vo);
	}
	
	// 삭제
	@DeleteMapping("/reply/{rno}")
	public int removeReply(@PathVariable Long rno) {
		return replyMapper.deleteReplyByRno(rno);
	}
	
	// 조회
	@GetMapping("/board/{bno}/reply")
	public List<ReplyVO> getReplyListByBno(
			@PathVariable Long bno, 
			ReplyVO reply
	) {

		reply.setBno(bno);
		reply.setFirst(1);
		reply.setLast(100);
		return replyMapper.selectListByBno(reply);
	}
	
	// 단건 조회
	@GetMapping("/reply/{rno}")
	public ReplyVO getReplyByRno(@PathVariable Long rno) {

		return replyMapper.selectReplyByRno(rno);
	}
	
}
