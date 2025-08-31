package com.nmon.app.web.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.PagingAndSortingRepository;

import com.nmon.app.web.entity.WebMember;



public interface WebMemberRepositoryPage extends PagingAndSortingRepository<WebMember, Long>{
	@Query("SELECT a FROM WebMember a WHERE a.member_id = ?1")
	WebMember findByMemberId(String member_id);
//
//	@Query("SELECT a FROM Member a WHERE a.uid = ?1 and a.server_uid=?2")
//	Member findByMemberApp(String uid, String server_uid);
//	
//	@Query("SELECT a FROM Member a WHERE a.uid = ?1")
//	Member findByMemberExist(String uid);
	
}
