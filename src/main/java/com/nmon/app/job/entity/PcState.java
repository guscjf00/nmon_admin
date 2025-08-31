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
@EqualsAndHashCode(of = "pc_state_idx")
public class PcState {

	//Key
	@Id
	@Column(name = "pc_state_idx")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long pc_state_idx;
	
	@Column(name = "total_memory")
	private Long total_memory;
	
	@Column(name = "free_memory")
	private Long free_memory;
	
	@Column(name = "jvm_cpu")
	private Double jvm_cpu;
	
	@Column(name = "system_cpu")
	private Double system_cpu;
	
	@Column(name = "system_cpu_load_percent")
	private Long system_cpu_load_percent;
	
	@Column(name = "memory_usage_percent")
	private Long memory_usage_percent;

	//Key
	@Column(name = "pc_no")
	private Long pc_no;
	
	@Column(name = "reg_date")
	private Date reg_date;

	@ManyToOne(fetch=FetchType.EAGER)
	@JoinColumn(name="pc_no", nullable=true, insertable=false,updatable=false)
	private JobPc jobPc;
}
