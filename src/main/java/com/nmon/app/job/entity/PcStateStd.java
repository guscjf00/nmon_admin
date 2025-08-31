package com.nmon.app.job.entity;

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
@EqualsAndHashCode(of = "pc_state_std_idx")
public class PcStateStd {

	//Key
	@Id
	@Column(name = "pc_state_std_idx")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long pc_state_std_idx;
	
	@Column(name = "start_std_hhmmss")
	private String start_std_hhmmss;
	
	@Column(name = "end_std_hhmmss")
	private String end_std_hhmmss;
	
	
}
