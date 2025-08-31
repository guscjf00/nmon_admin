//package com.nmon.app.web.entity;
//
//import java.util.Date;
//
//import javax.persistence.CascadeType;
//import javax.persistence.Column;
//import javax.persistence.Entity;
//import javax.persistence.FetchType;
//import javax.persistence.GeneratedValue;
//import javax.persistence.GenerationType;
//import javax.persistence.Id;
//import javax.persistence.JoinColumn;
//import javax.persistence.ManyToOne;
//import javax.persistence.OneToOne;
//import javax.persistence.Transient;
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
//@EqualsAndHashCode(of = "ds_idx")
//public class WebDepositSchedule {
//
//	@Id
//	@Column(name = "ds_idx")
//	@GeneratedValue(strategy = GenerationType.IDENTITY)
//	private Long ds_idx;
//	
//	@Column(name = "depositor_name")
//	private String depositor_name;
//	@Column(name = "bank_name")
//	private String bank_name;
//	@Column(name = "expected_deposit")
//	private Long expected_deposit;
//	@Column(name = "charge")
//	private Long charge;
//	@Column(name = "expected_date")
//	private Date expected_date;
//	@Column(name = "state")
//	private String state;
//	
//	@Column(name = "member_no")
//	private Long member_no;
//	
//	@Column(name = "dp_idx")
//	private Long dp_idx;
//	
//	@ManyToOne(fetch=FetchType.EAGER)
//	@JoinColumn(name="member_no", nullable=true, insertable=false,updatable=false)
//	private WebMember webMember;
//	
//	@ManyToOne(fetch=FetchType.EAGER)
//	@JoinColumn(name="dp_idx", nullable=true, insertable=false,updatable=false)
//	private WebDepositProduct webDepositProduct;
//
//	@Column(name = "dl_idx")
//	private Long dl_idx;
//	@Transient
//	private WebDepositLog webDepositLog;
//	
//}
