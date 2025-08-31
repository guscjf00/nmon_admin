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
import javax.persistence.OneToMany;
import javax.persistence.Transient;

import com.nmon.app.web.entity.WebDaetMemo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Data
@Entity
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(of = "ksr_idx")
public class KeywordSearchResult {

	//키
	@Id
	@Column(name = "ksr_idx")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long ksr_idx;

	//키워드명
	@Column(name = "keyword_name")
	private String keyword_name;

	//최종검색일
	@Column(name = "last_update")
	private Date last_update;

	//total_count
	@Column(name = "total_count")
	private Integer total_count;

	//last_start
	@Column(name = "last_start")
	private Date last_start;

	//req_sort
	@Column(name = "req_sort")
	private String req_sort;
	
	@Column(name = "state")
	private String state;
	
	@OneToMany(cascade=CascadeType.ALL, fetch=FetchType.LAZY)
	@JoinColumn(name="ksr_idx")
	private List<KeywordSearchResultDetail> keywordSearchResultDetails;

	@Transient
	private Integer success_cnt;
	@Transient
	private Integer fail_cnt;
}
