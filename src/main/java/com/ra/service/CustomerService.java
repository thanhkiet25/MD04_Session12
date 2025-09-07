package com.ra.service;

import com.ra.dto.CustomerDtoLogin;
import com.ra.dto.CustomerDtoRegister;
import com.ra.model.Customer;

public interface CustomerService {

    Customer register(CustomerDtoRegister customerDtoRegister);

    Customer login(CustomerDtoLogin customerDtoLogin);
}
