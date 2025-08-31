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
@EqualsAndHashCode(of = "jl_idx")
public class JobLog {

	//Key
	@Id
	@Column(name = "jl_idx")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long jl_idx;

	//messages
	@Column(name = "messages")
	private String messages;

	@Column(name = "job_type")
	private String job_type;
	
	//Key
	@Column(name = "job_idx")
	private Long job_idx;
	
	@Column(name = "job_date")
	private Date job_date = new Date();

	@ManyToOne(fetch=FetchType.EAGER)
	@JoinColumn(name="job_idx", nullable=true, insertable=false,updatable=false)
	private RJob rJob;
	
}
