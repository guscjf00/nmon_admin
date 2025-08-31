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

import com.nmon.app.web.entity.WebNaverInfo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Data
@Entity
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(of = "ksrd_idx")
public class KeywordSearchResultDetail {

	//키
	@Id
	@Column(name = "ksrd_idx")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long ksrd_idx;

	//제목
	@Column(name = "title")
	private String title;

	//링크
	@Column(name = "link")
	private String link;

	//description
	@Column(name = "description")
	private String description;

	//bloggername
	@Column(name = "bloggername")
	private String bloggername;

	//bloggerlink
	@Column(name = "bloggerlink")
	private String bloggerlink;

	//naver_id
	@Column(name = "naver_id")
	private String naver_id;

	//postdate
	@Column(name = "postdate")
	private String postdate;

	//키
	@Column(name = "ksr_idx")
	private Long ksr_idx;

	@ManyToOne(fetch=FetchType.EAGER)
	@JoinColumn(name="ksr_idx", nullable=true, insertable=false,updatable=false)
	private KeywordSearchResult keywordSearchResult;

}
