package com.nmon.app.job.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;

import com.nmon.app.job.entity.MemberToken;




public interface MemberTokenRepositoryCrud extends CrudRepository<MemberToken, Long>{
//
//	@Query("SELECT a FROM Member a WHERE a.uid = ?1 and a.server_uid=?2")
//	Member findByMemberApp(String uid, String server_uid);
//	
//	@Query("SELECT a FROM Member a WHERE a.uid = ?1")
//	Member findByMemberExist(String uid);
	
}
