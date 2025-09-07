package com.ra.service.imp;

import com.ra.dto.CustomerDtoLogin;
import com.ra.dto.CustomerDtoRegister;
import com.ra.model.Customer;
import com.ra.model.CustomerLogin;
import com.ra.repository.CustomerRepository;
import com.ra.service.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CustomerServiceImp  implements CustomerService {
    @Autowired
    private CustomerRepository customerRepository;


    @Override
    public Customer register(CustomerDtoRegister customerDtoRegister) {
       Customer customer = Customer.builder()
               .customerName(customerDtoRegister.getCustomerName())
               .email(customerDtoRegister.getEmail())
               .password(customerDtoRegister.getPassword())
               .phone(customerDtoRegister.getPhone()).build();
       return customerRepository.register(customer);
    }

    @Override
    public Customer login(CustomerDtoLogin customerDtoLogin) {
        Customer customer = customerRepository.login(customerDtoLogin.getEmail(), customerDtoLogin.getPassword());
        if(customer != null) {
            CustomerLogin.customer = customer;
        }
        return customer;
    }
}
