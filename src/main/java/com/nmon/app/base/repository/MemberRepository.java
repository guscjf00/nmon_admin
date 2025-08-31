package com.nmon.app.base.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.nmon.app.base.entity.Member;
import com.nmon.app.web.entity.WebMember;




public interface MemberRepository extends JpaRepository<Member, Integer>{
	@Query("SELECT a FROM Member a WHERE a.member_id = ?1")
	Member findByMemberId(String member_id);
//
//	@Query("SELECT a FROM Member a WHERE a.uid = ?1 and a.server_uid=?2")
//	Member findByMemberApp(String uid, String server_uid);
//	
//	@Query("SELECT a FROM Member a WHERE a.uid = ?1")
//	Member findByMemberExist(String uid);
	
}
