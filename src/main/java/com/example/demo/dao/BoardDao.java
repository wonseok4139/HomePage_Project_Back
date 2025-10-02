package com.example.demo.dao;

import com.example.demo.dto.Board;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.mybatis.spring.SqlSessionTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;

@Log4j2
@Repository
@RequiredArgsConstructor
public class BoardDao {
  private final SqlSessionTemplate sqlSession;

  public List<Board> getAllPosts(Map<String,Object> pmap) {
    log.info("getAllPosts");
    List<Board> list = null;
    list = sqlSession.selectList("getAllPosts", pmap);
    return list;
  }

  public int insertBoard(Board board) {
    log.info("insertBoard");
    int result = 0;
    result = sqlSession.insert("insertBoard", board);
    return result;
  }

  public int deleteBoard(Long id) {
    log.info("deleteBoard");
    int result = 0;
    result = sqlSession.delete("deleteBoard", id);
    return result;
  }

  public Board getBoardDetail(Long id) {
    log.info("getBoardDetail");
    Board rboard = null;
    rboard = sqlSession.selectOne("getBoardDetail",  id);
    return rboard;
  }

  public int updateBoard(Board board) {
    log.info("updateBoard");
    int result = 0;
    result = sqlSession.update("updateBoard", board);
    return result;
  }
}
