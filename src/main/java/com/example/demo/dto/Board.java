package com.example.demo.dto;

import lombok.*;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Board {

  private Long id;
  private String title;
  private String author;
  private String content;
  private String create_date;
}
