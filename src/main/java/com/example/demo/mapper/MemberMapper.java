package com.example.demo.mapper;

import com.example.demo.dto.MemberDTO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface MemberMapper {

  // 회원가입
  void insertMember(MemberDTO member);

  // 로그인
  MemberDTO selectMemberWithPasswordByUserId(String userId);

  // 회원정보 조회
  MemberDTO getMemberInfo(String userId);

  // 회원정보 수정
  void updateMember(MemberDTO member);

  // 회원 탈퇴
  void deleteMember(String userId);

  // 리프레시 토큰 저장
  void saveRefreshToken(@Param("userId") String userId, @Param("refreshToken") String refreshToken);

  // 리프레시 토큰 조회
  String getRefreshToken(String userId);
}
