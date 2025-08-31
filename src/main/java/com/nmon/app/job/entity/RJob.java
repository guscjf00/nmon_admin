package com.nmon.app.job.entity;

import java.util.Date;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.Transient;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Data
@Entity
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(of = "job_idx")
public class RJob {

	//Key
	@Id
	@Column(name = "job_idx")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long job_idx;

	//작업내용
	@Column(name = "job_contents")
	private String job_contents;
	@Column(name = "job_result")
	private String job_result;

	//작업요청시각
	@Column(name = "jb_date")
	private Date jb_date;

	//작업종료시각
	@Column(name = "jb_end_date")
	private Date jb_end_date;

	//작업상태
	@Column(name = "job_state")
	private String job_state;

	//Key
	@Column(name = "pc_no")
	private Long pc_no;

	//키
	@Column(name = "ni_idx")
	private Long ni_idx;
	
	@Column(name = "job_try_count")
	private Integer job_try_count=0;

	@ManyToOne(fetch=FetchType.EAGER)
	@JoinColumn(name="pc_no", nullable=true, insertable=false,updatable=false)
	private JobPc jobPc;

	@OneToMany(cascade=CascadeType.ALL, fetch=FetchType.LAZY)
	@JoinColumn(name="job_idx")
	private List<JobLog> jobLogs;
	
	@Column(name = "job_type")
	private String job_type;
	
	@Column(name = "keyword")
	private String keyword;
	
}
