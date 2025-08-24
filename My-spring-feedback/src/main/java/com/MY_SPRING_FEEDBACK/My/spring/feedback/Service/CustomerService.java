package com.MY_SPRING_FEEDBACK.My.spring.feedback.Service;

import com.MY_SPRING_FEEDBACK.My.spring.feedback.Entity.CustomerEntity;
import com.MY_SPRING_FEEDBACK.My.spring.feedback.Mappers.CustomerMapper;
import com.MY_SPRING_FEEDBACK.My.spring.feedback.Repo.Customer_REPO;
import com.MY_SPRING_FEEDBACK.My.spring.feedback.RequestDto.CustomerReqDTO;
import com.MY_SPRING_FEEDBACK.My.spring.feedback.ResponseDto.CustomerRes;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;


@Service
public class CustomerService {
    private  Customer_REPO customer_repo;
    private  CustomerMapper customerMapper;

    public CustomerService(Customer_REPO customer_repo, CustomerMapper customerMapper) {
        this.customer_repo = customer_repo;
        this.customerMapper = customerMapper;
    }




    public List<CustomerRes> getAllCustomers() {
        return customer_repo.findAll().stream().map(customerMapper::toCDto).toList();
    }
    public CustomerRes getCustomerById(String id) {
        Optional<CustomerEntity> customerEntity = customer_repo.findById(id);
        if (customerEntity.isPresent()) {
            return customerMapper.toCDto(customerEntity.get());
        } else {
            return null;
        }
    }
    public String addCus(List<CustomerReqDTO>customerReqDTOS){
       List<CustomerEntity>entities=customerReqDTOS.stream().map(customerMapper::toCEntity).toList();
       customer_repo.saveAll(entities);
       return "The customers were saved sucessfully";
    }


}
