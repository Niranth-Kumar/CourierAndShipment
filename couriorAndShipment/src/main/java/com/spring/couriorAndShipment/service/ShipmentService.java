package com.spring.couriorAndShipment.service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import com.spring.couriorAndShipment.dto.ResponseStructure;
import com.spring.couriorAndShipment.entity.Customer;
import com.spring.couriorAndShipment.entity.DeliverAgent;
import com.spring.couriorAndShipment.entity.Shipment;
import com.spring.couriorAndShipment.entity.TrackingHistory;
import com.spring.couriorAndShipment.entity.WareHouse;
import com.spring.couriorAndShipment.enums.PaymentStatus;
import com.spring.couriorAndShipment.enums.ShipmentStatus;
import com.spring.couriorAndShipment.exception.NoRecordException;
import com.spring.couriorAndShipment.repository.CustomerRepository;
import com.spring.couriorAndShipment.repository.DeliveryAgentRepository;
import com.spring.couriorAndShipment.repository.ShipmentRepository;
import com.spring.couriorAndShipment.repository.TrackingHistoryRepository;
import com.spring.couriorAndShipment.repository.WareHouseRepository;

@Service
public class ShipmentService {

	@Autowired
	private ShipmentRepository shipmentRepository;

	@Autowired
	private DeliveryAgentRepository deliveryAgentRepository;

	@Autowired
	private WareHouseRepository wareHouseRepository;

	@Autowired
	private CustomerRepository customerRepository;

	@Autowired
	private TrackingHistoryRepository trackingHistoryRepository;

	// save
	public ResponseStructure<Shipment> save(Shipment shipment) {

		ResponseStructure<Shipment> res = new ResponseStructure<>();

		if (shipment.getCustomer() == null || shipment.getWareHouse() == null || shipment.getPackageEntity() == null
				|| shipment.getPayment() == null || shipment.getDeliverAgent() == null) {

			throw new NoRecordException(
					"Customer, Warehouse, PackageEntity,Payment,Delivery Agent,TrackingHistory must be provided");
		}

		if (shipmentRepository.existsByTrackingNo(shipment.getTrackingNo())) {

			throw new NoRecordException("Tracking Number already exists");
		}

//	    //default status
//	    shipment.setStatus(ShipmentStatus.CREATED);

		// FETCH EXISTING CUSTOMER
		Optional<Customer> customeropt = customerRepository.findById(shipment.getCustomer().getCustomerId());
		if (customeropt.isEmpty()) {
			throw new NoRecordException(
					"Customer With this Customer ID Does Not  exist" + shipment.getCustomer().getCustomerId());
		}

		// FETCH EXISTING WAREHOUSE
		Optional<WareHouse> warehouseopt = wareHouseRepository.findById(shipment.getWareHouse().getWareHouseId());
		if (warehouseopt.isEmpty()) {
			throw new NoRecordException(
					"WareHouse With this WareHouse ID Does Not  exist" + shipment.getWareHouse().getWareHouseId());

		}

		Optional<DeliverAgent> DelivaeryAgentopt = deliveryAgentRepository
				.findById(shipment.getDeliverAgent().getDeliverAgentId());
		if (DelivaeryAgentopt.isEmpty()) {
			throw new NoRecordException(
					"DeliveryAgent With this ID Does Not  exist" + shipment.getDeliverAgent().getDeliverAgentId());
		}

		shipment.setCustomer(customeropt.get());

		shipment.setWareHouse(warehouseopt.get());

		if (DelivaeryAgentopt.get().isAvailibiltyStatus()) {
			shipment.setDeliverAgent(DelivaeryAgentopt.get());
			DelivaeryAgentopt.get().setAvailibiltyStatus(false);
			deliveryAgentRepository.save(DelivaeryAgentopt.get());
		} else {
			throw new NoRecordException("DeliveryAgent With this ID" + shipment.getDeliverAgent().getDeliverAgentId()
					+ "is not availaable for Delivery");
		}

		// PRICE CALCULATION
		double amount = 0;

		// fragile item charge
		if (shipment.getPackageEntity().isFragile()) {

			amount += 100;
		}

		// weight charge
		amount += shipment.getWeight() * 10;

		// distance charge
		String address = shipment.getDestination();
		switch (address.toLowerCase()) {
		case "hubbli":
			amount += 80;
			break;

		case "mysure":
			amount += 120;
			break;

		case "ramnagara":
			amount += 100;
			break;

		case "shivamogga":
			amount += 150;
			break;

		case "mandya":
			amount += 110;
			break;

		case "davngere":
			amount += 140;
			break;

		default:
			amount += 200;
		}

		// set payment amount
		shipment.getPayment().setAmount(amount);

		// SAVE SHIPMENT
		Shipment savedShipment = shipmentRepository.save(shipment);

		// CREATE TRACKING HISTORY
		TrackingHistory history = new TrackingHistory();

		history.setLocation(savedShipment.getSource());

		history.setRemarks("Shipment Created");

		history.setStatus(ShipmentStatus.CREATED);

		history.setShipment(savedShipment);

		// SAVE TRACKING HISTORY
		trackingHistoryRepository.save(history);

		res.setStatusCode(HttpStatus.CREATED.value());

		res.setMessage("Shipment Saved Successfully");

		res.setData(savedShipment);

		return res;
	}

