package com.spring.couriorAndShipment.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;


import com.spring.couriorAndShipment.dto.ResponseStructure;
import com.spring.couriorAndShipment.entity.DeliverAgent;
import com.spring.couriorAndShipment.entity.Shipment;
import com.spring.couriorAndShipment.entity.WareHouse;
import com.spring.couriorAndShipment.exception.NoRecordException;
import com.spring.couriorAndShipment.repository.DeliveryAgentRepository;

@Service
public class DeliveryAgentService {
	
	@Autowired
	private DeliveryAgentRepository deliveryAgentRepository;
	
		//Save
		public ResponseStructure<DeliverAgent> save(DeliverAgent deliverAgent){ 
			ResponseStructure<DeliverAgent> res=new ResponseStructure<DeliverAgent>();
			
			if(deliveryAgentRepository.existsByContact(deliverAgent.getContact())) {
				throw new NoRecordException("Contact Already exist Change the contact Number");
			}
			
			if(deliverAgent.getContact() == 0 ||String.valueOf(deliverAgent.getContact()).length()!=10){
				throw new NoRecordException("Contact Number should  be 10 digits");
			}
			
			if(deliveryAgentRepository.existsByVechileNo(deliverAgent.getVechileNo())) {
				throw new NoRecordException("Vechile Number Already exist Change the contact Number");

			}
			res.setStatusCode(HttpStatus.CREATED.value());
			res.setMessage("DeliverAgent value inserted.");
			res.setData(deliveryAgentRepository.save(deliverAgent));
			return res;
		}
		
		//fetch All
		public ResponseStructure<List<DeliverAgent>> fetchAll(){
			ResponseStructure<List<DeliverAgent>> res=new ResponseStructure<List<DeliverAgent>>();
			List<DeliverAgent> cus=deliveryAgentRepository.findAll();
			if(!cus.isEmpty()) {
				res.setStatusCode(HttpStatus.FOUND.value());
				res.setMessage("This are the DeliverAgent Details.");
				res.setData(cus);
				return res;
			}
			else {
				throw new NoRecordException("No Records avaliable");
			}
		}
		
		//Get By ID
		public ResponseStructure<DeliverAgent> getbyId(Integer id){
			ResponseStructure<DeliverAgent> res=new ResponseStructure<DeliverAgent>();
			Optional<DeliverAgent> opt=deliveryAgentRepository.findById(id);
			if(opt.isPresent()) {
				res.setStatusCode(HttpStatus.FOUND.value());
				res.setMessage("This is the DeliverAgent Details with Id : "+id);
				res.setData(opt.get());
				return res;
			}
			else {
				throw new NoRecordException("No Records avaliable");
			}
		}
		
		//get By vechile No
		public ResponseStructure<DeliverAgent> getbyEmail(String vechileNo){
			ResponseStructure<DeliverAgent> res=new ResponseStructure<DeliverAgent>();
			Optional<DeliverAgent> opt=deliveryAgentRepository.findByVechileNo(vechileNo);
			if(opt.isPresent()) {
				res.setStatusCode(HttpStatus.FOUND.value());
				res.setMessage("This is the DeliverAgent Details with vechileNo : "+vechileNo);
				res.setData(opt.get());
				return res;
			}
			else {
				throw new NoRecordException("No Records avaliable");
			}
		}
		
		
		//get By Contact
		public ResponseStructure<DeliverAgent> finbycontact(long contact){
			ResponseStructure<DeliverAgent> res=new ResponseStructure<DeliverAgent>();
			Optional<DeliverAgent> opt=deliveryAgentRepository.findByContact(contact);
			if(opt.isPresent()) {
				res.setStatusCode(HttpStatus.FOUND.value());
				res.setMessage("This is the DeliverAgent Details with contact : "+contact);
				res.setData(opt.get());
				return res;
			}
			
			else {
				throw new NoRecordException("No Records avaliable");
			}
		}
		
		
		//find By Rating Greater Than
		public ResponseStructure<List<DeliverAgent>> getbyCapacity(double rating){
			ResponseStructure<List<DeliverAgent>> res=new ResponseStructure<List<DeliverAgent>>();
			List<DeliverAgent> wh=deliveryAgentRepository.findByRatingGreaterThan(rating);
			if(!wh.isEmpty()) {
				res.setStatusCode(HttpStatus.FOUND.value());
				res.setMessage("This is the WareHouse Details with capacity greater than : "+rating);
				res.setData(wh);
				return res;
			}
			else {
				throw new NoRecordException("No Records avaliable");
			}
		}
		
		
		//Sort BY Rating Descending order
		public ResponseStructure<List<DeliverAgent>> sortAccounts(String rating){

		    ResponseStructure<List<DeliverAgent>> res =new ResponseStructure<>();

		    List<DeliverAgent> delAgents =deliveryAgentRepository.findAll(Sort.by(rating).descending());

		    res.setStatusCode(HttpStatus.OK.value());
		    res.setMessage("Accounts Sorted");
		    res.setData(delAgents);

		    return res;
		}
		
		
		
		
				//update
				public ResponseStructure<DeliverAgent> update(DeliverAgent deliverAgent){
					ResponseStructure<DeliverAgent> res=new ResponseStructure<DeliverAgent>();
					if(deliverAgent.getDeliverAgentId()==null) {
						throw new NoRecordException("Id Must be provided ");
					}
					Optional<DeliverAgent> opt=deliveryAgentRepository.findById(deliverAgent.getDeliverAgentId());
						if(opt.isPresent()) {
							res.setStatusCode(HttpStatus.OK.value());
							res.setMessage("Deliver Agent Details Updated");
							res.setData(deliveryAgentRepository.save(deliverAgent));
							return res;
						}
						else {
							throw new NoRecordException("No Records avaliable");
						}
				}
				
				//delete
				public ResponseStructure<String> delete(Integer id){
					ResponseStructure<String> res=new ResponseStructure<String>();
					Optional<DeliverAgent> opt=deliveryAgentRepository.findById(id);
					if(opt.isPresent()) {
						DeliverAgent DA=opt.get();
						if(DA.getShipment()!=null) {
							throw new NoRecordException("Delivery Agent Cant be deleted");
						}
						deliveryAgentRepository.delete(opt.get());
						res.setStatusCode(HttpStatus.FOUND.value());
						res.setMessage("The Delivery Agent Details with Id : "+id +" is deleted");
						res.setData("success");
						return res;
					}
					else {
						throw new NoRecordException("No Records avaliable");
					}
				}	
				
				//update status
				public ResponseStructure<DeliverAgent> updateStatus( Integer id,boolean status){
					ResponseStructure<DeliverAgent> res=new ResponseStructure<DeliverAgent>();
					
					Optional<DeliverAgent> opt=deliveryAgentRepository.findById(id);
						if(opt.isPresent()) {
							DeliverAgent agent=opt.get();
							agent.setAvailibiltyStatus(status);
							res.setStatusCode(HttpStatus.OK.value());
							res.setMessage("Deliver Agent Details Updated");
							res.setData(deliveryAgentRepository.save(agent));
							return res;
						}
						else {
							throw new NoRecordException("No Records avaliable");
						}
				}

}
