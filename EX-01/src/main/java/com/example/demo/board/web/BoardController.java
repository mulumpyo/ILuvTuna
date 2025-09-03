package com.example.demo.board.web;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.example.demo.board.mapper.BoardMapper;
import com.example.demo.board.service.BoardService;
import com.example.demo.board.service.BoardVO;
import com.example.demo.common.PageDTO;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Controller
public class BoardController {
	
	final BoardService boardService;
	
	@GetMapping("/boardlist")
	public String boardList(Model model, BoardVO board, PageDTO page) {
		return "boardList";
	}
	
	@GetMapping("/board")
	public String board(@RequestParam Long bno, Model model) {
		model.addAttribute("board", boardService.getBoardByBno(bno));
		return "board";
	}
	
	@ResponseBody
	@PutMapping("/board/{bno}")
	public int modifyBoard(
			@RequestBody BoardVO board,
			@PathVariable Long bno
	) {
		return 1;
	}

}
