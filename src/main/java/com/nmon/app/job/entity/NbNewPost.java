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

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Data
@Entity
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(of = "nnp_idx")
public class NbNewPost {

	// Key
	@Id
	@Column(name = "nnp_idx")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long nnp_idx;

	// 이웃아이디
//	@Column(name = "nb_naver_id")
//	private String nb_naver_id;

	// 블로그번호
	@Column(name = "blog_no")
	private String blog_no;

	// 포스트번호
	@Column(name = "post_no")
	private String post_no;

	// 작업일
	@Column(name = "job_date")
	private String job_date;
	
	@Column(name = "gong_complete_date")
	private Date gong_complete_date;
	@Column(name = "daet_complete_date")
	private Date daet_complete_date;
	
	@Column(name = "gong_complete_date_ymd")
	private String gong_complete_date_ymd;
	@Column(name = "daet_complete_date_ymd")
	private String daet_complete_date_ymd;

	// 공감상태
	@Column(name = "gong_state")
	private String gong_state;

	// 댓글상태
	@Column(name = "daet_state")
	private String daet_state;

	// 키
	@Column(name = "ni_idx")
	private Long ni_idx;

	@Column(name = "blogUrl")
	private String blogUrl;

	@Column(name = "blogId")
	private String blogId;

	@Column(name = "nickName")
	private String nickName;

	@Column(name = "postUrl")
	private String postUrl;

	@Column(name = "logNo")
	private Long logNo;

	@Column(name = "logCode")
	private Long logCode;

	@Column(name = "title")
	private String title;

	@Column(name = "briefContents")
	private String briefContents;

	@Column(name = "addDate")
	private Long addDate;

	@Column(name = "scrapYn")
	private Boolean scrapYn;

	@Column(name = "gdid")
	private String gdid;

	@Column(name = "isVRMainThumbnail")
	private Boolean isVRMainThumbnail;

	@Column(name = "sympathyEnable")
	private Boolean sympathyEnable;

	@Column(name = "sympathyCnt")
	private Long sympathyCnt;

	@Column(name = "commentEnable")
	private Boolean commentEnable;

	@Column(name = "commentCnt")
	private Long commentCnt;

	@Column(name = "hasThumbnail")
	private Boolean hasThumbnail;

	@Column(name = "profileUrl")
	private String profileUrl;

	@Column(name = "titleWithInspectMessage")
	private String titleWithInspectMessage;

	@Column(name = "blogName")
	private String blogName;

	@Column(name = "isMemolog")
	private Boolean isMemolog;

	@Column(name = "allOpenPost")
	private Boolean allOpenPost;

	@Column(name = "smartEditorVersion")
	private Long smartEditorVersion;

	@Column(name = "isScrapEnable")
	private Boolean isScrapEnable;

	@Column(name = "thisDayPost")
	private Boolean thisDayPost;

	@Column(name = "isOutSideAllow")
	private Boolean isOutSideAllow;

	@Column(name = "readed")
	private Boolean readed;

}
