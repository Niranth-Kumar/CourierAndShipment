package com.spring.couriorAndShipment.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import com.spring.couriorAndShipment.dto.ResponseStructure;
import com.spring.couriorAndShipment.entity.PackageEntity;
import com.spring.couriorAndShipment.entity.Payment;
import com.spring.couriorAndShipment.entity.Shipment;
import com.spring.couriorAndShipment.enums.PaymentStatus;
import com.spring.couriorAndShipment.exception.NoRecordException;
import com.spring.couriorAndShipment.repository.PackageRepository;
import com.spring.couriorAndShipment.repository.ShipmentRepository;

@Service
public class PackageService {
	
	@Autowired
	private PackageRepository packageRepository;
	
	@Autowired
	private ShipmentRepository shipmentRepository;
	
	//fetch All
		public ResponseStructure<List<PackageEntity>> fetchAll(){
			ResponseStructure<List<PackageEntity>> res=new ResponseStructure<List<PackageEntity>>();
			List<PackageEntity> cus=packageRepository.findAll();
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
		public ResponseStructure<PackageEntity> getbyId(Integer id){
			ResponseStructure<PackageEntity> res=new ResponseStructure<PackageEntity>();
			Optional<PackageEntity> opt=packageRepository.findById(id);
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
		
		//Get Package By Shipment
				public ResponseStructure<PackageEntity> packageshipment(Integer shipmentId){
					ResponseStructure<PackageEntity> res=new ResponseStructure<PackageEntity>();
					
					Optional<Shipment> opt=shipmentRepository.findById(shipmentId);
						if(opt.isPresent()) {
							Shipment sh=opt.get();
							
							PackageEntity pack=sh.getPackageEntity();
							
							res.setStatusCode(HttpStatus.OK.value());
							res.setMessage("Package Found For Shipment Id : ");
							res.setData(pack);
							return res;
						}
						else {
							throw new NoRecordException("Shipment Not Found	");
						}
				}
		
		//Update Payment Status	
		public ResponseStructure<PackageEntity> update(PackageEntity packageEntity ){
			ResponseStructure<PackageEntity> res=new ResponseStructure<PackageEntity>();
			if(packageEntity.getPackageEntityId()==null) {
				throw new NoRecordException("Id Must be provided ");
			}
			Optional<PackageEntity> opt=packageRepository.findById(packageEntity.getPackageEntityId());
				if(opt.isPresent()) {
					PackageEntity pay=opt.get();
					res.setStatusCode(HttpStatus.OK.value());
					res.setMessage("PackageEntity Details Updated");
					res.setData(packageRepository.save(pay));
					return res;
				}
				else {
					throw new NoRecordException("No Records avaliable");
				}
		}	

}
