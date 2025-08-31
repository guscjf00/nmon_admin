//package com.nmon.app.web.entity;
//
//import java.util.List;
//
//import javax.persistence.CascadeType;
//import javax.persistence.Column;
//import javax.persistence.Entity;
//import javax.persistence.FetchType;
//import javax.persistence.GeneratedValue;
//import javax.persistence.GenerationType;
//import javax.persistence.Id;
//import javax.persistence.JoinColumn;
//import javax.persistence.OneToMany;
//import javax.persistence.OneToOne;
//
//import lombok.AllArgsConstructor;
//import lombok.Data;
//import lombok.EqualsAndHashCode;
//import lombok.NoArgsConstructor;
//
//@Data
//@Entity
//@AllArgsConstructor
//@NoArgsConstructor
//@EqualsAndHashCode(of = "dp_idx")
//public class WebDepositProduct {
//	@Id
//	@Column(name = "dp_idx")
//	@GeneratedValue(strategy = GenerationType.IDENTITY)
//	private Long dp_idx;
//	
//	@Column(name = "product_name")
//	private String product_name;
//	@Column(name = "expected_deposit")
//	private Long expected_deposit;
//	@Column(name = "charge")
//	private Long charge;
//	@Column(name = "orderby")
//	private Integer orderby;
//	@Column(name = "use_yn")
//	private Boolean use_yn=true;
//	
//	@OneToMany(cascade=CascadeType.ALL, fetch=FetchType.LAZY)
//	@JoinColumn(name="dp_idx")
//	private List<WebDepositSchedule> webDepositSchedules;
//	
//	
//}
