package com.example.demo.service;

import com.example.demo.dao.BoardDao;
import com.example.demo.dto.Board;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Log4j2
@Service
@RequiredArgsConstructor
public class BoardService {

  private final BoardDao boardDao;


  // 1. 게시글 전체 목록을 가져오는 메서드
  public List<Board> getAllPosts(Map<String,Object> pmap) {
    log.info("getAllPosts");
    List<Board> list = null;
    list = boardDao.getAllPosts(pmap);
    return list;
  }

  // 2. 게시글을 저장하는 메서드
  public int insertBoard(Board board) {
    int result = 0;
    result = boardDao.insertBoard(board);
    return result;
  }

  // 3. 게시글을 삭제하는 메서드
  public int deleteBoard(Long id) {
    int result = 0;
    result = boardDao.deleteBoard(id);
    return result;
  }

  // 4. 특정 게시글을 ID로 조회하는 메서드
  public Board getBoardDetail(Long id) {
    Board rboard = null;
    rboard = boardDao.getBoardDetail(id);
    return rboard;
  }

  // 5. 게시글을 수정하는 메서드
  public int updateBoard(Board board) {
    int result = 0;
    result = boardDao.updateBoard(board);
    return result;
  }

}
