package com.MY_SPRING_FEEDBACK.My.spring.feedback.Repo;

import com.MY_SPRING_FEEDBACK.My.spring.feedback.Entity.FeedbackEntity;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface Feedback_REPO extends MongoRepository<FeedbackEntity,String> {
}
