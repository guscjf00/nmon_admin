package com.nmon.app.base.service;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

import javax.annotation.PostConstruct;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.nmon.app.base.entity.Member;
import com.nmon.app.base.entity.MemberRole;
import com.nmon.app.base.repository.MemberRepository;
import com.nmon.app.job.mapper.JobDataMapper;
import com.nmon.app.web.mapper.WebDataMapper;


@Service
public class MemberService {
	@Autowired
	private MemberRepository memberRepository;
	
	@Autowired
	private WebDataMapper dataMapper;
	
	@Autowired
	private JobDataMapper jobDataMapper;
	
	@Autowired
	private PasswordEncoder passwordEncoder;
	
	@PostConstruct
	public void init() {
		Long cnt = memberRepository.count();
		if(cnt == 0)
		{
			Member member = new Member("admin", "8883136","관리자");
			
			member.setMember_password(passwordEncoder.encode(member.getMember_password()));
			MemberRole role = new MemberRole();
			
			role.setRoleName("ADMIN");
			member.setRoles(Arrays.asList(role));
			memberRepository.save(member);
		} else {
			Map<String, Object> map = new HashMap<String, Object>();
			map.put("password", passwordEncoder.encode("@dkzl85"));
			jobDataMapper.changePassword(map);
		}
	}
	
		
	public Long countMember() {
		return memberRepository.count();
	}
	
	
//	public Page<Member> list(int page, int blockList, Member where) {
//		Pageable pageable = PageRequest.of(page, blockList, new Sort(Direction.DESC, "idx"));
//		
//		where.setPay_rec_count(null);
//		where.setIdx(null);
//		where.setUse_count(null);
//		where.setFree_rec_count(null);
//		where.setFree_add_cnt(null);
//		
//		Example<Member> example = Example.of(where);
//		
//		return memberRepository.findAll(example, pageable);
//	}
	

	/*
	public void init() {
		{
			Member member = new Member("test", "test");
			
			member.setMember_password(passwordEncoder.encode(member.getMember_password()));
			MemberRole role = new MemberRole();
			
			role.setRoleName("WORKER");
			member.setRoles(Arrays.asList(role));
			memberRepository.save(member);
		}
		{
			Member member = new Member("admin", "admin");
			
			member.setMember_password(passwordEncoder.encode(member.getMember_password()));
			MemberRole role = new MemberRole();
			
			role.setRoleName("ADMIN");
			member.setRoles(Arrays.asList(role));
			memberRepository.save(member);
		}
	}
	*/
}
