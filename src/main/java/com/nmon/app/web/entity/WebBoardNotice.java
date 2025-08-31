package com.nmon.app.web.entity;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Data
@Entity
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(of = "board_no")
public class WebBoardNotice {

	@Id
	@Column(name = "board_no")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long board_no;

	@Column(name = "title")
    private String title;
	
	@Column(name = "contents")
    private String contents;
	
	@Column(name = "reg_date")
    private Date reg_date = new Date();
	
	@Column(name = "member_no")
    private Long member_no;

	@Column(name = "use_yn")
	private Boolean use_yn=true;
}
