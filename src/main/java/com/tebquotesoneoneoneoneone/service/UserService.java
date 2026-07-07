package com.tebquotesoneoneoneoneone.service;

import java.util.List;
import java.util.Date;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.tebquotesoneoneoneoneone.domain.User;
import com.tebquotesoneoneoneoneone.dto.UserDTO;
import com.tebquotesoneoneoneoneone.dto.UserSearchDTO;
import com.tebquotesoneoneoneoneone.dto.UserPageDTO;
import com.tebquotesoneoneoneoneone.dto.UserConvertCriteriaDTO;
import com.tebquotesoneoneoneoneone.service.GenericService;
import com.tebquotesoneoneoneoneone.dto.common.RequestDTO;
import com.tebquotesoneoneoneoneone.dto.common.ResultDTO;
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
