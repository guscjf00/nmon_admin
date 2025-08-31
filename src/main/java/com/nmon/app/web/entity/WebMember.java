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
@EqualsAndHashCode(of = "member_no")
public class WebMember {

	@Id
	@Column(name = "member_no")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long member_no;

	@Column(name = "member_id", unique = true, length = 20)
    private String member_id;
	
	@Column(name = "member_password")
    private String member_password;	
	
    @Column(name = "phone_number")
    private String phone_number;
    
	@Column(name = "email")
    private String email;
	
	@Column(name = "display_name")
    private String display_name;
	
	@Column(name = "reg_date")
    private Date reg_date;
	
	@Column(name = "last_login_date")
    private Date last_login_date;
	
	@Column(name = "auth_date")
    private Date auth_date;
	
	@Column(name = "email_auth")
	private Boolean email_auth=false;
	
	@Column(name = "email_auth_key")
	private String email_auth_key;
	
	@Column(name = "exit_date")
    private Date exit_date;
	@Column(name = "token")
	private String token;
	
	@Column(name = "points")
	private Long points=(long) 0;
	
	@Transient
	private Integer naver_count=0;
	@Transient
	private Integer n_total_cnt=0;
	@Transient
	private Integer n_enable_cnt=0;
	@Transient
	private Integer n_disable_cnt=0;
    
    @OneToMany(cascade=CascadeType.ALL, fetch=FetchType.EAGER)
	@JoinColumn(name="member_no")
	private List<WebMemberRole> roles;
    
    @OneToMany(cascade=CascadeType.ALL, fetch=FetchType.LAZY)
	@JoinColumn(name="member_no")
	private List<WebNaverInfo> naverInfos;

	@OneToMany(cascade=CascadeType.ALL, fetch=FetchType.LAZY)
	@JoinColumn(name="member_no")
	private List<WebSeoMemo> webSeoMemos;
	
	@OneToMany(cascade=CascadeType.ALL, fetch=FetchType.LAZY)
	@JoinColumn(name="member_no")
	private List<WebDaetMemo> webDaetMemos;
	
//	@OneToMany(cascade=CascadeType.ALL, fetch=FetchType.LAZY)
//	@JoinColumn(name="member_no")
//	private List<WebDepositSchedule> webDepositSchedules;
	
	@OneToMany(cascade=CascadeType.ALL, fetch=FetchType.LAZY)
	@JoinColumn(name="member_no")
	private List<WebRefundRequest> webRefundRequests;
	
	@Column(name = "member_type")
	private String member_type;
	
	@Column(name = "ppg_idx")
	private Long ppg_idx;
	
	@ManyToOne(fetch=FetchType.LAZY)
	@JoinColumn(name="ppg_idx", nullable=true, insertable=false,updatable=false)
	private WebPayProductGroup webPayProductGroup;
    
    public WebMember(String member_id, String member_password, String display_name) {
		super();
		this.member_id = member_id;
		this.member_password = member_password;
		this.display_name = display_name;
	}
    
    
}
