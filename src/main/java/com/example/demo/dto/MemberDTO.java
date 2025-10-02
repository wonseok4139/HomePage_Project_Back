package com.example.demo.dto;

import lombok.Data;

import java.util.Date;

@Data
public class MemberDTO {
  private Long memberId;
  private String userId;
  private String userPw;
  private String userName;
  private String userEmail;
  private String userPhone;
  private Date regDate;
  private Date modDate;
  private String delYn;
  private String refreshToken;
  private String userAddress;
  private String userSubaddress;
}
