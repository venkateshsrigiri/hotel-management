package com.hotel.management.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.hotel.management.model.Customer;
import com.hotel.management.repository.CustomerRepository;

@Service
public class CustomerService {

    public CustomerRepository customerRepo;

    public  CustomerService(CustomerRepository customerRepo){
        this.customerRepo = customerRepo;
    }

    public Customer createCustomer(Customer customer){
        if(customer.getEmail()!=null && customerRepo.existsByEmail(customer.getEmail())){
            throw new IllegalArgumentException("Customer with this email already exists");
        }
        return customerRepo.save(customer);
        }


        public List<Customer> getAllCustomers(){
            return customerRepo.findAll();
        }

        public Customer getCustomerById(Long id){
            return customerRepo.findById(id).orElse(null);
        }

        public void deleteCustomer(Long id){
            customerRepo.deleteById(id);
        }

    }
    

