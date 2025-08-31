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

import org.springframework.format.annotation.DateTimeFormat;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Data
@Entity
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(of = "ni_idx")
public class WebNaverInfo {

	//키
	@Id
	@Column(name = "ni_idx")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long ni_idx;
	//네이버아이디
	@Column(name = "naver_id")
	private String naver_id;
	//네이버비밀번호
	@Column(name = "naver_pwd")
	private String naver_pwd;
	//로그인확인상태
	@Column(name = "login_confirm_state")
	private String login_confirm_state;
	//전체세팅상태
	@Column(name = "complete_state")
	private String complete_state;
	//최종세팅
	@Column(name = "complete_date")
	private Date complete_date;
	//서이추권한
	@Column(name = "seo_auth")
	private String seo_auth;
	//공감댓글권한
	@Column(name = "gong_daet_auth")
	private String gong_daet_auth;
	//키워드가능갯수
	@Column(name = "keyword_count")
	private Integer keyword_count=5;
	//서이추기능
	@Column(name = "seo_onoff")
	private String seo_onoff="ON";
	//공감기능
	@Column(name = "gong_onoff")
	private String gong_onoff="ON";
	//댓글기능
	@Column(name = "daet_onoff")
	private String daet_onoff="ON";
	//서이추권한갯수
	@Column(name = "seo_auth_count")
	private Integer seo_auth_count=100;
	//서이추최대갯수
	@Column(name = "seo_max_count")
	private Integer seo_max_count=100;
	//공감권한갯수
	@Column(name = "gong_auth_count")
	private Integer gong_auth_count=50;
	//공감최대갯수
	@Column(name = "gong_max_count")
	private Integer gong_max_count=50;
	//댓글권한갯수
	@Column(name = "daet_auth_count")
	private Integer daet_auth_count=100;
	//댓글최대갯수
	@Column(name = "daet_max_count")
	private Integer daet_max_count=100;
	//작업예약시각
	@Column(name = "job_reserv_time")
	private String job_reserv_time="06:00";
	//고정pc번호
	@Column(name = "pc_no")
	private Long pc_no;
	
	//사용시작시각
	@DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	@Column(name = "start_date_seo")
	private Date start_date_seo;
	@DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	@Column(name = "start_date_gong")
	private Date start_date_gong;
	@DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	@Column(name = "start_date_daet")
	private Date start_date_daet;
	
	@Column(name = "id_fixed")
	private Boolean id_fixed=false;
	
	//최종사용시각
	@DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	@Column(name = "auth_date_seo")
	private Date auth_date_seo;
	@DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	@Column(name = "auth_date_gong")
	private Date auth_date_gong;
	@DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	@Column(name = "auth_date_daet")
	private Date auth_date_daet;
	
	//서이추요청메시지
	@Column(name = "seo_messages")
	private String seo_messages;
	//댓글메시지
	@Column(name = "daet_messages")
	private String daet_messages;
	//회원번호
	@Column(name = "member_no")
	private Long member_no;
	
	//인증요청여부
	@Column(name = "auth_request")
	private String auth_request="NO";
	@Column(name = "max_try_count")
	private Integer max_try_count=1;
	
	@Column(name = "new_post_group_no")
	private String new_post_group_no="0";
	
	/**
	 * all 전부
	 * nb 이웃만
	 * each_nb 서로이웃만
	 */
	@Column(name = "new_post_nb_option")
	private String new_post_nb_option="all";
	
	//인증요청중인지 여부
	@Column(name = "authing")
	private Boolean authing= false;
	
	@DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	@Column(name = "last_update")
	private Date last_update;
	
	@Column(name = "start_enable")
	private Boolean start_enable=false;
	
	@Column(name = "seo_memo_random")
	private Boolean seo_memo_random=false;
	
	@Column(name = "daet_memo_random")
	private Boolean daet_memo_random=false;
	
	
	@Column(name = "group_excess_create_yn")
	private Boolean group_excess_create_yn=true;
	
	@Transient
	private Boolean seo_enable_yn = false;
	@Transient
	private Boolean gong_enable_yn = false;
	@Transient
	private Boolean daet_enable_yn = false;
	
	
	@Transient
	private String group_excess_create_check;
	
	@OneToMany(cascade=CascadeType.ALL, fetch=FetchType.LAZY)
	@JoinColumn(name="ni_idx")
	private List<WebJobLog> webJobLogs;
	
	@OneToMany(cascade=CascadeType.ALL, fetch=FetchType.LAZY)
	@JoinColumn(name="ni_idx")
	private List<WebPayLog> webPayLogs;
	
	@OneToMany(cascade=CascadeType.ALL, fetch=FetchType.LAZY)
	@JoinColumn(name="ni_idx")
	private List<WebJobResult> webJobResults;
	
	@OneToMany(cascade=CascadeType.ALL, fetch=FetchType.LAZY)
	@JoinColumn(name="ni_idx")
	private List<WebNaverKeyword> webNaverKeywords;
	
	@OneToMany(cascade=CascadeType.ALL, fetch=FetchType.LAZY)
	@JoinColumn(name="ni_idx")
	private List<WebNaverNbGroup> webNaverNbGroups;
	
	@OneToMany(cascade=CascadeType.ALL, fetch=FetchType.LAZY)
	@JoinColumn(name="ni_idx")
	private List<WebNaverNb> webNaverNbs;
	
	
	@ManyToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "member_no", nullable = true, insertable = false, updatable = false)
	private WebMember webMember;
	
	@Column(name = "execute_option")
	private String execute_option="http";
	
	@Column(name = "clear_seo_day")
	private Long clear_seo_day=30L;
}
