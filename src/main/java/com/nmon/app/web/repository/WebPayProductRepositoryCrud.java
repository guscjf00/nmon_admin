package com.nmon.app.web.repository;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;

import com.nmon.app.web.entity.WebBoardNotice;
import com.nmon.app.web.entity.WebPayProduct;



public interface WebPayProductRepositoryCrud extends CrudRepository<WebPayProduct, Long>{
	@Query("SELECT a FROM WebPayProduct a")
	List<WebPayProduct> findAll();
	
	@Query("SELECT a FROM WebPayProduct a where a.product_type='FIRST_BUY' and a.use_yn = 1 order by a.orderby asc ")
	List<WebPayProduct> findAllFirst();
	@Query("SELECT a FROM WebPayProduct a where a.product_type='EXT_BUY' and a.use_yn = 1 order by a.orderby asc ")
	List<WebPayProduct> findAllExt();
}
