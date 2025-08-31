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

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Data
@Entity
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(of = "pp_idx")
public class WebPayProduct {

	@Id
	@Column(name = "pp_idx")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long pp_idx;
	
	//상품명
	@Column(name = "product_name")
	private String product_name;
	
	//상품설명
	@Column(name = "product_contents")
	private String product_contents;
	
	/**
	 * 상품타입
	 * FIRST_BUY 처음구매
	 * EXT_BUY 연장구매
	 * 안씀N_ID 네이버 아이디 공간 구매
	 * 안씀N_DAY 기간구매
	 */
	@Column(name = "product_type")
	private String product_type;
	
	@Column(name = "need_point")
	private Long need_point;
	
	@Column(name = "sale_point")
	private Long sale_point;
	//아이디 개수
	@Column(name = "id_count")
	private Integer id_count;
	
	//서이추 일수
	@Column(name = "seo_count")
	private Integer seo_count;
	
	//공감일수
	@Column(name = "gong_count")
	private Integer gong_count;
	//댓글일수
	@Column(name = "daet_count")
	private Integer daet_count;
	
	//서이추 서비스 일수
	@Column(name = "service_seo_count")
	private Integer service_seo_count=0;
	
	//공감 서비스 일수
	@Column(name = "service_gong_count")
	private Integer service_gong_count=0;
	//댓글 서비스일수
	@Column(name = "service_daet_count")
	private Integer service_daet_count=0;
	
	@Column(name = "orderby")
	private Integer orderby;
	
	@Column(name = "use_yn")
	private Boolean use_yn=true;
	
	@OneToMany(cascade=CascadeType.ALL, fetch=FetchType.LAZY)
	@JoinColumn(name="pp_idx")
	private List<WebPayLog> webPayLogs;
	
	@Column(name = "ppg_idx")
	private Long ppg_idx;
	
	@ManyToOne(fetch=FetchType.LAZY)
	@JoinColumn(name="ppg_idx", nullable=true, insertable=false,updatable=false)
	private WebPayProductGroup webPayProductGroup;
	
	
	
	
	
	
}
