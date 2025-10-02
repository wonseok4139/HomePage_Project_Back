package com.example.demo.controller;

import com.example.demo.dto.MemberDTO;
import com.example.demo.jwt.JwtTokenProvider;
import com.example.demo.service.MemberService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/members")
public class MemberController {

  @Autowired
  private MemberService memberService;

  @Autowired
  private JwtTokenProvider jwtTokenProvider;

  // 회원가입 API
  @PostMapping("/register")
  public String registerMember(@RequestBody MemberDTO member) {
    memberService.registerMember(member);
    return "회원가입 성공";
  }

  // 로그인 API
  @PostMapping("/login")
  public ResponseEntity<?> loginMember(@RequestBody MemberDTO member) {
    MemberDTO loggedInMember = memberService.loginMember(member.getUserId(), member.getUserPw());
    if (loggedInMember != null) {
      // 로그인 성공 시 토큰 생성
      String accessToken = jwtTokenProvider.createAccessToken(loggedInMember.getUserId());
      String refreshToken = jwtTokenProvider.createRefreshToken();

      // DB에 리프레시 토큰 저장
      memberService.saveRefreshToken(loggedInMember.getUserId(), refreshToken);

      // 토큰, 사용자 정보와 함께 성공 메시지를 JSON 형태로 반환
      Map<String, Object> response = new HashMap<>();
      response.put("message", "로그인 성공");
      response.put("accessToken", accessToken);
      response.put("refreshToken", refreshToken);
      response.put("user", loggedInMember);
      return ResponseEntity.ok(response);
    } else {
      // 로그인 실패 시 401 Unauthorized 상태와 함께 오류 메시지를 JSON 형태로 반환
      Map<String, String> errorResponse = new HashMap<>();
      errorResponse.put("message", "로그인 실패: 아이디 또는 비밀번호가 올바르지 않습니다.");
      return ResponseEntity.status(401).body(errorResponse);
    }
  }

  // 회원 정보 조회 API
  @GetMapping("/{userId}")
  public MemberDTO getMemberInfo(@PathVariable("userId") String userId) {
    return memberService.getMemberInfo(userId);
  }

  // 회원 정보 수정 API
  @PutMapping("/modify")
  public String modifyMember(@RequestBody MemberDTO member) {
    memberService.modifyMember(member);
    return "회원 정보 수정 성공";
  }

  // 회원 탈퇴 API
  @DeleteMapping("/delete/{userId}")
  public String withdrawMember(@PathVariable("userId") String userId) {
    memberService.withdrawMember(userId);
    return "회원 탈퇴 성공";
  }
}
