package com.spring.couriorAndShipment.controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.spring.couriorAndShipment.dto.ResponseStructure;
import com.spring.couriorAndShipment.entity.DeliverAgent;
import com.spring.couriorAndShipment.entity.PackageEntity;
import com.spring.couriorAndShipment.entity.Payment;
import com.spring.couriorAndShipment.entity.Shipment;
import com.spring.couriorAndShipment.entity.TrackingHistory;
import com.spring.couriorAndShipment.entity.WareHouse;
import com.spring.couriorAndShipment.enums.PaymentStatus;
import com.spring.couriorAndShipment.enums.ShipmentStatus;
import com.spring.couriorAndShipment.service.DeliveryAgentService;
import com.spring.couriorAndShipment.service.PackageService;
import com.spring.couriorAndShipment.service.PaymentService;
import com.spring.couriorAndShipment.service.ShipmentService;
import com.spring.couriorAndShipment.service.TrackingHistoryService;
import com.spring.couriorAndShipment.service.WareHouseService;

@RestController
@RequestMapping("/deliveryAgent")
public class DeliveryAgentController {

    @Autowired
    private DeliveryAgentService deliveryAgentService;

    //Save
    @PostMapping
    public ResponseEntity<ResponseStructure<DeliverAgent>> save(@RequestBody DeliverAgent deliverAgent){
        return new ResponseEntity<>(deliveryAgentService.save(deliverAgent),HttpStatus.CREATED);
    }

    //fetch All
    @GetMapping
    public ResponseEntity<ResponseStructure<List<DeliverAgent>>> fetchAll(){
        return new ResponseEntity<>(deliveryAgentService.fetchAll(),HttpStatus.OK);
    }

    //Get By ID
    @GetMapping("/{id}")
    public ResponseEntity<ResponseStructure<DeliverAgent>> getById(@PathVariable Integer id){
        return new ResponseEntity<>(deliveryAgentService.getbyId(id),HttpStatus.OK);
    }

    //get By vechile No
    @GetMapping("/vehicle/{vehicleNo}")
    public ResponseEntity<ResponseStructure<DeliverAgent>> getByVehicle(@PathVariable String vehicleNo){
        return new ResponseEntity<>(deliveryAgentService.getbyEmail(vehicleNo),HttpStatus.OK);
    }

    //get By Contact
    @GetMapping("/contact/{contact}")
    public ResponseEntity<ResponseStructure<DeliverAgent>> getByContact(@PathVariable long contact){
        return new ResponseEntity<>(deliveryAgentService.finbycontact(contact),HttpStatus.OK);
    }

    //find By Rating Greater Than
    @GetMapping("/rating/{rating}")
    public ResponseEntity<ResponseStructure<List<DeliverAgent>>> getByRating(@PathVariable double rating){
        return new ResponseEntity<>(deliveryAgentService.getbyCapacity(rating),HttpStatus.OK);
    }

    //Sort BY Rating Descending order
    @GetMapping("/sort/{field}")
    public ResponseEntity<ResponseStructure<List<DeliverAgent>>> sort(@PathVariable String field){
        return new ResponseEntity<>(deliveryAgentService.sortAccounts(field),HttpStatus.OK);
    }

    //update
    @PutMapping
    public ResponseEntity<ResponseStructure<DeliverAgent>> update(@RequestBody DeliverAgent deliverAgent){
        return new ResponseEntity<>(deliveryAgentService.update(deliverAgent),HttpStatus.OK);
    }

    //update status
    @PutMapping("/status/{id}/{status}")
    public ResponseEntity<ResponseStructure<DeliverAgent>> updateStatus(@PathVariable Integer id,@PathVariable boolean status){
        return new ResponseEntity<>(deliveryAgentService.updateStatus(id, status),HttpStatus.OK);
    }

    //delete
    @DeleteMapping("/{id}")
    public ResponseEntity<ResponseStructure<String>> delete(@PathVariable Integer id){
        return new ResponseEntity<>(deliveryAgentService.delete(id),HttpStatus.OK);
    }
}