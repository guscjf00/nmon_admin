package com.nmon.app.job.repository;

import org.springframework.data.repository.CrudRepository;

import com.nmon.app.job.entity.JobPc;



public interface JobPcRepositoryCrud extends CrudRepository<JobPc, Long>{
	
}
