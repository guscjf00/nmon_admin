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
@EqualsAndHashCode(of = "nng_idx")
public class WebNaverNbGroup {

	//키
	@Id
	@Column(name = "nng_idx")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long nng_idx;
	
	//그룹번호
	@Column(name = "group_no")
	private String group_no;
	
	//그룹명
	@Column(name = "group_name")
	private String group_name;
	
	//키
	@Column(name = "ni_idx")
	private Long ni_idx;
	

	    
    
}
