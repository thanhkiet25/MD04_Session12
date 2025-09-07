package com.ra.repository;

import com.ra.model.Customer;

public interface CustomerRepository {
    Customer register(Customer customer);

    Customer login(String email, String password);



}
