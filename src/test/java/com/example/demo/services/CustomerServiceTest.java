package com.example.demo.services;

import com.example.demoApp.services.CustomerService;
import com.example.demoApp.entity.Customer;
import com.example.demoApp.repository.CustomerRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class CustomerServiceTest {

    private CustomerRepository repo;
    private CustomerService service;

    @BeforeEach
    void setup() {
        repo = Mockito.mock(CustomerRepository.class);
        service = new CustomerService(repo);
    }

    @Test
    void testFindAll() {
        when(repo.findAll()).thenReturn(List.of(
                new Customer("John", "john@mail.com")
        ));

        List<Customer> customers = service.findAll();

        assertEquals(1, customers.size());
        assertEquals("John", customers.get(0).getName());
    }

    @Test
    void testSave() {
        Customer c = new Customer("Jane", "jane@mail.com");
        when(repo.save(c)).thenReturn(c);

        Customer saved = service.save(c);

        assertEquals("Jane", saved.getName());
        verify(repo, times(1)).save(c);
    }

    @Test
    void testUpdate() {
        Customer existing = new Customer("Old", "old@mail.com");
        existing.setId(1L);

        Customer updated = new Customer("New", "new@mail.com");

        when(repo.findById(1L)).thenReturn(Optional.of(existing));
        when(repo.save(existing)).thenReturn(existing);

        Customer result = service.update(1L, updated);

        assertEquals("New", result.getName());
        assertEquals("new@mail.com", result.getEmail());
    }
}
