package com.nmon.app.job.entity;

import java.util.Date;
import java.util.List;

import javax.persistence.Entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class JobContents {
	//NL 네이버 로그인 확인
	
	private String job_type;
	private String messages;
	private Integer max_count;
	
	private String keyword;
	String group_no;
}
