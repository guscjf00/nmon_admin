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

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Data
@Entity
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(of = "jr_idx")
public class WebJobResult {

	// 키
	@Id
	@Column(name = "jr_idx")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long jr_idx;

	// 서이추상태
	@Column(name = "seo_state")
	private String seo_state;
	@Column(name = "seo_start_date")
	private Date seo_start_date;
	@Column(name = "seo_end_date")
	private Date seo_end_date;

	@Column(name = "seo_max_count")
	private Integer seo_max_count;
	@Column(name = "seo_success_count")
	private Integer seo_success_count;

	// 공감상태
	@Column(name = "gong_state")
	private String gong_state;
	@Column(name = "gong_start_date")
	private Date gong_start_date;
	@Column(name = "gong_end_date")
	private Date gong_end_date;

	@Column(name = "gong_max_count")
	private Integer gong_max_count;
	@Column(name = "gong_success_count")
	private Integer gong_success_count;

	// 댓글상태
	@Column(name = "daet_state")
	private String daet_state;
	@Column(name = "daet_start_date")
	private Date daet_start_date;
	@Column(name = "daet_end_date")
	private Date daet_end_date;

	@Column(name = "daet_max_count")
	private Integer daet_max_count;
	@Column(name = "daet_success_count")
	private Integer daet_success_count;
	
	// 날짜
	@Column(name = "job_date")
	private String job_date;

	// 키
	@Column(name = "ni_idx")
	private Long ni_idx;
	@Column(name = "try_count")
	private Integer try_count = 0;

	@ManyToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "ni_idx", nullable = true, insertable = false, updatable = false)
	private WebNaverInfo webNaverInfo;
	
	@Transient
	private String total_result_state;
	@Transient
	private String seo_result_state;
	@Transient
	private String gong_result_state;
	@Transient
	private String daet_result_state;
}
