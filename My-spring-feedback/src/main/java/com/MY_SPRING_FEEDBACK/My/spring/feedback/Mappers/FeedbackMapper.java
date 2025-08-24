package com.MY_SPRING_FEEDBACK.My.spring.feedback.Mappers;

import com.MY_SPRING_FEEDBACK.My.spring.feedback.Entity.FeedbackEntity;
import com.MY_SPRING_FEEDBACK.My.spring.feedback.RequestDto.FeedbackReqDto;
import com.MY_SPRING_FEEDBACK.My.spring.feedback.ResponseDto.FeedbackRes;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface FeedbackMapper {
    @Mapping(target = "date", expression = "java(java.time.LocalDate.now())")
    FeedbackRes toFDto(FeedbackEntity feedbackEntity);
    FeedbackEntity toFEntity(FeedbackReqDto feedbackReqDto);
}
