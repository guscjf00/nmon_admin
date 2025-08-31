package com.nmon.app.web.repository;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;

import com.nmon.app.web.entity.WebSeoMemo;



public interface WebSeoMemoRepositoryCrud extends CrudRepository<WebSeoMemo, Long>{
	@Query("SELECT a FROM WebSeoMemo a WHERE a.member_no = ?1")
	List<WebSeoMemo> findByMemberNo(Long member_no);
}
