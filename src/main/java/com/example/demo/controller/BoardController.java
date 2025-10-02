package com.example.demo.controller;

import com.example.demo.dto.Board;
import com.example.demo.service.BoardService;
import lombok.extern.log4j.Log4j2;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@Log4j2
@RestController
@RequestMapping("/api/boards")
public class BoardController {

  @Autowired
  private BoardService boardService;

  // 게시글 전체 목록 또는 검색 결과 조회
  @GetMapping("/getAllPosts")
  public List<Board> getAllPosts(@RequestParam Map<String,Object> pmap) {
    log.info("getAllPosts : "+ pmap.get("title"));//ㅁㄴ
    List<Board> list = null;
    list = boardService.getAllPosts(pmap);
    return list;
  }

  // 특정 게시글 조회 (상세보기)
  @GetMapping("/{id}")
   public ResponseEntity<Board> getBoardDetail(@PathVariable Long id) {
    Board board = boardService.getBoardDetail(id);
    if (board == null) {
      return ResponseEntity.notFound().build();
    }
    return ResponseEntity.ok(board);
  }

  // 게시글 작성
  @PostMapping("/insertBoard")
  public Board insertBoard(@RequestBody Board board) {
    boardService.insertBoard(board);
    return board; // Mybatis는 insert 후 객체를 반환하지 않으므로, 요청받은 객체를 그대로 반환합니다.
  }

  // 게시글 수정
  @PutMapping("/{id}")
  public ResponseEntity<String> updateBoard(@PathVariable Long id, @RequestBody Board updatedBoard) {
    int result = 0;
    updatedBoard.setId(id); // URL 경로의 ID를 객체에 설정합니다.

    // Mybatis에서는 update 전에 존재 여부를 별도로 확인해야 합니다.
    Board existingBoard = boardService.getBoardDetail(id);
    if (existingBoard == null) {
      return ResponseEntity.notFound().build();
    }

     result = boardService.updateBoard(updatedBoard);
    return ResponseEntity.ok(String.valueOf(result));
  }

  // 게시글 삭제
  @DeleteMapping("/{id}")
  public ResponseEntity<Void> deleteBoard(@PathVariable Long id) {
    boardService.deleteBoard(id);
    return new ResponseEntity<>(HttpStatus.NO_CONTENT);
  }
}
