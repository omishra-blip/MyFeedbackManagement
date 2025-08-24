package com.MY_SPRING_FEEDBACK.My.spring.feedback.Entity;


import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDate;
@AllArgsConstructor
@NoArgsConstructor
@Data
@Document(collection = "Feedback")
public class FeedbackEntity {
    @Id
    private String id;

    private int rating;
    private String customerId;
    private LocalDate  date;
    private String email;

}
