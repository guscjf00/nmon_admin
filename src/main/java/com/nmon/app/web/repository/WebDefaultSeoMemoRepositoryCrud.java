package com.nmon.app.web.repository;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;

import com.nmon.app.web.entity.WebDefaultDaetMemo;
import com.nmon.app.web.entity.WebDefaultSeoMemo;



public interface WebDefaultSeoMemoRepositoryCrud extends CrudRepository<WebDefaultSeoMemo, Long>{
	@Query("SELECT a FROM WebDefaultSeoMemo a WHERE a.use_yn = 1")
	List<WebDefaultSeoMemo> findByUseY();
	@Query("SELECT a FROM WebDefaultSeoMemo a")
	List<WebDefaultSeoMemo> findAll();
}
