package com.MY_SPRING_FEEDBACK.My.spring.feedback.RequestDto;

import jakarta.validation.constraints.NotEmpty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@AllArgsConstructor
@NoArgsConstructor
@Data
public class CustomerReqDTO {
    @NotEmpty(message = "Name is mandatory")
    private String name;
    @NotEmpty(message = "Email is mandatory")
    private String email;
    @NotEmpty(message = "Phone number is mandatory")
    private Long phno;
    @NotEmpty(message = "City is mandatory")
    private String city;
}
