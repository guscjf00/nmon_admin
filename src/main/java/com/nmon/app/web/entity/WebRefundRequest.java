package com.nmon.app.web.entity;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Transient;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Data
@Entity
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(of = "rr_idx")
public class WebRefundRequest {
	@Id
	@Column(name = "rr_idx")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long rr_idx;
	
	@Column(name = "refund_point")
    private Long refund_point;
	
	@Column(name = "refund_date")
	private Date refund_date;
	
	@Column(name = "refund_complete_date")
	private Date refund_complete_date;
	
	@Column(name = "refund_state")
	private String refund_state;
	
	@Column(name = "refund_bank")
	private String refund_bank;
	
	@Column(name = "refund_account_number")
	private String refund_account_number;
	
	@Column(name = "refund_account_name")
	private String refund_account_name;
	
	@Column(name = "phone_number")
	private String phone_number;
	
	@Column(name = "note")
	private String note;
	
	@Column(name = "member_no")
	private Long member_no;
	
	@ManyToOne(fetch=FetchType.LAZY)
	@JoinColumn(name="member_no", nullable=true, insertable=false,updatable=false)
	private WebMember webMember;
	
	@Column(name = "pl_idx")
	private Long pl_idx;
	
	@Transient
	private WebPayLog webPayLog;
	
}
