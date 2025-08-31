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
@EqualsAndHashCode(of = "nn_idx")
public class WebNaverNb {
	
	//키
	@Id
	@Column(name = "nn_idx")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long nn_idx;

	//블로그번호
	@Column(name = "blog_no")
	private String blog_no;

	//그룹명
	@Column(name = "group_name")
	private String group_name;
	
	@Column(name = "group_no")
	private String group_no;
	

	//이웃타입
	@Column(name = "nb_type")
	private String nb_type;

	//이웃명
	@Column(name = "nb_name")
	private String nb_name;

	//이웃아이디
	@Column(name = "nb_naver_id")
	private String nb_naver_id;

	@Column(name = "lately_post_date")
	private String lately_post_date;
	
	@Column(name = "add_date")
	private String add_date;
	
	//키
	@Column(name = "ni_idx")
	private Long ni_idx;

	
    
}
