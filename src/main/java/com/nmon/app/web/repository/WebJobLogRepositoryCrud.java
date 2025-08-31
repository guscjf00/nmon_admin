package com.nmon.app.web.repository;

import org.springframework.data.repository.CrudRepository;

import com.nmon.app.web.entity.WebJobLog;



public interface WebJobLogRepositoryCrud extends CrudRepository<WebJobLog, Long>{
	
}
