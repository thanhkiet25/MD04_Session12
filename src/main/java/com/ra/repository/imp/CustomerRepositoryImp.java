package com.ra.repository.imp;

import com.ra.model.Customer;
import com.ra.repository.CustomerRepository;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
@Repository
public class CustomerRepositoryImp implements CustomerRepository {
    @PersistenceContext
    private EntityManager entityManager;

@Transactional
    @Override
    public Customer register(Customer customer) {
        try{
            entityManager.persist(customer);
            return customer;
        }catch(Exception e){
            e.printStackTrace();
            return null;
        }
    }
@Transactional
    @Override
    public Customer login(String email, String password) {
      try{
return entityManager.createQuery("from Customer c where c.email=:email AND c.password=:password",Customer.class)
        .setParameter("email", email).setParameter("password", password)
        .getSingleResult();

      }catch(Exception e) {
          e.printStackTrace();

      }
    return null;
    }
}
