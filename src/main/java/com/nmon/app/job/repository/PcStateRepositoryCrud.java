package com.nmon.app.job.repository;

import org.springframework.data.repository.CrudRepository;

import com.nmon.app.job.entity.JobLog;
import com.nmon.app.job.entity.PcState;



public interface PcStateRepositoryCrud extends CrudRepository<PcState, Long>{
	
}
