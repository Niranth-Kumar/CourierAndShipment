package com.spring.couriorAndShipment.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.spring.couriorAndShipment.dto.ResponseStructure;
import com.spring.couriorAndShipment.entity.TrackingHistory;
import com.spring.couriorAndShipment.enums.ShipmentStatus;
import com.spring.couriorAndShipment.service.TrackingHistoryService;

@RestController
@RequestMapping("/tracking")
public class TrackingHistoryController {

    @Autowired
    private TrackingHistoryService trackingHistoryService;

    //fetch All
    @GetMapping
    public ResponseEntity<ResponseStructure<List<TrackingHistory>>> fetchAll(){
        return new ResponseEntity<>(trackingHistoryService.fetchAll(),HttpStatus.OK);
    }

    //Get By ID
    @GetMapping("/{id}")
    public ResponseEntity<ResponseStructure<TrackingHistory>> getById(@PathVariable Integer id){
        return new ResponseEntity<>(trackingHistoryService.getbyId(id),HttpStatus.OK);
    }

    //Get By TrackingNo
    @GetMapping("/trackingNo/{trackingNo}")
    public ResponseEntity<ResponseStructure<TrackingHistory>> getByTrackingNo(@PathVariable String trackingNo){
        return new ResponseEntity<>(trackingHistoryService.getbyEmail(trackingNo),HttpStatus.OK);
    }

    //Get By Status
    @GetMapping("/status/{status}")
    public ResponseEntity<ResponseStructure<List<TrackingHistory>>> getByStatus(@PathVariable ShipmentStatus status){
        return new ResponseEntity<>(trackingHistoryService.getTrackingHistoryByStatus(status),HttpStatus.OK);
    }

    //get By Shipment
    @GetMapping("/shipment/{shipmentId}")
    public ResponseEntity<ResponseStructure<List<TrackingHistory>>> getByShipment(@PathVariable Integer shipmentId){
        return new ResponseEntity<>(trackingHistoryService.getTrackingByShipment(shipmentId),HttpStatus.OK);
    }

    //update Tracking History(Status of the shipment should be changed)
    @PutMapping("/{trackingId}/{status}/{location}")
    public ResponseEntity<ResponseStructure<TrackingHistory>> update(@PathVariable Integer trackingId,@PathVariable ShipmentStatus status,@PathVariable String location){
        return new ResponseEntity<>(trackingHistoryService.updateTrackingHistory(trackingId, status, location),HttpStatus.OK);
    }
}