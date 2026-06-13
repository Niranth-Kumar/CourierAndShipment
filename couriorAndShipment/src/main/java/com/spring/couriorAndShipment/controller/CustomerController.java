package com.spring.couriorAndShipment.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.spring.couriorAndShipment.dto.ResponseStructure;
import com.spring.couriorAndShipment.entity.Customer;
import com.spring.couriorAndShipment.service.CustomerService;

@RestController
@RequestMapping("/customer")
public class CustomerController {

    @Autowired
    private CustomerService customerService;

    // Save Customer
    @PostMapping
    public ResponseEntity<ResponseStructure<Customer>> saveCustomer(@RequestBody Customer customer) {
        return new ResponseEntity<>(customerService.save(customer),HttpStatus.CREATED);
    }

    // Fetch All Customers
    @GetMapping
    public ResponseEntity<ResponseStructure<List<Customer>>> fetchAll() {

        return new ResponseEntity<>(customerService.fetchAll(),HttpStatus.FOUND);
    }

    // Get Customer By Id
    @GetMapping("/{id}")
    public ResponseEntity<ResponseStructure<Customer>> getById(@PathVariable Integer id) {

        return new ResponseEntity<>(customerService.getbyId(id), HttpStatus.OK);
    }

    // Get Customer By Email
    @GetMapping("/email/{email}")
    public ResponseEntity<ResponseStructure<Customer>> getByEmail(@PathVariable String email) {

        return new ResponseEntity<>( customerService.getbyEmail(email),HttpStatus.OK);
    }

    // Get Customer By Contact
    @GetMapping("/contact/{contact}")
    public ResponseEntity<ResponseStructure<Customer>> getByContact( @PathVariable long contact) {

        return new ResponseEntity<>(customerService.getbycontact(contact), HttpStatus.OK);
    }

    // Update Customer
    @PutMapping
    public ResponseEntity<ResponseStructure<Customer>> updateCustomer(@RequestBody Customer customer) {

        return new ResponseEntity<>(customerService.update(customer), HttpStatus.OK);
    }

    // Delete Customer
    @DeleteMapping("/{id}")
    public ResponseEntity<ResponseStructure<String>> deleteCustomer(@PathVariable Integer id) {

        return new ResponseEntity<>(customerService.delete(id),HttpStatus.OK);
    }

    // Pagination
    @GetMapping("/page/{pageNumber}/{pageSize}")
    public ResponseEntity<ResponseStructure<Page<Customer>>> getByPagination(
            @PathVariable int pageNumber,
            @PathVariable int pageSize) {

        return new ResponseEntity<>( customerService.getByPagination(pageNumber, pageSize),HttpStatus.OK);
    }
}
