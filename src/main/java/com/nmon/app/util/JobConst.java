package com.nmon.app.util;

public class JobConst {
//	SeoResultDetail
//	- seo_state
//	 FAIL-실패
//	 COMPLETE-완료
	public static final String SEORESULTDETAIL_SEO_STATE_FAIL = "FAIL";
	public static final String SEORESULTDETAIL_SEO_STATE_COMPLETE = "COMPLETE";
	
//	NbNewPost
//	- gong_state
//	- daet_state 
//	 FAIL-실패
//	 COMPLETE-완료
	public static final String NBNEWPOST_GONG_STATE_FAIL = "FAIL";
	public static final String NBNEWPOST_GONG_STATE_COMPLETE = "COMPLETE";
	
	public static final String NBNEWPOST_DAET_STATE_FAIL = "FAIL";
	public static final String NBNEWPOST_DAET_STATE_COMPLETE = "COMPLETE";

//	RJob
//	- job_state
//	 REQUEST-요청
//	 ACCEPT-수락
//	 PROCEEDING-진행중
//	 COMPLETE-완료 
	public static final String RJOB_JOB_STATE_REQUEST = "REQUEST";
	public static final String RJOB_JOB_STATE_ACCEPT = "ACCEPT";
	public static final String RJOB_JOB_STATE_PROCEEDING = "PROCEEDING";
	public static final String RJOB_JOB_STATE_COMPLETE = "COMPLETE";
	public static final String RJOB_JOB_STATE_CANCLE = "CANCLE";
	 
	/**
	 * 네이버 로그인 요청
	 */
	public static final String RJOB_JOB_TYPE_NL = "NL";


	public static final String JOBLOG_JOB_TYPE_NAVER_LOGIN_REQUEST = "NL";
	public static final String JOBLOG_JOB_TYPE_NAVER = "NSNGND";
	public static final String JOBLOG_JOB_TYPE_NAVER_SEO = "NS";
	public static final String JOBLOG_JOB_TYPE_NAVER_GONG = "NG";
	public static final String JOBLOG_JOB_TYPE_NAVER_DAET = "ND";
	public static final String JOBLOG_JOB_TYPE_NAVER_KEYWORD = "NK";

}
