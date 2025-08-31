package com.nmon.app.web.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.nmon.app.web.entity.WebMember;



public interface WebMemberRepositoryJpa extends JpaRepository<WebMember, Long>{
	@Query("SELECT a FROM WebMember a WHERE a.member_id = ?1")
	WebMember findByMemberId(String member_id);
	@Query("SELECT a FROM WebMember a WHERE a.member_id = ?1")
	List<WebMember> findByMemberIds(String member_id);
	
	@Query("SELECT a FROM WebMember a WHERE a.display_name = ?1")
	List<WebMember> findByDisplayNames(String display_name);
	
	@Query("SELECT a FROM WebMember a WHERE a.member_no = ?1")
	WebMember findByMemberNo(Long member_no);
//
//	@Query("SELECT a FROM Member a WHERE a.uid = ?1 and a.server_uid=?2")
//	Member findByMemberApp(String uid, String server_uid);
//	
//	@Query("SELECT a FROM Member a WHERE a.uid = ?1")
//	Member findByMemberExist(String uid);
	
}
