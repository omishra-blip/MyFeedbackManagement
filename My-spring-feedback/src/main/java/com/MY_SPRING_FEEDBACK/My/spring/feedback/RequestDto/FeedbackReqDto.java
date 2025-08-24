package com.MY_SPRING_FEEDBACK.My.spring.feedback.RequestDto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class FeedbackReqDto {
    private String email;
    @Min(value = 1,message = "Rating should be between 1 and 5")
    @Max(value = 5,message = "Rating should be between 1 and 5")
    private int rating;
    private String comment;


}
