package com.nmon.app.web.repository;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;

import com.nmon.app.web.entity.WebBoardNotice;
import com.nmon.app.web.entity.WebDefaultSetting;



public interface WebDefaultSettingRepositoryCrud extends CrudRepository<WebDefaultSetting, Long>{
	@Query("SELECT a FROM WebDefaultSetting a order by a.ds_idx desc")
	List<WebDefaultSetting> findAll();
}
