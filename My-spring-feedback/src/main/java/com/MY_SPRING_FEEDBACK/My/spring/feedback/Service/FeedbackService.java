package com.MY_SPRING_FEEDBACK.My.spring.feedback.Service;

import com.MY_SPRING_FEEDBACK.My.spring.feedback.Entity.CustomerEntity;
import com.MY_SPRING_FEEDBACK.My.spring.feedback.Entity.FeedbackEntity;
import com.MY_SPRING_FEEDBACK.My.spring.feedback.Mappers.FeedbackMapper;
import com.MY_SPRING_FEEDBACK.My.spring.feedback.Repo.Feedback_REPO;
import com.MY_SPRING_FEEDBACK.My.spring.feedback.RequestDto.FeedbackReqDto;
import com.MY_SPRING_FEEDBACK.My.spring.feedback.ResponseDto.FeedbackRes;
import lombok.RequiredArgsConstructor;
import org.bson.Document;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.aggregation.Aggregation;
import org.springframework.data.mongodb.core.aggregation.AggregationOperation;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.stereotype.Service;

import java.util.List;

@RequiredArgsConstructor
@Service
public class FeedbackService implements FeedbackMethod {
    private final FeedbackMapper feedbackMapper;
    private final Feedback_REPO feedback_repo;
    private final MongoTemplate mongoTemplate;

    @Override
    public List<FeedbackRes> getallfeedbacks() {
        return feedback_repo.findAll().stream().map(feedbackMapper::toFDto).toList();
    }

    @Override
    public void deletefeedback(String id) {
        feedback_repo.deleteById(id);
    }

    @Override
    public FeedbackRes getfeedbackbyid(String id) {
        return feedback_repo.findById(id)
                .map(feedbackMapper::toFDto)
                .orElseThrow(() -> new RuntimeException("The feedback was not found with id:" + id));
    }

    @Override
    public String AddFeedbacks(List<FeedbackReqDto> feedbackReqDtos) {
        feedback_repo.saveAll(feedbackReqDtos.stream().map(feedbackMapper::toFEntity).toList());
        return "The feedbacks were saved sucessfully";
    }

    @Override
    public void deleteAllfeedbacks() {
        mongoTemplate.findAllAndRemove(null, FeedbackRes.class);
    }

    @Override
    public List<FeedbackRes> gethighratedfeedbacks() {
        Query query = new Query();
        query.addCriteria(Criteria.where("rating").gte(4));
        List<FeedbackEntity> feedbackEntities = mongoTemplate.find(query, FeedbackEntity.class);
        return feedbackEntities.stream().map(feedbackMapper::toFDto).toList();

    }

    @Override
    public List<FeedbackRes> getFeedfromcity(String city) {
        Query customer = new Query();
        customer.addCriteria(Criteria.where("city").is(city));
        List<CustomerEntity> customerEntities = mongoTemplate.find(customer, CustomerEntity.class);
        List<String> emails = customerEntities.stream().map(CustomerEntity::getEmail).toList();
        Query feedback = new Query();
        feedback.addCriteria(Criteria.where("email").in(emails));
        List<FeedbackEntity> feedbackEntities = mongoTemplate.find(feedback, FeedbackEntity.class);
        return feedbackEntities.stream().map(feedbackMapper::toFDto).toList();

    }

    @Override
    public List<Document> getAvgRating() {
        Aggregation aggregation=Aggregation.newAggregation(Aggregation.lookup("Customer", "email", "email", "customer"),
                Aggregation.unwind("customer"),
                Aggregation.group("customer.name").avg("rating").as("avgRating"),
                Aggregation.project("avgRating").and("_id").as("name").andExclude("_id"));
        List<Document> documents = mongoTemplate.aggregate(aggregation, "Feedback", Document.class).getMappedResults();
        return documents;


    }

    @Override
    public List<Document> getTotalCity() {
        Aggregation aggregation = Aggregation.newAggregation(Aggregation.lookup("Customer", "email", "email", "customer"),
                Aggregation.unwind("customer"),
                Aggregation.group("customer.city").count().as("totalFeedback"),
                Aggregation.project("totalFeedback").and("_id").as("city").andExclude("_id"));
        List<Document> documents = mongoTemplate.aggregate(aggregation, "Feedback", Document.class).getMappedResults();
        return documents;
    }


}
