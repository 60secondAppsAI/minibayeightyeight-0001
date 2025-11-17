package com.minibayeightyeight.service;

import java.util.List;
import java.util.Date;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.minibayeightyeight.domain.Purchase;
import com.minibayeightyeight.dto.PurchaseDTO;
import com.minibayeightyeight.dto.PurchaseSearchDTO;
import com.minibayeightyeight.dto.PurchasePageDTO;
import com.minibayeightyeight.dto.PurchaseConvertCriteriaDTO;
import com.minibayeightyeight.service.GenericService;
import com.minibayeightyeight.dto.common.RequestDTO;
import com.minibayeightyeight.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface PurchaseService extends GenericService<Purchase, Integer> {

	List<Purchase> findAll();

	ResultDTO addPurchase(PurchaseDTO purchaseDTO, RequestDTO requestDTO);

	ResultDTO updatePurchase(PurchaseDTO purchaseDTO, RequestDTO requestDTO);

    Page<Purchase> getAllPurchases(Pageable pageable);

    Page<Purchase> getAllPurchases(Specification<Purchase> spec, Pageable pageable);

	ResponseEntity<PurchasePageDTO> getPurchases(PurchaseSearchDTO purchaseSearchDTO);
	
	List<PurchaseDTO> convertPurchasesToPurchaseDTOs(List<Purchase> purchases, PurchaseConvertCriteriaDTO convertCriteria);

	PurchaseDTO getPurchaseDTOById(Integer purchaseId);



	
}
