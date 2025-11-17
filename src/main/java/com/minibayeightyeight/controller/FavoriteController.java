package com.minibayeightyeight.controller;

import java.io.IOException;
import java.text.MessageFormat;
import java.util.List;
import java.util.ArrayList;
import java.time.LocalDate;
import java.time.ZoneId;


import com.minibayeightyeight.util.Util;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.sql.Timestamp;
import java.util.Date;

import com.minibayeightyeight.domain.Favorite;
import com.minibayeightyeight.dto.FavoriteDTO;
import com.minibayeightyeight.dto.FavoriteSearchDTO;
import com.minibayeightyeight.dto.FavoritePageDTO;
import com.minibayeightyeight.service.FavoriteService;
import com.minibayeightyeight.dto.common.RequestDTO;
import com.minibayeightyeight.dto.common.ResultDTO;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;




@CrossOrigin(origins = "*")
@RequestMapping("/favorite")
@RestController
public class FavoriteController {

	private final static Logger logger = LoggerFactory.getLogger(FavoriteController.class);

	@Autowired
	FavoriteService favoriteService;



	@RequestMapping(value="/", method = RequestMethod.GET)
	public List<Favorite> getAll() {

		List<Favorite> favorites = favoriteService.findAll();
		
		return favorites;	
	}

	@GetMapping(value = "/{favoriteId}")
	@ResponseBody
	public FavoriteDTO getFavorite(@PathVariable Integer favoriteId) {
		
		return (favoriteService.getFavoriteDTOById(favoriteId));
	}

 	@RequestMapping(value = "/addFavorite", method = RequestMethod.POST)
	public ResponseEntity<?> addFavorite(@RequestBody FavoriteDTO favoriteDTO, HttpServletRequest request) {

		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = favoriteService.addFavorite(favoriteDTO, requestDTO);
		
		return result.asResponseEntity();
	}

	@GetMapping("/favorites")
	public ResponseEntity<FavoritePageDTO> getFavorites(FavoriteSearchDTO favoriteSearchDTO) {
 
		return favoriteService.getFavorites(favoriteSearchDTO);
	}	

	@RequestMapping(value = "/updateFavorite", method = RequestMethod.POST)
	public ResponseEntity<?> updateFavorite(@RequestBody FavoriteDTO favoriteDTO, HttpServletRequest request) {
		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = favoriteService.updateFavorite(favoriteDTO, requestDTO);
		
//		if (result.isSuccessful()) {
//		}

		return result.asResponseEntity();
	}





}
