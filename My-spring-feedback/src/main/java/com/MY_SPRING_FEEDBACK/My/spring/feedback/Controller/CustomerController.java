package com.MY_SPRING_FEEDBACK.My.spring.feedback.Controller;

import com.MY_SPRING_FEEDBACK.My.spring.feedback.Repo.Customer_REPO;
import com.MY_SPRING_FEEDBACK.My.spring.feedback.RequestDto.CustomerReqDTO;
import com.MY_SPRING_FEEDBACK.My.spring.feedback.ResponseDto.CustomerRes;
import com.MY_SPRING_FEEDBACK.My.spring.feedback.Service.CustomerService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
@RestController
public class CustomerController {
    private final CustomerService customerService;


    @GetMapping("/customers")
    public List<CustomerRes> getAllCustomers(){
        List<CustomerRes> customerResList = customerService.getAllCustomers();
        if (customerResList.isEmpty()){
            return null;
        }return customerResList;
    }
    @GetMapping("/customer/{id}")
        public CustomerRes getCustomerById(@PathVariable  String id){
        CustomerRes customerRes = customerService.getCustomerById(id);
        if (customerRes == null){
            return null;

        }return customerRes;
    }
    @PostMapping("/customer")
    public ResponseEntity<String> addCustomer(@RequestBody  List<CustomerReqDTO> customerReqDTOS){
        return ResponseEntity.ok(customerService.addCus(customerReqDTOS));

    }


}
