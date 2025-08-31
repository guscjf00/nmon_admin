package com.nmon.app.web.repository;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;

import com.nmon.app.web.entity.WebDaetMemo;
import com.nmon.app.web.entity.WebDefaultDaetMemo;
import com.nmon.app.web.entity.WebDefaultSeoMemo;



public interface WebDefaultDaetMemoRepositoryCrud extends CrudRepository<WebDefaultDaetMemo, Long>{
	@Query("SELECT a FROM WebDefaultDaetMemo a WHERE a.use_yn = 1")
	List<WebDefaultDaetMemo> findByUseY();
	@Query("SELECT a FROM WebDefaultDaetMemo a")
	List<WebDefaultDaetMemo> findAll();
}
