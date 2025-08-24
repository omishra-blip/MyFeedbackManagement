package com.MY_SPRING_FEEDBACK.My.spring.feedback.ResponseDto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CustomerRes {
    private String id;
    private String name;
    private String email;
    private Long phno;
    private String city;

}
