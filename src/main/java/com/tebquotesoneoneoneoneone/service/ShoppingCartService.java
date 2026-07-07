package com.tebquotesoneoneoneoneone.service;

import java.util.List;
import java.util.Date;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.tebquotesoneoneoneoneone.domain.ShoppingCart;
import com.tebquotesoneoneoneoneone.dto.ShoppingCartDTO;
import com.tebquotesoneoneoneoneone.dto.ShoppingCartSearchDTO;
import com.tebquotesoneoneoneoneone.dto.ShoppingCartPageDTO;
import com.tebquotesoneoneoneoneone.dto.ShoppingCartConvertCriteriaDTO;
import com.tebquotesoneoneoneoneone.service.GenericService;
import com.tebquotesoneoneoneoneone.dto.common.RequestDTO;
import com.tebquotesoneoneoneoneone.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface ShoppingCartService extends GenericService<ShoppingCart, Integer> {

	List<ShoppingCart> findAll();

	ResultDTO addShoppingCart(ShoppingCartDTO shoppingCartDTO, RequestDTO requestDTO);

	ResultDTO updateShoppingCart(ShoppingCartDTO shoppingCartDTO, RequestDTO requestDTO);

    Page<ShoppingCart> getAllShoppingCarts(Pageable pageable);

    Page<ShoppingCart> getAllShoppingCarts(Specification<ShoppingCart> spec, Pageable pageable);

	ResponseEntity<ShoppingCartPageDTO> getShoppingCarts(ShoppingCartSearchDTO shoppingCartSearchDTO);
	
	List<ShoppingCartDTO> convertShoppingCartsToShoppingCartDTOs(List<ShoppingCart> shoppingCarts, ShoppingCartConvertCriteriaDTO convertCriteria);

	ShoppingCartDTO getShoppingCartDTOById(Integer shoppingCartId);



	
}
