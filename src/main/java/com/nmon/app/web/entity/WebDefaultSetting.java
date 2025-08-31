package com.nmon.app.web.entity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Data
@Entity
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(of = "ds_idx")
public class WebDefaultSetting {
	
	@Id
	@Column(name = "ds_idx")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long ds_idx;
	
	//작업관련
	@Column(name = "seo_sleep_ms")
	private Integer seo_sleep_ms=11000;
	
	@Column(name = "pre_job_ms")
	private Integer pre_job_ms=15000;
	
	@Column(name = "gong_sleep_ms")
	private Integer gong_sleep_ms=11000;
	
	@Column(name = "daet_sleep_ms")
	private Integer daet_sleep_ms=11000;
	
	@Column(name = "gongdaet_sleep_ms")
	private Integer gongdaet_sleep_ms=11000;
	
	@Column(name = "keyword_sleep_ms")
	private Integer keyword_sleep_ms=5000;
	
	//충전 시간관련
	@Column(name = "point_charge_start_time")
	private String point_charge_start_time="09:00";
	
	@Column(name = "point_charge_end_time")
	private String point_charge_end_time="18:00";
	
	@Column(name = "point_charge_limit_hour")
	private Integer point_charge_limit_hour=2;

	//충전 계좌 관련
	@Column(name = "point_charge_bank_name")
	private String point_charge_bank_name;
	
	@Column(name = "point_charge_account_number")
	private String point_charge_account_number;
	
	@Column(name = "point_charge_account_name")
	private String point_charge_account_name;
	
}
