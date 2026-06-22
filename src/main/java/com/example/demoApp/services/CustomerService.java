package com.example.demoApp.services;

import org.springframework.stereotype.Service;

import com.example.demoApp.entity.Customer;
import com.example.demoApp.repository.CustomerRepository;

import java.util.List;

@Service
public class CustomerService {

    private final CustomerRepository repo;

    public CustomerService(CustomerRepository repo) {
        this.repo = repo;
    }

    public List<Customer> findAll() {
        return repo.findAll();
    }

    public Customer save(Customer c) {
        return repo.save(c);
    }

    public Customer update(Long id, Customer c) {
        Customer existing = repo.findById(id).orElseThrow();
        existing.setName(c.getName());
        existing.setEmail(c.getEmail());
        return repo.save(existing);
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }
}
