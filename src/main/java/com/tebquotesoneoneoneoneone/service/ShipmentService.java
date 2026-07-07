package com.tebquotesoneoneoneoneone.service;

import java.util.List;
import java.util.Date;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.tebquotesoneoneoneoneone.domain.Shipment;
import com.tebquotesoneoneoneoneone.dto.ShipmentDTO;
import com.tebquotesoneoneoneoneone.dto.ShipmentSearchDTO;
import com.tebquotesoneoneoneoneone.dto.ShipmentPageDTO;
import com.tebquotesoneoneoneoneone.dto.ShipmentConvertCriteriaDTO;
import com.tebquotesoneoneoneoneone.service.GenericService;
import com.tebquotesoneoneoneoneone.dto.common.RequestDTO;
import com.tebquotesoneoneoneoneone.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface ShipmentService extends GenericService<Shipment, Integer> {

	List<Shipment> findAll();

	ResultDTO addShipment(ShipmentDTO shipmentDTO, RequestDTO requestDTO);

	ResultDTO updateShipment(ShipmentDTO shipmentDTO, RequestDTO requestDTO);

    Page<Shipment> getAllShipments(Pageable pageable);

    Page<Shipment> getAllShipments(Specification<Shipment> spec, Pageable pageable);

	ResponseEntity<ShipmentPageDTO> getShipments(ShipmentSearchDTO shipmentSearchDTO);
	
	List<ShipmentDTO> convertShipmentsToShipmentDTOs(List<Shipment> shipments, ShipmentConvertCriteriaDTO convertCriteria);

	ShipmentDTO getShipmentDTOById(Integer shipmentId);



	
}
