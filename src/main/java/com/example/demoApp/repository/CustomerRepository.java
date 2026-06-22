package com.example.demoApp.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demoApp.entity.Customer;

public interface CustomerRepository extends JpaRepository<Customer, Long> {}
