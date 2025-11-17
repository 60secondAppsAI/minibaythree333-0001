package com.minibaythree333.dao;

import java.util.List;
import java.util.Date;

import com.minibaythree333.dao.GenericDAO;
import com.minibaythree333.domain.WishlistItem;




import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.transaction.annotation.Transactional;

public interface WishlistItemDAO extends GenericDAO<WishlistItem, Integer> {
  
	List<WishlistItem> findAll();
	


}

