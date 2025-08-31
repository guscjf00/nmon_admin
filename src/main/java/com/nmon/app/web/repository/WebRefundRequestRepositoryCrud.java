package com.nmon.app.web.repository;

import org.springframework.data.repository.CrudRepository;

import com.nmon.app.web.entity.WebBoardNotice;
import com.nmon.app.web.entity.WebRefundRequest;



public interface WebRefundRequestRepositoryCrud extends CrudRepository<WebRefundRequest, Long>{
	
}
