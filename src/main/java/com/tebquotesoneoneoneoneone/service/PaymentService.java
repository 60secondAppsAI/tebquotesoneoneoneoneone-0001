package com.tebquotesoneoneoneoneone.service;

import java.util.List;
import java.util.Date;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.tebquotesoneoneoneoneone.domain.Payment;
import com.tebquotesoneoneoneoneone.dto.PaymentDTO;
import com.tebquotesoneoneoneoneone.dto.PaymentSearchDTO;
import com.tebquotesoneoneoneoneone.dto.PaymentPageDTO;
import com.tebquotesoneoneoneoneone.dto.PaymentConvertCriteriaDTO;
import com.tebquotesoneoneoneoneone.service.GenericService;
import com.tebquotesoneoneoneoneone.dto.common.RequestDTO;
import com.tebquotesoneoneoneoneone.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface PaymentService extends GenericService<Payment, Integer> {

	List<Payment> findAll();

	ResultDTO addPayment(PaymentDTO paymentDTO, RequestDTO requestDTO);

	ResultDTO updatePayment(PaymentDTO paymentDTO, RequestDTO requestDTO);

    Page<Payment> getAllPayments(Pageable pageable);

    Page<Payment> getAllPayments(Specification<Payment> spec, Pageable pageable);

	ResponseEntity<PaymentPageDTO> getPayments(PaymentSearchDTO paymentSearchDTO);
	
	List<PaymentDTO> convertPaymentsToPaymentDTOs(List<Payment> payments, PaymentConvertCriteriaDTO convertCriteria);

	PaymentDTO getPaymentDTOById(Integer paymentId);



	
}
