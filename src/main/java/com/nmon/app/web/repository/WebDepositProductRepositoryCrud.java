//package com.nmon.app.web.repository;
//
//import java.util.List;
//
//import org.springframework.data.jpa.repository.Query;
//import org.springframework.data.repository.CrudRepository;
//
//import com.nmon.app.web.entity.WebBoardNotice;
//import com.nmon.app.web.entity.WebDepositProduct;
//import com.nmon.app.web.entity.WebPayProduct;
//
//
//
//public interface WebDepositProductRepositoryCrud extends CrudRepository<WebDepositProduct, Long>{
//	@Query("SELECT a FROM WebDepositProduct a")
//	List<WebDepositProduct> findAll();
//}
