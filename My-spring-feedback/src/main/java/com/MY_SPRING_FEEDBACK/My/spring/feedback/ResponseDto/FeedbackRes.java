package com.MY_SPRING_FEEDBACK.My.spring.feedback.ResponseDto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class FeedbackRes {
    private String id;

    private String email;
    private int rating;
    private String comment;
    private LocalDate date;
}
