package com.spring.couriorAndShipment.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import com.spring.couriorAndShipment.dto.ResponseStructure;
import com.spring.couriorAndShipment.entity.DeliverAgent;
import com.spring.couriorAndShipment.entity.PackageEntity;
import com.spring.couriorAndShipment.entity.Shipment;
import com.spring.couriorAndShipment.entity.TrackingHistory;
import com.spring.couriorAndShipment.enums.ShipmentStatus;
import com.spring.couriorAndShipment.exception.NoRecordException;
import com.spring.couriorAndShipment.repository.ShipmentRepository;
import com.spring.couriorAndShipment.repository.TrackingHistoryRepository;

@Service
public class TrackingHistoryService {

	@Autowired
	private TrackingHistoryRepository trackingHistoryRepository;
	
	@Autowired
	private ShipmentRepository shipmentRepository;
	
	//fetch All
			public ResponseStructure<List<TrackingHistory>> fetchAll(){
				ResponseStructure<List<TrackingHistory>> res=new ResponseStructure<List<TrackingHistory>>();
				List<TrackingHistory> cus=trackingHistoryRepository.findAll();
				if(!cus.isEmpty()) {
					res.setStatusCode(HttpStatus.OK.value());
					res.setMessage("This are the PackageEntity Details.");
					res.setData(cus);
					return res;
				}
				else {
					throw new NoRecordException("No Records avaliable");
				}
			}
			
			//Get By ID
			public ResponseStructure<TrackingHistory> getbyId(Integer id){
				ResponseStructure<TrackingHistory> res=new ResponseStructure<TrackingHistory>();
				Optional<TrackingHistory> opt=trackingHistoryRepository.findById(id);
				if(opt.isPresent()) {
					res.setStatusCode(HttpStatus.OK.value());
					res.setMessage("This is the PackageEntity Details with Id : "+id);
					res.setData(opt.get());
					return res;
				}
				else {
					throw new NoRecordException("No Records avaliable");
				}
			}
			
			//Get By TrackingNo
			public ResponseStructure<TrackingHistory> getbyEmail(String trackingNo){
				ResponseStructure<TrackingHistory> res=new ResponseStructure<TrackingHistory>();
				Optional<TrackingHistory> opt=trackingHistoryRepository.findByShipmentTrackingNo(trackingNo);
				if(opt.isPresent()) {
					res.setStatusCode(HttpStatus.FOUND.value());
					res.setMessage("This is the DeliverAgent Details with vechileNo : "+trackingNo);
					res.setData(opt.get());
					return res;
				}
				else {
					throw new NoRecordException("No Records avaliable");
				}
			}
			
			//Get By Status
			public ResponseStructure<List<TrackingHistory>> getTrackingHistoryByStatus(ShipmentStatus status){

			    ResponseStructure<List<TrackingHistory>> res =new ResponseStructure<>();

			    List<TrackingHistory> tracking =trackingHistoryRepository.findByStatus(status);

			    if(!tracking.isEmpty()){

			        res.setStatusCode(HttpStatus.OK.value());

			        res.setMessage("Tracking History Found");

			        res.setData(tracking);

			        return res;
			    }
			    else{
			        throw new NoRecordException("No Records Available");
			    }
			}
			
			//get By Shipment
			public ResponseStructure<List<TrackingHistory>> getTrackingByShipment(Integer shipmentId){

			    ResponseStructure<List<TrackingHistory>> res =new ResponseStructure<>();

			    List<TrackingHistory> tracking =trackingHistoryRepository.findByShipmentShipmentId(shipmentId);

			    if(!tracking.isEmpty()){

			        res.setStatusCode(HttpStatus.OK.value());

			        res.setMessage("Tracking History Found For Shipment Id : " + shipmentId);

			        res.setData(tracking);

			        return res;
			    }
			    else{
			        throw new NoRecordException("No Records Available");
			    }
			}
			
			//update Tracking History(Status of the shipment should be changed)
			public ResponseStructure<TrackingHistory>updateTrackingHistory(Integer trackingId,
					ShipmentStatus status,String currentLocation) {

			    ResponseStructure<TrackingHistory> res =new ResponseStructure<>();

			    Optional<TrackingHistory> opt = trackingHistoryRepository.findById(trackingId);

			            

			    if(opt.isPresent()){

			    	TrackingHistory tracking =opt.get();
			        tracking.setStatus(status);
			        tracking.setLocation(currentLocation);

			        Shipment shipment =tracking.getShipment();

			        shipment.setStatus(status);
			        shipmentRepository.save(shipment);			                

			        res.setStatusCode(HttpStatus.OK.value());
			        res.setMessage( "Tracking History Updated");
			        res.setData(trackingHistoryRepository.save(tracking));
			        return res;
			    }
			    else{
			        throw new NoRecordException( "Tracking History Not Found");
			    }
			}
}
