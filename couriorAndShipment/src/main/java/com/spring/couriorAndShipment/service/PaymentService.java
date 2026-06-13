package com.spring.couriorAndShipment.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import com.spring.couriorAndShipment.dto.ResponseStructure;
import com.spring.couriorAndShipment.entity.DeliverAgent;
import com.spring.couriorAndShipment.entity.Payment;
import com.spring.couriorAndShipment.entity.Shipment;
import com.spring.couriorAndShipment.enums.PaymentStatus;
import com.spring.couriorAndShipment.exception.NoRecordException;
import com.spring.couriorAndShipment.repository.PaymentRepository;

@Service
public class PaymentService {
	
	@Autowired
	private PaymentRepository paymentRepository;
	
	//fetch All
	public ResponseStructure<List<Payment>> fetchAll(){
		ResponseStructure<List<Payment>> res=new ResponseStructure<List<Payment>>();
		List<Payment> cus=paymentRepository.findAll();
		if(!cus.isEmpty()) {
			res.setStatusCode(HttpStatus.OK.value());
			res.setMessage("This are the DeliverAgent Details.");
			res.setData(cus);
			return res;
		}
		else {
			throw new NoRecordException("No Records avaliable");
		}
	}
	
	//Get By ID
	public ResponseStructure<Payment> getbyId(Integer id){
		ResponseStructure<Payment> res=new ResponseStructure<Payment>();
		Optional<Payment> opt=paymentRepository.findById(id);
		if(opt.isPresent()) {
			res.setStatusCode(HttpStatus.OK.value());
			res.setMessage("This is the DeliverAgent Details with Id : "+id);
			res.setData(opt.get());
			return res;
		}
		else {
			throw new NoRecordException("No Records avaliable");
		}
	}
	
	//Update Payment Status
	
	public ResponseStructure<Payment> update(Payment payment,PaymentStatus status ){
		ResponseStructure<Payment> res=new ResponseStructure<Payment>();
		if(payment.getPaymentId()==null) {
			throw new NoRecordException("Id Must be provided ");
		}
		Optional<Payment> opt=paymentRepository.findById(payment.getPaymentId());
			if(opt.isPresent()) {
				Payment pay=opt.get();
				pay.setPaymentStatus(status);
				res.setStatusCode(HttpStatus.OK.value());
				res.setMessage("Deliver Agent Details Updated");
				res.setData(paymentRepository.save(pay));
				return res;
			}
			else {
				throw new NoRecordException("No Records avaliable");
			}
	}
	
	//cancel Payment
	public ResponseStructure<Payment> CancelPayment(Payment payment,PaymentStatus status ){
		ResponseStructure<Payment> res=new ResponseStructure<Payment>();
		if(payment.getPaymentId()==null) {
			throw new NoRecordException("Id Must be provided ");
		}
		Optional<Payment> opt=paymentRepository.findById(payment.getPaymentId());
			if(opt.isPresent()) {
				Payment pay=opt.get();
				pay.setPaymentStatus(PaymentStatus.CANCELED);
				res.setStatusCode(HttpStatus.OK.value());
				res.setMessage("Payment Status Updated");
				res.setData(paymentRepository.save(payment));
				return res;
			}
			else {
				throw new NoRecordException("No Records avaliable");
			}
	}
	
}