	// fetch All
	public ResponseStructure<List<Shipment>> fetchAll() {
		ResponseStructure<List<Shipment>> res = new ResponseStructure<List<Shipment>>();
		List<Shipment> cus = shipmentRepository.findAll();
		if (!cus.isEmpty()) {
			res.setStatusCode(HttpStatus.FOUND.value());
			res.setMessage("This are the DeliverAgent Details.");
			res.setData(cus);
			return res;
		} else {
			throw new NoRecordException("No Records avaliable");
		}
	}

	// Get By ID
	public ResponseStructure<Shipment> getbyId(Integer id) {
		ResponseStructure<Shipment> res = new ResponseStructure<Shipment>();
		Optional<Shipment> opt = shipmentRepository.findById(id);
		if (opt.isPresent()) {
			res.setStatusCode(HttpStatus.FOUND.value());
			res.setMessage("This is the DeliverAgent Details with Id : " + id);
			res.setData(opt.get());
			return res;
		} else {
			throw new NoRecordException("No Records avaliable");
		}
	}

	// get By Tracking No
	public ResponseStructure<Shipment> getbyEmail(String trackingNo) {
		ResponseStructure<Shipment> res = new ResponseStructure<Shipment>();
		Optional<Shipment> opt = shipmentRepository.findByTrackingNo(trackingNo);
		if (opt.isPresent()) {
			res.setStatusCode(HttpStatus.FOUND.value());
			res.setMessage("This is the DeliverAgent Details with vechileNo : " + trackingNo);
			res.setData(opt.get());
			return res;
		} else {
			throw new NoRecordException("No Records avaliable");
		}
	}

	// update Status
	public ResponseStructure<Shipment> updateStatus(Integer id, ShipmentStatus status) {
		ResponseStructure<Shipment> res = new ResponseStructure<Shipment>();

		Optional<Shipment> opt = shipmentRepository.findById(id);
		if (opt.isPresent()) {
			Shipment shipment = opt.get();
			shipment.setStatus(status);
			// To make delivered agent available again
			if (status == ShipmentStatus.DELIVERED || status == ShipmentStatus.CANCELLED) {
				shipment.getPayment().setPaymentStatus(PaymentStatus.SUCCESS);
				DeliverAgent agent = shipment.getDeliverAgent();

				if (agent != null) {

					agent.setAvailibiltyStatus(true);

					deliveryAgentRepository.save(agent);
				}
			}
			res.setStatusCode(HttpStatus.OK.value());
			res.setMessage("Deliver Agent along with the shipment status  Details Updated");
			res.setData(shipmentRepository.save(shipment));
			return res;
		} else {
			throw new NoRecordException("No Records avaliable");
		}
	}

	// Assign Delivery Agent(update Of Delivery Agent)

	public ResponseStructure<Shipment> assignDeliveryAgent(Integer shipmentId, Integer agentId) {

		ResponseStructure<Shipment> res = new ResponseStructure<>();

		Optional<Shipment> shipmentOpt = shipmentRepository.findById(shipmentId);

		Optional<DeliverAgent> agentOpt = deliveryAgentRepository.findById(agentId);

		if (shipmentOpt.isEmpty()) {
			throw new NoRecordException("Shipment Not Found");
		}

		// check agent
		if (agentOpt.isEmpty()) {
			throw new NoRecordException("Delivery Agent Not Found");
		}

		// old agent sattus update
		Shipment shipment = shipmentOpt.get();
		if (shipment.getDeliverAgent() != null) {
			DeliverAgent oldAgent = shipment.getDeliverAgent();
			oldAgent.setAvailibiltyStatus(true);
			deliveryAgentRepository.save(oldAgent);
		}

		// assing new agent
		DeliverAgent agent = agentOpt.get();
		if (!agent.isAvailibiltyStatus()) {
			throw new NoRecordException("Agent is unavailable");
		}
		shipment.setDeliverAgent(agent);
		agent.setAvailibiltyStatus(false);

		deliveryAgentRepository.save(agent);

		res.setStatusCode(HttpStatus.OK.value());
		res.setMessage("Delivery Agent Assigned");
		res.setData(shipmentRepository.save(shipment));
		return res;
	}

