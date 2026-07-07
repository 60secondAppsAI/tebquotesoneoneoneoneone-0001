package com.tebquotesoneoneoneoneone.service;

import com.tebquotesoneoneoneoneone.dao.GenericDAO;

public interface GenericService<T, ID> {

    abstract GenericDAO<T, ID> getDAO();

    T getById(Integer id) ;

}