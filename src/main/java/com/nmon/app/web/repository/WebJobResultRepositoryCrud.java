package com.nmon.app.web.repository;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;

import com.nmon.app.web.entity.WebJobResult;



public interface WebJobResultRepositoryCrud extends CrudRepository<WebJobResult, Long>{
	@Query("SELECT a FROM WebJobResult a WHERE a.ni_idx = ?1 and a.job_date = ?2")
	WebJobResult findByJobDate(Long ni_idx, String job_date);
	
}
