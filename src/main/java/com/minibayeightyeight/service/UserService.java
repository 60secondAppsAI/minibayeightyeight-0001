package com.minibayeightyeight.service;

import java.util.List;
import java.util.Date;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.minibayeightyeight.domain.User;
import com.minibayeightyeight.dto.UserDTO;
import com.minibayeightyeight.dto.UserSearchDTO;
import com.minibayeightyeight.dto.UserPageDTO;
import com.minibayeightyeight.dto.UserConvertCriteriaDTO;
import com.minibayeightyeight.service.GenericService;
import com.minibayeightyeight.dto.common.RequestDTO;
import com.minibayeightyeight.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface UserService extends GenericService<User, Integer> {

	List<User> findAll();

	ResultDTO addUser(UserDTO userDTO, RequestDTO requestDTO);

	ResultDTO updateUser(UserDTO userDTO, RequestDTO requestDTO);

    Page<User> getAllUsers(Pageable pageable);

    Page<User> getAllUsers(Specification<User> spec, Pageable pageable);

	ResponseEntity<UserPageDTO> getUsers(UserSearchDTO userSearchDTO);
	
	List<UserDTO> convertUsersToUserDTOs(List<User> users, UserConvertCriteriaDTO convertCriteria);

	UserDTO getUserDTOById(Integer userId);



	
}
