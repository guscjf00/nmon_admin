package com.nmon.app.web.entity;

import java.util.Date;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToOne;
import javax.persistence.Transient;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Data
@Entity
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(of = "pl_idx")
public class WebPayLog {
	//Key
	@Id
	@Column(name = "pl_idx")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long pl_idx;

	//내용
	@Column(name = "messages")
	private String messages;

	//키
	@Column(name = "ni_idx")
	private Long ni_idx;
	
	@Column(name = "points")
	private Long points;
	
	@Column(name = "reg_date")
	private Date reg_date = new Date();
	
	@Column(name = "member_no")
	private Long member_no;
	
	@ManyToOne(fetch=FetchType.LAZY)
	@JoinColumn(name="member_no", nullable=true, insertable=false,updatable=false)
	private WebMember webMember;
	
	// 무료,유료 같은 타입 나누기 위한 용도
	@Column(name = "pay_type")
	private String pay_type;

	@ManyToOne(fetch=FetchType.LAZY)
	@JoinColumn(name="ni_idx", nullable=true, insertable=false,updatable=false)
	private WebNaverInfo webNaverInfo;

	@Column(name = "pp_idx")
	private Long pp_idx;
	
	@ManyToOne(fetch=FetchType.LAZY)
	@JoinColumn(name="pp_idx", nullable=true, insertable=false,updatable=false)
	private WebPayProduct webPayProduct;
	
	@Column(name = "dld_idx")
	private Long dld_idx;
	
	@Transient
	private WebDepositLogDetail webDepositLogDetail;
	
	@Column(name = "rr_idx")
    private Long rr_idx;
	
	@Transient
	private WebRefundRequest webRefundRequest;
	
}
