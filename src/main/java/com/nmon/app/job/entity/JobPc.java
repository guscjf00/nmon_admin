package com.nmon.app.job.entity;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import javax.persistence.Transient;
import javax.persistence.UniqueConstraint;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Data
@Entity
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(of = "pc_no")
public class JobPc {

	//Key
	@Id
	@Column(name = "pc_no")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long pc_no;

	//pc명
	@Column(name = "pc_name")
	private String pc_name;

	//pcip
	@Column(name = "pc_ip")
	private String pc_ip;

	//허용작업갯수
	@Column(name = "job_allow_count")
	private Integer job_allow_count=3;

	//상태최종업데이트
	@Column(name = "state_date")
	private Date state_date;

	//상태
	@Column(name = "program_version")
	private String program_version;
	
	@Column(name = "systeminfo", length = 10000) 
	private String systeminfo;
	
	@Column(name = "macaddress" , unique = true, length = 30)
	private String macaddress;
	
	@Column(name = "use_yn")
	private Boolean use_yn=false;
	
	@Column(name = "keyword_job_allow_count")
	private Integer keyword_job_allow_count=1;
	
	@Column(name = "keyword_use_yn")
	private Boolean keyword_use_yn=false;
	
	@Transient
	private Integer remain_count;
	
	@Transient
	private Boolean active;
	
	@OneToMany(cascade=CascadeType.ALL, fetch=FetchType.LAZY)
	@JoinColumn(name="pc_no")
	private List<RJob> rJobs;
	
	@OneToMany(cascade=CascadeType.ALL, fetch=FetchType.LAZY)
	@JoinColumn(name="pc_no")
	private List<PcState> pcStates;
	
	@Transient
	List<Object> job_cnts = new ArrayList<Object>();
	@Transient
	List<Object> memory_usage_percents = new ArrayList<Object>();
	@Transient
	List<Object> system_cpu_load_percents = new ArrayList<Object>();
}
