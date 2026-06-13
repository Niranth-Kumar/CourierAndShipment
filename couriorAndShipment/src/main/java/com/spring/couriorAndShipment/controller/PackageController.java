package com.spring.couriorAndShipment.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.spring.couriorAndShipment.dto.ResponseStructure;
import com.spring.couriorAndShipment.entity.PackageEntity;
import com.spring.couriorAndShipment.service.PackageService;

@RestController
@RequestMapping("/package")
public class PackageController {

    @Autowired
    private PackageService packageService;

    //fetch All
    @GetMapping
    public ResponseEntity<ResponseStructure<List<PackageEntity>>> fetchAll(){
        return new ResponseEntity<>(packageService.fetchAll(),HttpStatus.OK);
    }

    //Get By ID
    @GetMapping("/{id}")
    public ResponseEntity<ResponseStructure<PackageEntity>> getById(@PathVariable Integer id){
        return new ResponseEntity<>(packageService.getbyId(id),HttpStatus.OK);
    }

    //Get Package By Shipment
    @GetMapping("/shipment/{shipmentId}")
    public ResponseEntity<ResponseStructure<PackageEntity>> getByShipment(@PathVariable Integer shipmentId){
        return new ResponseEntity<>(packageService.packageshipment(shipmentId),HttpStatus.OK);
    }

    //Update Payment Status
    @PutMapping
    public ResponseEntity<ResponseStructure<PackageEntity>> update(@RequestBody PackageEntity packageEntity){
        return new ResponseEntity<>(packageService.update(packageEntity),HttpStatus.OK);
    }
}