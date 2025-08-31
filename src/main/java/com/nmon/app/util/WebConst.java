package com.nmon.app.util;

public class WebConst {
	
	
//	WebJobResult
//	-seo_state
//	-gong_state
//	-daet_state
//	 REQUEST-요청중
//	 PROCEEDING-진행중
//	 FAIL-실패
//	 COMPLETE-완료
	public static final String WEBJOBRESULT_SEO_STATE_REQUEST = "REQUEST";
	public static final String WEBJOBRESULT_SEO_STATE_PROCEEDING = "PROCEEDING";
	public static final String WEBJOBRESULT_SEO_STATE_FAIL = "FAIL";
	public static final String WEBJOBRESULT_SEO_STATE_COMPLETE = "COMPLETE";
	
	public static final String WEBJOBRESULT_GONG_STATE_REQUEST = "REQUEST";
	public static final String WEBJOBRESULT_GONG_STATE_PROCEEDING = "PROCEEDING";
	public static final String WEBJOBRESULT_GONG_STATE_FAIL = "FAIL";
	public static final String WEBJOBRESULT_GONG_STATE_COMPLETE = "COMPLETE";
	
	public static final String WEBJOBRESULT_DAET_STATE_REQUEST = "REQUEST";
	public static final String WEBJOBRESULT_DAET_STATE_PROCEEDING = "PROCEEDING";
	public static final String WEBJOBRESULT_DAET_STATE_FAIL = "FAIL";
	public static final String WEBJOBRESULT_DAET_STATE_COMPLETE = "COMPLETE";
	
	
//	WebNaverInfo
//	-login_confirm_state
//	-complete_state
//	 REQUEST-요청중
//	 PROCEEDING-진행중
//	 FAIL-실패
//	 COMPLETE-완료
	
	public static final String WEBNAVERINFO_LOGIN_CONFIRM_STATE_STATE_REQUEST = "REQUEST";
	public static final String WEBNAVERINFO_LOGIN_CONFIRM_STATE_STATE_PROCEEDING = "PROCEEDING";
	public static final String WEBNAVERINFO_LOGIN_CONFIRM_STATE_STATE_FAIL = "FAIL";
	public static final String WEBNAVERINFO_LOGIN_CONFIRM_STATE_STATE_COMPLETE = "COMPLETE";
	
	public static final String WEBNAVERINFO_COMPLETE_STATE_STATE_REQUEST = "REQUEST";
	public static final String WEBNAVERINFO_COMPLETE_STATE_STATE_PROCEEDING = "PROCEEDING";
	public static final String WEBNAVERINFO_COMPLETE_STATE_STATE_FAIL = "FAIL";
	public static final String WEBNAVERINFO_COMPLETE_STATE_STATE_COMPLETE = "COMPLETE";
	
	
	//환불상태
	//요청
	public static final String WEBREFUNDREQUEST_STATE_REQUEST = "REQUEST";
	//취소
	public static final String WEBREFUNDREQUEST_STATE_CANCLE = "CANCLE";
	//시간초과
	public static final String WEBREFUNDREQUEST_STATE_EXCESS = "EXCESS";
	//완료
	public static final String WEBREFUNDREQUEST_STATE_COMPLETE = "COMPLETE";

	public static final String WEBDEPOSITLOG_STATE_COMPLETE = "COMPLETE";
	
	public static final String WEBDEPOSITLOG_STATE_UNIT_MISMATCH = "MISMATCH";
	public static final String WEBDEPOSITLOG_STATE_UNIT_MATCH = "MATCH";
	
	public static final String WEBDEPOSITLOG_STATE_MAX_POINT_OVER = "OVER";
	public static final String WEBDEPOSITLOG_STATE_MAX_POINT_NOT_OVER = "NOT_OVER";
	
	public static final String WEBDEPOSITLOGDETAIL_PROCESS_TYPE_POINT = "POINT";
	public static final String WEBDEPOSITLOGDETAIL_PROCESS_TYPE_REFUNC = "REFUNC";
}