	// Assign warehouse

	public ResponseStructure<Shipment> assignWareHouse(Integer shipmentId, Integer warehouseid) {

		ResponseStructure<Shipment> res = new ResponseStructure<>();

		Optional<Shipment> shipmentOpt = shipmentRepository.findById(shipmentId);

		Optional<WareHouse> warehouseopt = wareHouseRepository.findById(warehouseid);

		if (shipmentOpt.isPresent()) {
			if (warehouseopt.isPresent()) {

				Shipment shipment = shipmentOpt.get();

				WareHouse warehouse = warehouseopt.get();

				if (warehouse.getCapacity() < shipment.getWeight()) {
					throw new NoRecordException("Warehouse capacity is insufficient");
				}

				shipment.setWareHouse(warehouse);

				warehouse.setCapacity(warehouse.getCapacity() - shipment.getWeight());

				wareHouseRepository.save(warehouse);

				res.setStatusCode(HttpStatus.OK.value());
				res.setMessage("Delivery Agent Assigned");
				res.setData(shipmentRepository.save(shipment));
				return res;
			} else {
				throw new NoRecordException("No Records avaliable");
			}
		} else {
			throw new NoRecordException("No Records avaliable");
		}
	}

	// update ware House
	public ResponseStructure<Shipment> updateWarehouse(Integer shipmentId, Integer warehouseId) {

		ResponseStructure<Shipment> res = new ResponseStructure<>();

		Optional<Shipment> shipmentOpt = shipmentRepository.findById(shipmentId);
		Optional<WareHouse> warehouseOpt = wareHouseRepository.findById(warehouseId);

		if (shipmentOpt.isPresent()) {

			if (warehouseOpt.isPresent()) {

				Shipment shipment = shipmentOpt.get();
				WareHouse newWarehouse = warehouseOpt.get();

				// Setting old warehouse capacity
				if (shipment.getWareHouse() != null) {

					WareHouse oldWarehouse = shipment.getWareHouse();

					oldWarehouse.setCapacity(oldWarehouse.getCapacity() + shipment.getWeight());

					wareHouseRepository.save(oldWarehouse);
				}

				// check new warehouse capacity
				if (newWarehouse.getCapacity() < shipment.getWeight()) {
					throw new NoRecordException("Insufficient Capacity");
				}

				// assign new warehouse
				shipment.setWareHouse(newWarehouse);

				// changing new warehouse capacity
				newWarehouse.setCapacity(newWarehouse.getCapacity() - shipment.getWeight());

				wareHouseRepository.save(newWarehouse);

				res.setStatusCode(HttpStatus.OK.value());
				res.setMessage("Warehouse Updated Successfully");
				res.setData(shipmentRepository.save(shipment));

				return res;
			} else {
				throw new NoRecordException("Warehouse Not Found");
			}
		} else {
			throw new NoRecordException("Shipment Not Found");
		}
	}

	// Delete Shipment
	public ResponseStructure<String> delete(Integer id) {
		ResponseStructure<String> res = new ResponseStructure<String>();
		Optional<Shipment> opt = shipmentRepository.findById(id);
		if (opt.isPresent()) {
			shipmentRepository.delete(opt.get());
			res.setStatusCode(HttpStatus.FOUND.value());
			res.setMessage("The Customer Details with Id : " + id + " is deleted");
			res.setData("success");
			return res;
		} else {
			throw new NoRecordException("No Records avaliable");
		}
	}

	// GET shipment of customers
	public ResponseStructure<List<Shipment>> getShipmentByCustomer(Integer customerId) {
		ResponseStructure<List<Shipment>> res = new ResponseStructure<List<Shipment>>();
		List<Shipment> shipment = shipmentRepository.findByCustomerCustomerId(customerId);
		if (!shipment.isEmpty()) {

			res.setStatusCode(HttpStatus.OK.value());
			res.setMessage("Shipments Found for Customer Id : " + customerId);
			res.setData(shipment);
			return res;
		} else {
			throw new NoRecordException("No Records avaliable");
		}
	}

