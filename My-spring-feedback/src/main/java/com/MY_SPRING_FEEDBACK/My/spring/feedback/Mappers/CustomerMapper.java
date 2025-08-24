package com.MY_SPRING_FEEDBACK.My.spring.feedback.Mappers;

import com.MY_SPRING_FEEDBACK.My.spring.feedback.Entity.CustomerEntity;
import com.MY_SPRING_FEEDBACK.My.spring.feedback.RequestDto.CustomerReqDTO;
import com.MY_SPRING_FEEDBACK.My.spring.feedback.ResponseDto.CustomerRes;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface CustomerMapper {

    @Mapping(target = "id", source = "id")
    @Mapping(target = "name", source = "name")
    @Mapping(target = "email", source = "email")
    @Mapping(target = "phno", source = "phno")
    @Mapping(target = "city", source = "city")
    CustomerRes toCDto(CustomerEntity customerEntity);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "name", source = "name")
    @Mapping(target = "email", source = "email")
    @Mapping(target = "phno", source = "phno")
    @Mapping(target = "city", source = "city")
    CustomerEntity toCEntity(CustomerReqDTO customerReqDTO);
}
