package com.spring.couriorAndShipment.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.spring.couriorAndShipment.dto.ResponseStructure;
import com.spring.couriorAndShipment.entity.Payment;
import com.spring.couriorAndShipment.enums.PaymentStatus;
import com.spring.couriorAndShipment.service.PaymentService;

@RestController
@RequestMapping("/payment")
public class PaymentController {

    @Autowired
    private PaymentService paymentService;

    //fetch All
    @GetMapping
    public ResponseEntity<ResponseStructure<List<Payment>>> fetchAll(){
        return new ResponseEntity<>(paymentService.fetchAll(),HttpStatus.OK);
    }

    //Get By ID
    @GetMapping("/{id}")
    public ResponseEntity<ResponseStructure<Payment>> getById(@PathVariable Integer id){
        return new ResponseEntity<>(paymentService.getbyId(id),HttpStatus.OK);
    }

    //Update Payment Status
    @PutMapping("/{status}")
    public ResponseEntity<ResponseStructure<Payment>> update(@RequestBody Payment payment,@PathVariable PaymentStatus status){
        return new ResponseEntity<>(paymentService.update(payment, status),HttpStatus.OK);
    }

    //cancel Payment
    @PutMapping("/cancel")
    public ResponseEntity<ResponseStructure<Payment>> cancel(@RequestBody Payment payment){
        return new ResponseEntity<>(paymentService.CancelPayment(payment, PaymentStatus.CANCELED),HttpStatus.OK);
    }
}