package com.MY_SPRING_FEEDBACK.My.spring.feedback.Entity;


import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.mongodb.core.mapping.Document;
@AllArgsConstructor
@NoArgsConstructor
@Data
@Document(collection = "Customer")
public class CustomerEntity {
    @Id
    private String id;

    private String name;

    private String email;

    private Long phno;
    private String city;

}
