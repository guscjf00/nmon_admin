package com.nmon.app.web.entity;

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

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Data
@Entity
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(of = "ppg_idx")
public class WebPayProductGroup {

	@Id
	@Column(name = "ppg_idx")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long ppg_idx;
	
	//그룹명
	@Column(name = "product_group_name")
	private String product_group_name;
	
	@Column(name = "orderby")
	private Integer orderby;
	
	@Column(name = "use_yn")
	private Boolean use_yn=true;
	
	@Column(name = "default_yn")
	private Boolean default_yn=false;
	
	@OneToMany(cascade=CascadeType.ALL, fetch=FetchType.LAZY)
	@JoinColumn(name="ppg_idx")
	private List<WebPayProduct> webPayProducts;
	
	@OneToMany(cascade=CascadeType.ALL, fetch=FetchType.LAZY)
	@JoinColumn(name="ppg_idx")
	private List<WebMember> webMembers;
	
	
	
	
}
