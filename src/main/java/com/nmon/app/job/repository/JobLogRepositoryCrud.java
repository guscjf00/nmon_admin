package com.nmon.app.job.repository;

import org.springframework.data.repository.CrudRepository;

import com.nmon.app.job.entity.JobLog;



public interface JobLogRepositoryCrud extends CrudRepository<JobLog, Long>{
	
}
