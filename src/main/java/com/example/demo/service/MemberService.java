package com.example.demo.service;

import com.example.demo.dto.MemberDTO;

public interface MemberService {
  // 회원가입
  void registerMember(MemberDTO member);

  // 로그인
  MemberDTO loginMember(String userId, String userPw);

  // 회원 정보 조회
  MemberDTO getMemberInfo(String userId);

  // 회원 정보 수정
  void modifyMember(MemberDTO member);

  // 회원 탈퇴
  void withdrawMember(String userId);

  // 리프레시 토큰 저장
  void saveRefreshToken(String userId, String refreshToken);

  // 리프레시 토큰 조회
  String getRefreshToken(String userId);
}
