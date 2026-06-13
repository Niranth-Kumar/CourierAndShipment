package com.spring.couriorAndShipment.controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.spring.couriorAndShipment.dto.ResponseStructure;
import com.spring.couriorAndShipment.entity.Shipment;
import com.spring.couriorAndShipment.entity.WareHouse;
import com.spring.couriorAndShipment.enums.ShipmentStatus;
import com.spring.couriorAndShipment.service.ShipmentService;

@RestController
@RequestMapping("/shipment")
public class ShipmentController {

    @Autowired
    private ShipmentService shipmentService;

    //save
    @PostMapping
    public ResponseEntity<ResponseStructure<Shipment>> save(@RequestBody Shipment shipment){
        return new ResponseEntity<>(shipmentService.save(shipment),HttpStatus.CREATED);
    }

    //fetch All
    @GetMapping
    public ResponseEntity<ResponseStructure<List<Shipment>>> fetchAll(){
        return new ResponseEntity<>(shipmentService.fetchAll(),HttpStatus.OK);
    }

    //Get By ID
    @GetMapping("/{id}")
    public ResponseEntity<ResponseStructure<Shipment>> getById(@PathVariable Integer id){
        return new ResponseEntity<>(shipmentService.getbyId(id),HttpStatus.OK);
    }

    //get By Tracking No
    @GetMapping("/tracking/{trackingNo}")
    public ResponseEntity<ResponseStructure<Shipment>> getByTracking(@PathVariable String trackingNo){
        return new ResponseEntity<>(shipmentService.getbyEmail(trackingNo),HttpStatus.OK);
    }

    //update Status
    @PutMapping("/status/{id}/{status}")
    public ResponseEntity<ResponseStructure<Shipment>> updateStatus(@PathVariable Integer id,@PathVariable ShipmentStatus status){
        return new ResponseEntity<>(shipmentService.updateStatus(id, status),HttpStatus.OK);
    }

    //Assign Delivery Agent(update Of Delivery Agent)
    @PutMapping("/assignAgent/{shipmentId}/{agentId}")
    public ResponseEntity<ResponseStructure<Shipment>> assignAgent(@PathVariable Integer shipmentId,@PathVariable Integer agentId){
        return new ResponseEntity<>(shipmentService.assignDeliveryAgent(shipmentId, agentId),HttpStatus.OK);
    }
    
    //update WareHouse
    @PutMapping("/shipment/{shipmentId}/warehouse/{warehouseId}")
    public ResponseEntity<ResponseStructure<Shipment>> updateWarehouse(@PathVariable Integer shipmentId,@PathVariable Integer warehouseId){

        return new ResponseEntity<ResponseStructure<Shipment>>(shipmentService.updateWarehouse(shipmentId, warehouseId),HttpStatus.OK);
    }

    //Delete Shipment
    @DeleteMapping("/{id}")
    public ResponseEntity<ResponseStructure<String>> delete(@PathVariable Integer id){
        return new ResponseEntity<>(shipmentService.delete(id),HttpStatus.OK);
    }

    //GET shipment of customers
    @GetMapping("/customer/{customerId}")
    public ResponseEntity<ResponseStructure<List<Shipment>>> getByCustomer(@PathVariable Integer customerId){
        return new ResponseEntity<>(shipmentService.getShipmentByCustomer(customerId),HttpStatus.OK);
    }

    //Get Shipment By WareHouse
    @GetMapping("/warehouse/{warehouseId}")
    public ResponseEntity<ResponseStructure<Shipment>> getByWarehouse(@PathVariable Integer warehouseId){
        return new ResponseEntity<>(shipmentService.getShipmentByWareHouse(warehouseId),HttpStatus.OK);
    }

    //Get Shipment Assigned to a DeliveryAgent
    @GetMapping("/agent/{agentId}")
    public ResponseEntity<ResponseStructure<Shipment>> getByAgent(@PathVariable Integer agentId){
        return new ResponseEntity<>(shipmentService.getShipmentByAgent(agentId),HttpStatus.OK);
    }

    //Get Shipment Source And Destination
    @GetMapping("/source/{source}/destination/{destination}")
    public ResponseEntity<ResponseStructure<List<Shipment>>> getBySourceDestination(@PathVariable String source,@PathVariable String destination){
        return new ResponseEntity<>(shipmentService.getShipmentBySourceAndDestination(source, destination),HttpStatus.OK);
    }

    //get By Deliver Date
    @GetMapping("/deliveryDate/{date}")
    public ResponseEntity<ResponseStructure<List<Shipment>>> getByDeliveryDate(@PathVariable String date){
        return new ResponseEntity<>(shipmentService.getShipmentByDeliverDate(date),HttpStatus.OK);
    }

    //get By Pagination and Sort
    @GetMapping("/page/{pageNumber}/{pageSize}/{field}")
    public ResponseEntity<ResponseStructure<Page<Shipment>>> pagination(@PathVariable int pageNumber,@PathVariable int pageSize,@PathVariable String field){
        return new ResponseEntity<>(shipmentService.getByPagination(pageNumber, pageSize, field),HttpStatus.OK);
    }
}