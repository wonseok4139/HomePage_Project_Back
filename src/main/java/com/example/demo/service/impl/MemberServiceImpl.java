package com.example.demo.service.impl;

import com.example.demo.dto.MemberDTO;
import com.example.demo.mapper.MemberMapper;
import com.example.demo.service.MemberService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.security.crypto.password.PasswordEncoder;

@Service
public class MemberServiceImpl implements MemberService {

  private final MemberMapper memberMapper;
  private final PasswordEncoder passwordEncoder;

  @Autowired
  public MemberServiceImpl(MemberMapper memberMapper, PasswordEncoder passwordEncoder) {
    this.memberMapper = memberMapper;
    this.passwordEncoder = passwordEncoder;
  }

  @Override
  public void registerMember(MemberDTO member) {
    String encodedPassword = passwordEncoder.encode(member.getUserPw());
    member.setUserPw(encodedPassword);
    memberMapper.insertMember(member);
  }

  @Override
  public MemberDTO loginMember(String userId, String userPw) {
    // DB에서 userId로 비밀번호를 포함한 모든 사용자 정보 조회
    // 'selectMemberByUserId' 메서드 이름을 'selectMemberWithPasswordByUserId'로 변경
    MemberDTO member = memberMapper.selectMemberWithPasswordByUserId(userId);

    // member가 존재하고, passwordEncoder.matches로 검증
    if (member != null && passwordEncoder.matches(userPw, member.getUserPw())) {
      return member;
    }
    return null;
  }


  @Override
  public MemberDTO getMemberInfo(String userId) {
    return memberMapper.getMemberInfo(userId);
  }

  @Override
  public void modifyMember(MemberDTO member) {
    memberMapper.updateMember(member);
  }

  @Override
  public void withdrawMember(String userId) {
    memberMapper.deleteMember(userId);
  }

  @Override
  public void saveRefreshToken(String userId, String refreshToken) {
    memberMapper.saveRefreshToken(userId, refreshToken);
  }

  @Override
  public String getRefreshToken(String userId) {
    return memberMapper.getRefreshToken(userId);
  }
}
