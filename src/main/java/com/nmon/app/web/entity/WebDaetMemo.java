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
@EqualsAndHashCode(of = "dm_idx")
public class WebDaetMemo {

	//키
	@Id
	@Column(name = "dm_idx")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long dm_idx;

	//내용
	@Column(name = "messages")
	private String messages;

	//키
	@Column(name = "member_no")
	private Long member_no;
	
	@Column(name = "use_yn")
	private Boolean use_yn=true;

	@ManyToOne(fetch=FetchType.LAZY)
	@JoinColumn(name="member_no", nullable=true, insertable=false,updatable=false)
	private WebMember webMember;

}
