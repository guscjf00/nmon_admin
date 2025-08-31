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
import javax.persistence.Transient;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Data
@Entity
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(of = "ddm_idx")
public class WebDefaultDaetMemo {

	//키
	@Id
	@Column(name = "ddm_idx")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long ddm_idx;

	//내용
	@Column(name = "messages")
	private String messages;

	@Column(name = "use_yn")
	private Boolean use_yn=true;

}
