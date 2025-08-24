package com.MY_SPRING_FEEDBACK.My.spring.feedback.Repo;

import com.MY_SPRING_FEEDBACK.My.spring.feedback.Entity.CustomerEntity;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface Customer_REPO extends MongoRepository<CustomerEntity,String> {
}
