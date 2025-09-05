package com.example.demo.board.web;

import java.io.File;
import java.io.IOException;
import java.net.MalformedURLException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;

import com.example.demo.board.service.BoardService;
import com.example.demo.board.service.BoardVO;
import com.example.demo.common.PageDTO;

import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;

@Log4j2
@RequiredArgsConstructor
@Controller
public class BoardController {
	
	final BoardService boardService;
	
	@Value("${file.upload.dir}")
	String UPLOAD_DIR;
	
	@GetMapping("/boardlist")
	public String boardList(Model model, BoardVO board, PageDTO page) {
		board.setPageUnit(5);
		board.setTotalRecord(boardService.getTotalCount());
		board.setFirst(1);
		board.setLast(100);
		List<BoardVO> list = boardService.getBoardList(board);
		model.addAttribute("boardList", list);
		log.info(list);
		return "board/boardlist";
	}
	
	@GetMapping("/board")
	public String board(@RequestParam Long bno, Model model) {
		model.addAttribute("board", boardService.getBoardByBno(bno));
		return "board/board";
	}
	
	@ResponseBody
	@PutMapping("/board/{bno}")
	public int modifyBoard(
			@RequestBody BoardVO board,
			@PathVariable Long bno
	) {
		return 1;
	}
	
	@GetMapping("/board/register")
	public String boardPage(BoardVO boardVO) {
		return "/board/register";
	}

	@PostMapping("/board/register")
	public String boardRegister(BoardVO board, MultipartFile file) throws IllegalStateException, IOException {
		if (! file.isEmpty() && file.getSize() > 0) {
			// 첨부파일 업로드
			file.transferTo(new File(UPLOAD_DIR, file.getOriginalFilename()));
			// 파일명
			board.setAttach(file.getOriginalFilename());
		}
		
		// 파일명 + 새로운 게시글 DB에 저장
		if(boardService.addBoard(board)) {
			return "redirect:/boardlist";
		}
		
		return "";
	}
	
	@GetMapping("/download/{filename}")
	public ResponseEntity<Resource> downloadFile(@PathVariable String filename) throws MalformedURLException {
		// 파일 경로 설정
		Path filePath = Paths.get(UPLOAD_DIR).resolve(filename).normalize();

		// 파일을 Resource 로 로드
		Resource resource = new UrlResource(filePath.toUri());
		if (!resource.exists()) {
			return ResponseEntity.notFound().build();
		}

		// Content-Disposition 헤더에 다운로드용 파일명 지정
		String contentDisposition = "attachment; filename=\"" + resource.getFilename() + "\"";

		return ResponseEntity.ok().contentType(MediaType.APPLICATION_OCTET_STREAM) // 이진 파일
				.header(HttpHeaders.CONTENT_DISPOSITION, contentDisposition).body(resource);
	}
}
