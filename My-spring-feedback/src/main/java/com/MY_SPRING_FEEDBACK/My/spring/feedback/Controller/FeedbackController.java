package com.MY_SPRING_FEEDBACK.My.spring.feedback.Controller;

import com.MY_SPRING_FEEDBACK.My.spring.feedback.Mappers.FeedbackMapper;
import com.MY_SPRING_FEEDBACK.My.spring.feedback.RequestDto.FeedbackReqDto;
import com.MY_SPRING_FEEDBACK.My.spring.feedback.ResponseDto.FeedbackRes;
import com.MY_SPRING_FEEDBACK.My.spring.feedback.Service.FeedbackMethod;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import org.bson.Document;
import java.util.List;

@RestController
@RequiredArgsConstructor
public class FeedbackController {
    private final FeedbackMethod feedbackMethod;
    private final FeedbackMapper feedbackMapper;

    @GetMapping("/feedbacks")
    public ResponseEntity<?> getAllfeedbacks(){
       List<FeedbackRes> feedbackResList = feedbackMethod.getallfeedbacks();
       if (feedbackResList.isEmpty()){
           return ResponseEntity.notFound().build();
       }return ResponseEntity.ok(feedbackResList);

    }
    @GetMapping("/feedbacks/{id}")
    public ResponseEntity<?> getfeedbackbyid(@PathVariable String id){
        FeedbackRes feedbackRes = feedbackMethod.getfeedbackbyid(id);
        if (feedbackRes == null){
            return ResponseEntity.notFound().build();
        }return ResponseEntity.ok(feedbackRes);
    }
    @PostMapping("/feedbacks/add")
    public ResponseEntity<String> AddFeedbacks(@RequestBody List<FeedbackReqDto> feedbackReqDtos){
        feedbackMethod.AddFeedbacks(feedbackReqDtos);
         return ResponseEntity.ok("The feedbacks were saved sucessfully");

    }
    @DeleteMapping("/feedbacks/delete/{id}")
    public void deletefeedback(@PathVariable String id){
        feedbackMethod.deletefeedback(id);
    }
    @DeleteMapping("/feedbacks/deleteall")
    public void deleteAllfeedbacks(){
        feedbackMethod.deleteAllfeedbacks();
    }
    @GetMapping("/feedbacks/highrated")
    public List<FeedbackRes> gethighratedfeedbacks(){
        return feedbackMethod.gethighratedfeedbacks();
    }
    @GetMapping("/feedbacks/city/{city}")
    public List<FeedbackRes> getFeedfromcity(@PathVariable String city){
        return feedbackMethod.getFeedfromcity(city);
    }
    @GetMapping("/feedbacks/avgRating")
    public List<Document> getAvgRating(){
        return feedbackMethod.getAvgRating();
    }
    @GetMapping("/feedbacks/feedbackcount")
    public List<Document> getTotalCity(){
        return feedbackMethod.getTotalCity();
    }
    

}
