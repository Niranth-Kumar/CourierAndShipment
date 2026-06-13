package com.spring.couriorAndShipment.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;


import com.spring.couriorAndShipment.dto.ResponseStructure;
import com.spring.couriorAndShipment.entity.Customer;
import com.spring.couriorAndShipment.entity.WareHouse;
import com.spring.couriorAndShipment.exception.NoRecordException;
import com.spring.couriorAndShipment.repository.WareHouseRepository;

@Service
public class WareHouseService {
	
	@Autowired
	private WareHouseRepository wareHouseRepository;
	
	
	//save
	public ResponseStructure<WareHouse> save(WareHouse wh){ 
		ResponseStructure<WareHouse> res=new ResponseStructure<WareHouse>();
		
		if(wareHouseRepository.existsByContact(wh.getContact())) {
			throw new NoRecordException("Contact Already exist Change the contact Number");
		}
		
		if(wh.getContact() == 0 ||String.valueOf(wh.getContact()).length()!=10){
			throw new NoRecordException("Contact Number should  be 10 digits");
		}
		res.setStatusCode(HttpStatus.CREATED.value());
		res.setMessage("Warehouse value inserted .");
		res.setData(wareHouseRepository.save(wh));
		return res;
	}
	
	//get all 
	public ResponseStructure<List<WareHouse>> fetchAll(){
		ResponseStructure<List<WareHouse>> res=new ResponseStructure<List<WareHouse>>();
		List<WareHouse> wh=wareHouseRepository.findAll();
		if(!wh.isEmpty()) {
			res.setStatusCode(HttpStatus.FOUND.value());
			res.setMessage("This are the WareHouse Details.");
			res.setData(wh);
			return res;
		}
		else {
			throw new NoRecordException("No Records avaliable");
		}
	}
	
	//get by id
	public ResponseStructure<WareHouse> getbyId(Integer id){
		ResponseStructure<WareHouse> res=new ResponseStructure<WareHouse>();
		Optional<WareHouse> opt=wareHouseRepository.findById(id);
		if(opt.isPresent()) {
			res.setStatusCode(HttpStatus.FOUND.value());
			res.setMessage("This is the Customer Details with Id : "+id);
			res.setData(opt.get());
			return res;
		}
		else {
			throw new NoRecordException("No Records avaliable");
		}
	}
	
	//get by location
	public ResponseStructure<List<WareHouse>> getbyEmail(String loc){
		ResponseStructure<List<WareHouse>> res=new ResponseStructure<List<WareHouse>>();
		List<WareHouse> wh=wareHouseRepository.getByWareHouseLocation(loc);
		if(!wh.isEmpty()) {
			res.setStatusCode(HttpStatus.FOUND.value());
			res.setMessage("This is the WareHouse Details with Id : "+loc);
			res.setData(wh);
			return res;
		}
		else {
			throw new NoRecordException("No Records avaliable");
		}
	}
	
	//getbyCapcity
	public ResponseStructure<List<WareHouse>> getbyCapacity(double cap){
		ResponseStructure<List<WareHouse>> res=new ResponseStructure<List<WareHouse>>();
		List<WareHouse> wh=wareHouseRepository.findByCapacityGreaterThan(cap);
		if(!wh.isEmpty()) {
			res.setStatusCode(HttpStatus.FOUND.value());
			res.setMessage("This is the WareHouse Details with capacity greater than : "+cap);
			res.setData(wh);
			return res;
		}
		else {
			throw new NoRecordException("No Records avaliable");
		}
	}
	
	//update
	public ResponseStructure<WareHouse> update(WareHouse wareHouse){
		ResponseStructure<WareHouse> res=new ResponseStructure<WareHouse>();
		if(wareHouse.getWareHouseId()==null) {
			throw new NoRecordException("Id Must be provided ");
		}
		Optional<WareHouse> opt=wareHouseRepository.findById(wareHouse.getWareHouseId());
			if(opt.isPresent()) {
				res.setStatusCode(HttpStatus.OK.value());
				res.setMessage("Customer Details Updated");
				res.setData(wareHouseRepository.save(wareHouse));
				return res;
			}
			else {
				throw new NoRecordException("No Records avaliable");
			}
	}
	
	//delete
	public ResponseStructure<String> delete(Integer id){
		ResponseStructure<String> res=new ResponseStructure<String>();
		Optional<WareHouse> opt=wareHouseRepository.findById(id);
		if(opt.isPresent()) {
			
			WareHouse warehouse=opt.get();
			if(!warehouse.getShipment().isEmpty()) {
				throw new NoRecordException("Warehouse cannot be deleted because shipments exist");
			}
			wareHouseRepository.delete(warehouse);
			res.setStatusCode(HttpStatus.FOUND.value());
			res.setMessage("The WareHouse Details with Id : "+id +" is deleted");
			res.setData("success");
			return res;
		}
		else {
			throw new NoRecordException("Ware House Not Found");
		}
	}	
	
}
	
