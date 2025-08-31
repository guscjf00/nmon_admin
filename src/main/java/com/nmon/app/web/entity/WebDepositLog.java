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
@EqualsAndHashCode(of = "dl_idx")
public class WebDepositLog {

	@Id
	@Column(name = "dl_idx")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long dl_idx;
	
	@Column(name = "post_time")
	private String post_time;
	
	@Column(name = "post_date")
	private Date post_date;
	
	@Column(name = "complete_date")
	private Date complete_date;
	
	@Column(name = "title")
	private String title;
	
	@Column(name = "contents")
	private String contents;
	
	@Column(name = "note")
	private String note;
	
	@Column(name = "depositor_name")
	private String depositor_name;
	
	@Column(name = "deposit_price")
	private Long deposit_price;
	
	@Column(name = "unit_state")
	private String unit_state;
	
	@Column(name = "max_point_state")
	private String max_point_state;
	
	@Column(name = "state")
	private String state;
	
	@Column(name = "bank")
	private String bank;
	@Column(name = "deal_type")
	private String deal_type;
	
	@Column(name = "member_no")
	private Long member_no;
	
	@ManyToOne(fetch=FetchType.EAGER)
	@JoinColumn(name="member_no", nullable=true, insertable=false,updatable=false)
	private WebMember webMember;
	
	@OneToMany(cascade=CascadeType.ALL, fetch=FetchType.LAZY)
	@JoinColumn(name="dl_idx")
	private List<WebDepositLogDetail> webDepositLogDetails;
	
}
