package com.nmon.app.web.entity;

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

import com.nmon.app.job.entity.RJob;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Data
@Entity
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(of = "jl_idx")
public class WebJobLog {
	//Key
	@Id
	@Column(name = "jl_idx")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long jl_idx;

	//내용
	@Column(name = "messages")
	private String messages;

	@Column(name = "err_messages", length = 2000)
	private String err_messages;
	
	@Column(name = "job_type")
	private String job_type;
	
	@Column(name = "job_idx")
	private Long job_idx;
	
	@Transient
	private String pc_name;
	
	//키
	@Column(name = "ni_idx")
	private Long ni_idx;

	@Column(name = "reg_date")
	private Date reg_date=new Date();
	
	@ManyToOne(fetch=FetchType.EAGER)
	@JoinColumn(name="ni_idx", nullable=true, insertable=false,updatable=false)
	private WebNaverInfo webNaverInfo;
    
}
