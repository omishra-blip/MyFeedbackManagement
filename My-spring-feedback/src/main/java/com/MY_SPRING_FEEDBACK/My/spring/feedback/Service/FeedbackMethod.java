package com.MY_SPRING_FEEDBACK.My.spring.feedback.Service;

import com.MY_SPRING_FEEDBACK.My.spring.feedback.RequestDto.FeedbackReqDto;
import com.MY_SPRING_FEEDBACK.My.spring.feedback.ResponseDto.FeedbackRes;
import org.bson.Document;

import java.util.List;

public interface FeedbackMethod {
    List<FeedbackRes> getallfeedbacks();

    void deletefeedback(String id);

    FeedbackRes getfeedbackbyid(String id);

    String AddFeedbacks(List<FeedbackReqDto> feedbackReqDtos);

    void deleteAllfeedbacks();

    List<FeedbackRes> gethighratedfeedbacks();

    List<FeedbackRes> getFeedfromcity(String city);

    List<Document> getAvgRating();

    List<Document> getTotalCity();
}
