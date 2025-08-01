package com.naveen.securityLoginRegister.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.naveen.securityLoginRegister.Entityy.Customer;

public interface CustomerRepository extends JpaRepository<Customer, Integer> {
    public Customer findByEmail(String email);
}
