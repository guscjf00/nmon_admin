package com.nmon.app.web.repository;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;

import com.nmon.app.web.entity.WebDaetMemo;



public interface WebDaetMemoRepositoryCrud extends CrudRepository<WebDaetMemo, Long>{
	@Query("SELECT a FROM WebDaetMemo a WHERE a.member_no = ?1")
	List<WebDaetMemo> findByMemberNo(Long member_no);
}
