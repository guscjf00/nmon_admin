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
@EqualsAndHashCode(of = "dld_idx")
public class WebDepositLogDetail {

	@Id
	@Column(name = "dld_idx")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long dld_idx;
	
	@Column(name = "process_price")
	private Long process_price;
	
	@Column(name = "commission")
	private Long commission;
	
	@Column(name = "process_type")
	private String process_type;
	
	@Column(name = "process_date")
	private Date process_date;

	@Column(name = "note")
	private String note;
	
	@Column(name = "pl_idx")
	private Long pl_idx;
	@Transient
	private WebPayLog webPayLog;
	
	@Column(name = "dl_idx")
	private Long dl_idx;
	
	@ManyToOne(fetch=FetchType.EAGER)
	@JoinColumn(name="dl_idx", nullable=true, insertable=false,updatable=false)
	private WebDepositLog webDepositLog;
}
