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
@EqualsAndHashCode(of = "srd_idx")
public class SeoResultDetail {

	//key
	@Id
	@Column(name = "srd_idx")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long srd_idx;

	//이웃아이디
	@Column(name = "nb_naver_id")
	private String nb_naver_id;

	
	@Column(name = "seo_state")
	private String seo_state;
	@Column(name = "seo_result_state")
	private String seo_result_state;
	
	//요청메시지
	@Column(name = "req_message")
	private String req_message;

	//작업일
	@Column(name = "job_date")
	private String job_date;

	//키
	@Column(name = "ni_idx")
	private Long ni_idx;

	@Column(name = "keyword")
	private String keyword;

	@Column(name = "ksr_idx")
	private Long ksr_idx;
	@Column(name = "ksrd_idx")
	private Long ksrd_idx;
	
	@Column(name = "reg_date")
    private Date reg_date=new Date();
}
