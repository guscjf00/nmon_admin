//package com.nmon.app.web.repository;
//
//import java.util.List;
//
//import org.springframework.data.jpa.repository.Query;
//import org.springframework.data.repository.CrudRepository;
//
//import com.nmon.app.web.entity.WebBoardNotice;
//import com.nmon.app.web.entity.WebDepositSchedule;
//import com.nmon.app.web.entity.WebMember;
//
//
//
//public interface WebDepositScheduleRepositoryCrud extends CrudRepository<WebDepositSchedule, Long>{
//	@Query("SELECT a FROM WebDepositSchedule a WHERE a.member_no = ?1 and a.expected_deposit = ?2 and a.state='WATING' ")
//	List<WebDepositSchedule> findByExist(Long member_no, Long expected_deposit);
//}
