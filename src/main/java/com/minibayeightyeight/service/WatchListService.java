package com.minibayeightyeight.service;

import java.util.List;
import java.util.Date;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.minibayeightyeight.domain.WatchList;
import com.minibayeightyeight.dto.WatchListDTO;
import com.minibayeightyeight.dto.WatchListSearchDTO;
import com.minibayeightyeight.dto.WatchListPageDTO;
import com.minibayeightyeight.dto.WatchListConvertCriteriaDTO;
import com.minibayeightyeight.service.GenericService;
import com.minibayeightyeight.dto.common.RequestDTO;
import com.minibayeightyeight.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface WatchListService extends GenericService<WatchList, Integer> {

	List<WatchList> findAll();

	ResultDTO addWatchList(WatchListDTO watchListDTO, RequestDTO requestDTO);

	ResultDTO updateWatchList(WatchListDTO watchListDTO, RequestDTO requestDTO);

    Page<WatchList> getAllWatchLists(Pageable pageable);

    Page<WatchList> getAllWatchLists(Specification<WatchList> spec, Pageable pageable);

	ResponseEntity<WatchListPageDTO> getWatchLists(WatchListSearchDTO watchListSearchDTO);
	
	List<WatchListDTO> convertWatchListsToWatchListDTOs(List<WatchList> watchLists, WatchListConvertCriteriaDTO convertCriteria);

	WatchListDTO getWatchListDTOById(Integer watchListId);



	
}
