package com.nmon.app.web.repository;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;

import com.nmon.app.web.entity.WebBoardNotice;
import com.nmon.app.web.entity.WebDefaultSetting;
import com.nmon.app.web.entity.WebDepositLog;
import com.nmon.app.web.entity.WebDepositLogDetail;



public interface WebDepositLogDetailRepositoryCrud extends CrudRepository<WebDepositLogDetail, Long>{
	@Query("SELECT a FROM WebDepositLogDetail a where a.dl_idx = ?1 order by a.dld_idx desc")
	List<WebDepositLogDetail> findAllByDlIdx(Long dl_idx);	
}
