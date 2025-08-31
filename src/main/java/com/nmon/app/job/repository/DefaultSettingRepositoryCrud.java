package com.nmon.app.job.repository;

import org.springframework.data.repository.CrudRepository;

import com.nmon.app.job.entity.DefaultSetting;



public interface DefaultSettingRepositoryCrud extends CrudRepository<DefaultSetting, Long>{
	
}
