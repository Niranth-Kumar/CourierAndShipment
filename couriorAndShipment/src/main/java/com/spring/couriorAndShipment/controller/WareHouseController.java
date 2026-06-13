package com.spring.couriorAndShipment.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.spring.couriorAndShipment.dto.ResponseStructure;
import com.spring.couriorAndShipment.entity.WareHouse;
import com.spring.couriorAndShipment.service.WareHouseService;

@RestController
@RequestMapping("/warehouse")
public class WareHouseController {

    @Autowired
    private WareHouseService wareHouseService;

    //save
    @PostMapping
    public ResponseEntity<ResponseStructure<WareHouse>> save(@RequestBody WareHouse warehouse){
        return new ResponseEntity<>(wareHouseService.save(warehouse),HttpStatus.CREATED);
    }

    //get all
    @GetMapping
    public ResponseEntity<ResponseStructure<List<WareHouse>>> fetchAll(){
        return new ResponseEntity<>(wareHouseService.fetchAll(),HttpStatus.OK);
    }

    //get by id
    @GetMapping("/{id}")
    public ResponseEntity<ResponseStructure<WareHouse>> getById(@PathVariable Integer id){
        return new ResponseEntity<>(wareHouseService.getbyId(id),HttpStatus.OK);
    }

    //get by location
    @GetMapping("/location/{location}")
    public ResponseEntity<ResponseStructure<List<WareHouse>>> getByLocation(@PathVariable String location){
        return new ResponseEntity<>(wareHouseService.getbyEmail(location),HttpStatus.OK);
    }

    //getbyCapcity
    @GetMapping("/capacity/{capacity}")
    public ResponseEntity<ResponseStructure<List<WareHouse>>> getByCapacity(@PathVariable double capacity){
        return new ResponseEntity<>(wareHouseService.getbyCapacity(capacity),HttpStatus.OK);
    }

    //update
    @PutMapping
    public ResponseEntity<ResponseStructure<WareHouse>> update(@RequestBody WareHouse warehouse){
        return new ResponseEntity<>(wareHouseService.update(warehouse),HttpStatus.OK);
    }

    //delete
    @DeleteMapping("/{id}")
    public ResponseEntity<ResponseStructure<String>> delete(@PathVariable Integer id){
        return new ResponseEntity<>(wareHouseService.delete(id),HttpStatus.OK);
    }
}