package com.hotel.management.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.hotel.management.model.Customer;
@Repository
public interface CustomerRepository extends JpaRepository<Customer, Long>{

    boolean existsByEmail(String email);
    
}
