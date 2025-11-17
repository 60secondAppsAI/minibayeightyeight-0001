package com.minibayeightyeight.dao;

import java.util.List;
import java.util.Date;

import com.minibayeightyeight.dao.GenericDAO;
import com.minibayeightyeight.domain.Payment;




import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.transaction.annotation.Transactional;

public interface PaymentDAO extends GenericDAO<Payment, Integer> {
  
	List<Payment> findAll();
	


}

