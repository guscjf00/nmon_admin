package com.nmon.app.web.mapper;

import java.util.List;
import java.util.Map;

import org.apache.ibatis.annotations.Mapper;

import com.nmon.app.web.entity.WebBoardNotice;
import com.nmon.app.web.entity.WebDepositLog;
import com.nmon.app.web.entity.WebJobLog;
import com.nmon.app.web.entity.WebJobResult;
import com.nmon.app.web.entity.WebMember;
import com.nmon.app.web.entity.WebNaverInfo;
import com.nmon.app.web.entity.WebNaverKeyword;
import com.nmon.app.web.entity.WebNaverNbGroup;
import com.nmon.app.web.entity.WebPayLog;
import com.nmon.app.web.entity.WebRefundRequest;

@Mapper
public interface WebDataMapper {
	Map<String, Object> countSum(Map<String, Object> param);
	List<WebMember> memberList(Map<String, Object> map);
	Long getTotalRemainPoints(Map<String, Object> map);
	Integer memberCount(Map<String, Object> map);
	Integer memberCountTotal(Map<String, Object> map);
	Integer memberCountEnable(Map<String, Object> map);
	Integer memberCountDisable(Map<String, Object> map);
	
	List<WebNaverInfo> findLoginJob();
	List<WebNaverInfo> findOtherJob();
	List<String> findOtherJobKeyword();
	
	List<WebJobResult> listJobResult(Map<String, Object> map);
	Integer countJobResult(Map<String, Object> map);
	
	List<WebBoardNotice> getListWebBoardNotice(Map<String, Object> map);
	Integer countNotice(Map<String, Object> map);
	
	
	
	Integer countWebDepositLog(Map<String, Object> map);
	List<WebDepositLog> listWebDepositLog(Map<String, Object> map);
	
	Integer countWebPayLog(Map<String, Object> map);
	List<WebPayLog> listWebPayLog(Map<String, Object> map);
	Integer countWebJobLog(Map<String, Object> map);
	List<WebJobLog> listWebJobLog(Map<String, Object> map);
	
//	void updateWebDepositScheduleState();
	void updateWebRefundRequestState();
	
	Integer countWebRefundRequest(Map<String, Object> map);	
	List<WebRefundRequest> listWebRefundRequest(Map<String, Object> map);
	
	Long sumMemberPoints(Map<String, Object> map);
	void updateKeywordAlready(Map<String, Object> map);
	void updateKeywordJobRequest(Map<String, Object> map);
	
	WebMember getWebMemberByDisplayName(Map<String, Object> map);
	
	void updateWebDepositLogState();
	
	void deleteNaverNbGroups(Map<String, Object> map);
	void deleteNaverNbs(Map<String, Object> map);
	
	void resetWebJobResultCount(Map<String, Object> map);
	void updateWebJobResultCount(WebJobResult webJobResult);
	
	void updateWebNaverInfo(WebNaverInfo data);
	
	WebNaverInfo selectWebNaverInfo(Map<String, Object> map);
	List<WebNaverNbGroup> listWebNaverNbGroup(Map<String, Object> map);
	List<WebNaverKeyword> listWebNaverKeyword(Map<String, Object> map);
	
	void deleteWebNaverKeywordByNiIdx(Map<String, Object> map);
	
	List<Map<String, Object>> seo_stat1(Map<String, Object> map);
	List<Map<String, Object>> seo_stat2(Map<String, Object> map);
	List<Map<String, Object>> seo_stat3(Map<String, Object> map);
}
