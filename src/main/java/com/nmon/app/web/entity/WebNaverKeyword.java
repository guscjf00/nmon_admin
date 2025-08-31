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
@EqualsAndHashCode(of = "nk_idx")
public class WebNaverKeyword {

	//키
	@Id
	@Column(name = "nk_idx")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long nk_idx;

	//키워드명
	@Column(name = "keyword_name")
	private String keyword_name;

	//우선순위
	@Column(name = "priority")
	private Integer priority;

	//그룹번호
	@Column(name = "group_no")
	private String group_no;

	//키
	@Column(name = "ni_idx")
	private Long ni_idx;
	@Column(name = "state")
	private String state="RESCAN";

	@ManyToOne(fetch=FetchType.EAGER)
	@JoinColumn(name="ni_idx", nullable=true, insertable=false,updatable=false)
	private WebNaverInfo webNaverInfo;
}
