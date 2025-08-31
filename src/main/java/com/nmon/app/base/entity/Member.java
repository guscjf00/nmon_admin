package com.nmon.app.base.entity;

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
@EqualsAndHashCode(of = "member_no")
public class Member {

	@Id
	@Column(name = "member_no")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer member_no;

	@Column(name = "member_id", unique = true, length = 20)
    private String member_id;
	
	@Column(name = "member_password")
    private String member_password;	
	
	@Column(name = "display_name")
	private String display_name;	
	
	@Column(name = "reg_date")
    private Date reg_date = new Date();
	
	@Column(name = "last_login_date")
    private Date last_login_date = new Date();
	
    
    @OneToMany(cascade=CascadeType.ALL, fetch=FetchType.EAGER)
	@JoinColumn(name="member_no")
	private List<MemberRole> roles;
    
    
    public Member(String member_id, String member_password, String display_name) {
		super();
		this.member_id = member_id;
		this.member_password = member_password;
		this.display_name = display_name;
	}
    
    
}
