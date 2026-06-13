package com.spring.couriorAndShipment.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import com.spring.couriorAndShipment.dto.ResponseStructure;
import com.spring.couriorAndShipment.entity.Customer;
import com.spring.couriorAndShipment.exception.NoRecordException;
import com.spring.couriorAndShipment.repository.CustomerRepository;

@Service
public class CustomerService {

	@Autowired
	private CustomerRepository customerRepository;
	
	//Save
	public ResponseStructure<Customer> save(Customer customer){ 
		
		if(customerRepository.existsByEmail(customer.getEmail())) {
			throw new NoRecordException("Email Already exist Change the Email");
		}
		if(customer.getContact() == 0 ||String.valueOf(customer.getContact()).length()!=10){
			throw new NoRecordException("Contact Number should  be 10 digits");
		}
		ResponseStructure<Customer> res=new ResponseStructure<Customer>();
		res.setStatusCode(HttpStatus.CREATED.value());
		res.setMessage("Customer value inserted.");
		res.setData(customerRepository.save(customer));
		return res;
	}
	
	//fetchAll
	public ResponseStructure<List<Customer>> fetchAll(){
		ResponseStructure<List<Customer>> res=new ResponseStructure<List<Customer>>();
		List<Customer> cus=customerRepository.findAll();
		if(!cus.isEmpty()) {
			res.setStatusCode(HttpStatus.FOUND.value());
			res.setMessage("This are the Customer Details.");
			res.setData(cus);
			return res;
		}
		else {
			throw new NoRecordException("No Records avaliable");
		}
	}
	
	//GEt By ID
	public ResponseStructure<Customer> getbyId(Integer id){
		ResponseStructure<Customer> res=new ResponseStructure<Customer>();
		Optional<Customer> opt=customerRepository.findById(id);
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
	
	//get By Email
	public ResponseStructure<Customer> getbyEmail(String email){
		ResponseStructure<Customer> res=new ResponseStructure<Customer>();
		Optional<Customer> opt=customerRepository.findByEmail(email);
		if(opt.isPresent()) {
			res.setStatusCode(HttpStatus.FOUND.value());
			res.setMessage("This is the Customer Details with email : "+email);
			res.setData(opt.get());
			return res;
		}
		else {
			throw new NoRecordException("No Records avaliable");
		}
	}
	
	//update
	public ResponseStructure<Customer> update(Customer customer){
		ResponseStructure<Customer> res=new ResponseStructure<Customer>();
		if(customer.getCustomerId()==null) {
			throw new NoRecordException("Id Must be provided ");
		}
		Optional<Customer> opt=customerRepository.findById(customer.getCustomerId());
			if(opt.isPresent()) {
				res.setStatusCode(HttpStatus.OK.value());
				res.setMessage("Customer Details Updated");
				res.setData(customerRepository.save(customer));
				return res;
			}
			else {
				throw new NoRecordException("No Records avaliable");
			}
	}
	
	//delete
	public ResponseStructure<String> delete(Integer id){
		ResponseStructure<String> res=new ResponseStructure<String>();
		Optional<Customer> opt=customerRepository.findById(id);
		if(opt.isPresent()) {
			Customer cus=opt.get();
			if(cus.getShipment()!=null) {
				throw new NoRecordException("Customer has a shipment that need to be delivered");
			}
			customerRepository.delete(cus);
			res.setStatusCode(HttpStatus.FOUND.value());
			res.setMessage("The Customer Details with Id : "+id +" is deleted");
			res.setData("success");
			return res;
		}
		else {
			throw new NoRecordException("No Records avaliable");
		}
	}	
	
	
	//get By Contact
	public ResponseStructure<Customer> getbycontact(long contact){
		ResponseStructure<Customer> res=new ResponseStructure<Customer>();
		Optional<Customer> opt=customerRepository.findByContact(contact);
		if(opt.isPresent()) {
			res.setStatusCode(HttpStatus.FOUND.value());
			res.setMessage("This is the Customer Details with contact : "+contact);
			res.setData(opt.get());
			return res;
		}
		else {
			throw new NoRecordException("No Records avaliable");
		}
	}
	
	//get By Pagination
	public ResponseStructure<Page<Customer>> getByPagination(int pageNumber,int pageSize){
		ResponseStructure<Page<Customer>> res=new ResponseStructure<Page<Customer>>();
		Page<Customer>  pages=customerRepository.findAll(PageRequest.of(pageNumber, pageSize));
		if(!pages.isEmpty()) {
			res.setStatusCode(HttpStatus.OK.value());
			res.setMessage("Bank Record has been retrived by pagination");
			res.setData(pages);
			return res;
		}
		else {
			throw new NoRecordException("NO Records avialable");
		}
	}
}

