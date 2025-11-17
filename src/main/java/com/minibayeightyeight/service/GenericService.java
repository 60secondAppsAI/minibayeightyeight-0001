package com.minibayeightyeight.service;

import com.minibayeightyeight.dao.GenericDAO;

public interface GenericService<T, ID> {

    abstract GenericDAO<T, ID> getDAO();

    T getById(Integer id) ;

}