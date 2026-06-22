package com.example.demo.repository;

import com.example.demoApp.entity.Customer;
import com.example.demoApp.repository.CustomerRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
class CustomerRepositoryTest {

    @Autowired
    private CustomerRepository repo;

    @Test
    void testSaveAndFind() {
        Customer c = new Customer("John", "john@mail.com");
        repo.save(c);

        List<Customer> customers = repo.findAll();

        assertEquals(1, customers.size());
        assertEquals("John", customers.get(0).getName());
    }

    @Test
    void testDelete() {
        Customer c = new Customer("Jane", "jane@mail.com");
        Customer saved = repo.save(c);

        repo.deleteById(saved.getId());

        assertTrue(repo.findAll().isEmpty());
    }
}

