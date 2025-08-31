package com.nmon.app.web.repository;

import org.springframework.data.repository.CrudRepository;

import com.nmon.app.web.entity.WebBoardNotice;
import com.nmon.app.web.entity.WebDepositLog;



public interface WebDepositLogRepositoryCrud extends CrudRepository<WebDepositLog, Long>{
	
}
