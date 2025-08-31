package com.nmon.app.job.repository;

import org.springframework.data.repository.CrudRepository;

import com.nmon.app.job.entity.RJob;



public interface RJobRepositoryCrud extends CrudRepository<RJob, Long>{
	
}