	// Get Shipment By WareHouse
	public ResponseStructure<Shipment> getShipmentByWareHouse(Integer wareHouseId) {
		ResponseStructure<Shipment> res = new ResponseStructure<Shipment>();
		Optional<Shipment> shipment = shipmentRepository.findByWareHouseWareHouseId(wareHouseId);
		if (!shipment.isEmpty()) {

			res.setStatusCode(HttpStatus.OK.value());
			res.setMessage("Shipments Found for wareHouse Id : " + wareHouseId);
			res.setData(shipment.get());
			return res;
		} else {
			throw new NoRecordException("No Records avaliable");
		}
	}

	// Get Shipment Assigned to a DeliveryAgent
	public ResponseStructure<Shipment> getShipmentByAgent(Integer agentId) {
		ResponseStructure<Shipment> res = new ResponseStructure<Shipment>();
		Optional<Shipment> shipment = shipmentRepository.findByDeliverAgentDeliverAgentId(agentId);
		if (!shipment.isEmpty()) {

			res.setStatusCode(HttpStatus.OK.value());
			res.setMessage("Shipments Found for agent Id : " + agentId);
			res.setData(shipment.get());
			return res;
		} else {
			throw new NoRecordException("No Records avaliable");
		}
	}

	// Get Shipment Source And Destination
	public ResponseStructure<List<Shipment>> getShipmentBySourceAndDestination(String source, String destination) {
		ResponseStructure<List<Shipment>> res = new ResponseStructure<List<Shipment>>();
		List<Shipment> shipment = shipmentRepository.findBySourceAndDestination(source, destination);
		if (!shipment.isEmpty()) {

			res.setStatusCode(HttpStatus.OK.value());
			res.setMessage("Shipments Found for Customer Id : " + source + "to" + destination + ".");
			res.setData(shipment);
			return res;
		} else {
			throw new NoRecordException("No Records avaliable");
		}
	}

	// get By Deliver Date

	public ResponseStructure<List<Shipment>> getShipmentByDeliverDate(String shipmentDeliveryDate) {
		ResponseStructure<List<Shipment>> res = new ResponseStructure<List<Shipment>>();
		List<Shipment> shipment = shipmentRepository.findByShipmentDeliveryDate(shipmentDeliveryDate);
		if (!shipment.isEmpty()) {

			res.setStatusCode(HttpStatus.OK.value());
			res.setMessage("Shipments Found for deliverDate : " + shipmentDeliveryDate);
			res.setData(shipment);
			return res;
		} else {
			throw new NoRecordException("No Records avaliable");
		}
	}

	// get By Pagination and Sort
	public ResponseStructure<Page<Shipment>> getByPagination(int pageNumber, int pageSize, String fieldname) {
		ResponseStructure<Page<Shipment>> res = new ResponseStructure<Page<Shipment>>();
		Page<Shipment> pages = shipmentRepository.findAll(PageRequest.of(pageNumber, pageSize, Sort.by(fieldname)));
		if (!pages.isEmpty()) {
			res.setStatusCode(HttpStatus.OK.value());
			res.setMessage("Bank Record has been retrived by pagination");
			res.setData(pages);
			return res;
		} else {
			throw new NoRecordException("NO Records avialable");
		}
	}
	
	
	//customers shipment Id Tracking History
	public ResponseStructure<List<TrackingHistory>> getAllTrackingHistoryOfCustomer(Integer customerId) {

	    // Create response object
	    ResponseStructure<List<TrackingHistory>> res =new ResponseStructure<>();

	    // Fetch all shipments of customer
	    List<Shipment> shipments =shipmentRepository.findByCustomerCustomerId(customerId);

	    // Check shipments exist
	    if (shipments.isEmpty()) {
	        throw new NoRecordException("No shipments found for customer");
	    }

	    // Final list to store all tracking history
	    List<TrackingHistory> allHistory =new ArrayList();

	    // Loop through shipments
	    for (Shipment s : shipments) {

	        // Fetch tracking history using shipmentId
	        List<TrackingHistory> historyList =trackingHistoryRepository.findByShipmentShipmentId(s.getShipmentId());

	        // Add histories into final list
	        allHistory.addAll(historyList);
	    }

	    // Set response
	    res.setStatusCode(HttpStatus.FOUND.value());
	    res.setMessage( "All tracking history found");
	    res.setData(allHistory);

	    return res;
	}

}
