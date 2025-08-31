package com.nmon.app.web.service;

import java.io.UnsupportedEncodingException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

import javax.annotation.PostConstruct;

import org.hibernate.Hibernate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.nmon.app.firebase.service.AndroidPushNotificationsService;
import com.nmon.app.job.entity.JobPc;
import com.nmon.app.job.entity.KeywordSearchResult;
import com.nmon.app.job.entity.MemberToken;
import com.nmon.app.job.mapper.JobDataMapper;
import com.nmon.app.job.repository.JobPcRepositoryCrud;
import com.nmon.app.job.repository.MemberTokenRepositoryCrud;
import com.nmon.app.util.Paging;
import com.nmon.app.util.WebConst;
import com.nmon.app.web.entity.OnlyObjectSeoStat;
import com.nmon.app.web.entity.WebBoardNotice;
import com.nmon.app.web.entity.WebDaetMemo;
import com.nmon.app.web.entity.WebDefaultDaetMemo;
import com.nmon.app.web.entity.WebDefaultSeoMemo;
import com.nmon.app.web.entity.WebDefaultSetting;
import com.nmon.app.web.entity.WebDepositLog;
import com.nmon.app.web.entity.WebDepositLogDetail;
import com.nmon.app.web.entity.WebJobLog;
import com.nmon.app.web.entity.WebJobResult;
import com.nmon.app.web.entity.WebMember;
import com.nmon.app.web.entity.WebNaverInfo;
import com.nmon.app.web.entity.WebNaverKeyword;
import com.nmon.app.web.entity.WebNaverNbGroup;
import com.nmon.app.web.entity.WebPayLog;
import com.nmon.app.web.entity.WebPayProduct;
import com.nmon.app.web.entity.WebPayProductGroup;
import com.nmon.app.web.entity.WebRefundRequest;
import com.nmon.app.web.entity.WebSeoMemo;
import com.nmon.app.web.mapper.WebDataMapper;
import com.nmon.app.web.repository.WebBoardNoticeRepositoryCrud;
import com.nmon.app.web.repository.WebDaetMemoRepositoryCrud;
import com.nmon.app.web.repository.WebDefaultDaetMemoRepositoryCrud;
import com.nmon.app.web.repository.WebDefaultSeoMemoRepositoryCrud;
import com.nmon.app.web.repository.WebDefaultSettingRepositoryCrud;
import com.nmon.app.web.repository.WebDepositLogDetailRepositoryCrud;
import com.nmon.app.web.repository.WebDepositLogRepositoryCrud;
import com.nmon.app.web.repository.WebJobResultRepositoryCrud;
import com.nmon.app.web.repository.WebMemberRepositoryJpa;
import com.nmon.app.web.repository.WebMemberRepositoryPage;
import com.nmon.app.web.repository.WebNaverInfoRepositoryCrud;
import com.nmon.app.web.repository.WebNaverKeywordRepositoryCrud;
import com.nmon.app.web.repository.WebPayLogRepositoryCrud;
import com.nmon.app.web.repository.WebPayProductGroupRepositoryCrud;
import com.nmon.app.web.repository.WebPayProductRepositoryCrud;
import com.nmon.app.web.repository.WebRefundRequestRepositoryCrud;
import com.nmon.app.web.repository.WebSeoMemoRepositoryCrud;


@Service
public class WebService {
	
	@Autowired
	private WebNaverKeywordRepositoryCrud webNaverKeywordRepositoryCrud;
	@Autowired
	private WebMemberRepositoryJpa webMemberRepositoryJpa;
	
	@Autowired
	private WebMemberRepositoryPage webMemberRepositoryPage;
	
	@Autowired
	private WebNaverInfoRepositoryCrud webNaverInfoRepositoryCrud;
	
	@Autowired
	private JobPcRepositoryCrud jobPcRepositoryCrud;
	
	@Autowired
	private WebJobResultRepositoryCrud webJobResultRepositoryCrud;
	
	@Autowired
	private WebBoardNoticeRepositoryCrud webBoardNoticeRepositoryCrud;
	
	@Autowired
	private WebDefaultSeoMemoRepositoryCrud webDefaultSeoMemoRepositoryCrud;
	
	@Autowired
	private WebDefaultDaetMemoRepositoryCrud webDefaultDaetMemoRepositoryCrud;
	
	@Autowired
	private WebPayProductRepositoryCrud webPayProductRepositoryCrud;
	
	
	@Autowired
	private WebRefundRequestRepositoryCrud webRefundRequestRepositoryCrud;
	
	@Autowired
	private WebPayLogRepositoryCrud webPayLogRepositoryCrud;
	
	@Autowired
	private WebDataMapper webDataMapper;
	
	@Autowired
	private JobDataMapper jobDataMapper;
	
	@Autowired
	private PasswordEncoder passwordEncoder;
	
	@Autowired
	private WebDefaultSettingRepositoryCrud webDefaultSettingRepositoryCrud;
	
	@Autowired
	private WebDepositLogRepositoryCrud webDepositLogRepositoryCrud;
	@Autowired
	private WebDepositLogDetailRepositoryCrud webDepositLogDetailRepositoryCrud;
	
	@Autowired
	private MemberTokenRepositoryCrud memberTokenRepositoryCrud;
	
	@Autowired
	 private AndroidPushNotificationsService androidPushNotificationsService;
	
	
	@Autowired
	private WebSeoMemoRepositoryCrud webSeoMemoRepositoryCrud;
	
	@Autowired
	private WebDaetMemoRepositoryCrud webDaetMemoRepositoryCrud;
	
	@Autowired
	private WebPayProductGroupRepositoryCrud webPayProductGroupRepositoryCrud;
	
	@PostConstruct
	public void init() {
		List<WebDefaultSetting> list = webDefaultSettingRepositoryCrud.findAll();
		if(list.size()==0) {
			WebDefaultSetting data = new WebDefaultSetting();
			webDefaultSettingRepositoryCrud.save(data);
		}
		
		Long count = webPayProductGroupRepositoryCrud.count();
		
		if(count==0) {
			WebPayProductGroup data = new WebPayProductGroup();
			data.setDefault_yn(true);
			data.setOrderby(0);
			data.setUse_yn(true);
			data.setProduct_group_name("기본 그룹");
			webPayProductGroupRepositoryCrud.save(data);
		}
	}
	
	public WebDefaultSetting getWebDefaultSetting() {
		List<WebDefaultSetting> list = webDefaultSettingRepositoryCrud.findAll();
		return list.get(0);
	}
	public WebDefaultSetting saveWebDefaultSetting(WebDefaultSetting data) {
		List<WebDefaultSetting> list = webDefaultSettingRepositoryCrud.findAll();
		Long ds_idx = list.get(0).getDs_idx();
		data.setDs_idx(ds_idx);
	
		return webDefaultSettingRepositoryCrud.save(data);
	}
	
	
	public WebNaverInfo getWebNaverInfo(Long ni_idx) {
		return webNaverInfoRepositoryCrud.findById(ni_idx).get();
	}
		
	public Long countMember() {
		return webMemberRepositoryJpa.count();
	}
	
	public List<WebMember> list(String member_id, String email) {
		Map<String, Object> map = new HashMap<String, Object>();
		
		map.put("member_id", member_id);
		map.put("email", email);
		
		return webDataMapper.memberList(map);
	}
	public Long getTotalRemainPoints(String member_id, String email) {
		Map<String, Object> map = new HashMap<String, Object>();
		
		map.put("member_id", member_id);
		map.put("email", email);
		
		return webDataMapper.getTotalRemainPoints(map);
	}
	
	public Integer count(String member_id, String email) {
		Map<String, Object> map = new HashMap<String, Object>();
		
		map.put("member_id", member_id);
		map.put("email", email);
		
		return webDataMapper.memberCount(map);
	}
	public Integer memberCountEnable() {
		Map<String, Object> map = new HashMap<String, Object>();
		return webDataMapper.memberCountEnable(map);
	}
	public Integer memberCountDisable() {
		Map<String, Object> map = new HashMap<String, Object>();
		return webDataMapper.memberCountDisable(map);
	}
	
	@org.springframework.transaction.annotation.Transactional(value = "webTransactionManager")
	public WebMember get(Long member_no) {
		WebMember webMember = webMemberRepositoryJpa.findByMemberNo(member_no);
		webMember.getNaverInfos().iterator();
		Hibernate.initialize(webMember.getNaverInfos());
		return webMember;
	}
	public WebNaverInfo addUpdateWebNaverInfo(WebNaverInfo data) {
		if(data.getNi_idx()==null) {
			data = webNaverInfoRepositoryCrud.save(data);
		} else {
			webDataMapper.updateWebNaverInfo(data);
		}
		return data;
	}
	
	public void authRequest(Long ni_idx) {
		WebNaverInfo data = webNaverInfoRepositoryCrud.findById(ni_idx).get();
		data.setAuth_request("YES");
		webDataMapper.updateWebNaverInfo(data);
		//webNaverInfoRepositoryCrud.save(data);
	}
	public void cancleRequest(Long ni_idx) {
		WebNaverInfo data = webNaverInfoRepositoryCrud.findById(ni_idx).get();
		data.setAuth_request("NO");
		webDataMapper.updateWebNaverInfo(data);
	}
	
	public JobPc getJobPcByIdx(Long pc_no) {
		return jobPcRepositoryCrud.findById(pc_no).get();
	}
	
	public JobPc saveOrUpdateJobPc(JobPc data) {
		return jobPcRepositoryCrud.save(data);
	}
	public void deleteJobPc(JobPc data) {
		jobPcRepositoryCrud.delete(data);
	}
	
	public List<JobPc> getJobPcs(Paging paging) {
		Map<String, Object> map = new HashMap<String, Object>();
		map.put("paging", paging);
		List<JobPc> list = jobDataMapper.selectJobPcs(map);
		return list;
	}
	
	public Integer countJobPcs() {
		Map<String, Object> map = new HashMap<String, Object>();
		return jobDataMapper.countJobPcs(map);
	}
	
	
	public List<WebJobResult> listJobResult(String day, String naver_id, String member_id, String email, String display_name, Paging paging) {
		Map<String, Object> map = new HashMap<String, Object>();
		map.put("day", day);
		map.put("naver_id", naver_id);
		map.put("member_id", member_id);
		map.put("email", email);
		map.put("display_name", display_name);
		map.put("paging", paging);
		
		return webDataMapper.listJobResult(map);
	}
	
	public Integer countJobResult(String day, String naver_id, String member_id, String email, String display_name) {
		Map<String, Object> map = new HashMap<String, Object>();
		map.put("day", day);
		map.put("naver_id", naver_id);
		map.put("member_id", member_id);
		map.put("email", email);
		map.put("display_name", display_name);
		
		return webDataMapper.countJobResult(map);
	}
	
	public void resetWebJobResult(Long jr_idx) {
		WebJobResult data = webJobResultRepositoryCrud.findById(jr_idx).get();
		if(data != null) {
			data.setTry_count(0);
			webJobResultRepositoryCrud.save(data);
		}
	}
	public void resetWebJobResultCount(Long jr_idx) {
		Map<String, Object> map = new HashMap<String, Object>();
		map.put("jr_idx", jr_idx);
		webDataMapper.resetWebJobResultCount(map);
	}
	public void updateWebJobResultCount(WebJobResult data) {
		webDataMapper.updateWebJobResultCount(data);
	}

	public List<WebBoardNotice> getListWebBoardNotice(Paging paging) {
		Map<String, Object> map = new HashMap<String, Object>();
		map.put("paging", paging);
		List<WebBoardNotice> list = webDataMapper.getListWebBoardNotice(map);
		return list;
	}

	public Integer countNotice() {
		Map<String, Object> map = new HashMap<String, Object>();
		//map.put("member_no", member_no);
		Integer count = webDataMapper.countNotice(map);
		return count;
	}
	
	public WebBoardNotice getWebBoardNotice(Long board_no) {
		return webBoardNoticeRepositoryCrud.findById(board_no).get();
	}
	
	public WebBoardNotice saveWebBoardNotice(WebBoardNotice data) {
		if(data.getBoard_no() != null) {
			WebBoardNotice existData = getWebBoardNotice(data.getBoard_no());
			if(existData!=null) {
				existData.setTitle(data.getTitle());
				existData.setContents(data.getContents());
			}
		}
		
		return webBoardNoticeRepositoryCrud.save(data);
	}
	public void deleteWebBoardNotice(Long board_no) {
		webBoardNoticeRepositoryCrud.deleteById(board_no);
	}
	
	public List<WebDefaultSeoMemo> listWebDefaultSeoMemo() {
		return webDefaultSeoMemoRepositoryCrud.findAll();
	}
	public WebDefaultSeoMemo saveOrUpdateWebDefaultSeoMemo(WebDefaultSeoMemo data) {
		
		WebDefaultSeoMemo existData = new WebDefaultSeoMemo();
		Long dsm_idx = data.getDsm_idx();
		
		if(dsm_idx !=null) {
			existData = webDefaultSeoMemoRepositoryCrud.findById(dsm_idx).get();
		}
		existData.setMessages(data.getMessages());
		existData.setUse_yn(data.getUse_yn());
		
		return webDefaultSeoMemoRepositoryCrud.save(existData);
	}
	
	public void deleteWebDefaultSeoMemo(WebDefaultSeoMemo data) {
		webDefaultSeoMemoRepositoryCrud.deleteById(data.getDsm_idx());
	}
	
	public List<WebDefaultDaetMemo> listWebDefaultDaetMemo() {
		return webDefaultDaetMemoRepositoryCrud.findAll();
	}
	public WebDefaultDaetMemo saveOrUpdateWebDefaultDaetMemo(WebDefaultDaetMemo data) {
		
		WebDefaultDaetMemo existData = new WebDefaultDaetMemo();
		Long ddm_idx = data.getDdm_idx();
		
		if(ddm_idx !=null) {
			existData = webDefaultDaetMemoRepositoryCrud.findById(ddm_idx).get();
		} 
		
		existData.setMessages(data.getMessages());
		existData.setUse_yn(data.getUse_yn());
		
		return webDefaultDaetMemoRepositoryCrud.save(existData);
	}
	
	public void deleteWebDefaultDaetMemo(WebDefaultDaetMemo data) {
		webDefaultDaetMemoRepositoryCrud.deleteById(data.getDdm_idx());
	}
	
	
	public List<WebPayProduct> listWebPayProductFirst() {
		return webPayProductRepositoryCrud.findAllFirst();
	}
	public List<WebPayProduct> listWebPayProductExt() {
		return webPayProductRepositoryCrud.findAllExt();
	}
	public WebPayProduct saveOrUpdateWebPayProduct(WebPayProduct data) {
		
		WebPayProduct existData = new WebPayProduct();
		Long pp_idx = data.getPp_idx();
		
		if(pp_idx !=null) {
			existData = webPayProductRepositoryCrud.findById(pp_idx).get();
		}
		
		existData.setProduct_name(data.getProduct_name());
		existData.setProduct_contents(data.getProduct_contents());
		existData.setProduct_type(data.getProduct_type());
		existData.setNeed_point(data.getNeed_point());
		existData.setSale_point(data.getSale_point());
		existData.setId_count(data.getId_count());
		existData.setSeo_count(data.getSeo_count());
		existData.setGong_count(data.getGong_count());
		existData.setDaet_count(data.getDaet_count());
		existData.setService_seo_count(data.getService_seo_count());
		existData.setService_gong_count(data.getService_gong_count());
		existData.setService_daet_count(data.getService_daet_count());
		existData.setOrderby(data.getOrderby());
		existData.setUse_yn(data.getUse_yn());
		
		return webPayProductRepositoryCrud.save(existData);
	}
	
	public void deleteWebPayProduct(WebPayProduct data) {
		webPayProductRepositoryCrud.deleteById(data.getPp_idx());
	}
	
//	public List<WebDepositProduct> listWebDepositProduct() {
//		return webDepositProductRepositoryCrud.findAll();
//	}
//	public WebDepositProduct saveOrUpdateWebDepositProduct(WebDepositProduct data) {
//		
//		WebDepositProduct existData = new WebDepositProduct();
//		Long dp_idx = data.getDp_idx();
//		
//		if(dp_idx !=null) {
//			existData = webDepositProductRepositoryCrud.findById(dp_idx).get();
//		}
//		
//		existData.setProduct_name(data.getProduct_name());
//		existData.setExpected_deposit(data.getExpected_deposit());
//		existData.setCharge(data.getCharge());
//		existData.setOrderby(data.getOrderby());
//		existData.setUse_yn(data.getUse_yn());
//		
//		return webDepositProductRepositoryCrud.save(existData);
//	}
//	
//	public void deleteWebDepositProduct(WebDepositProduct data) {
//		webDepositProductRepositoryCrud.deleteById(data.getDp_idx());
//	}
//	
//	public Integer countWebDepositSchedule() {
//		Map<String, Object> map = new HashMap<String, Object>();
//		return webDataMapper.countWebDepositSchedule(map);
//	}
//	
//	public List<WebDepositSchedule> listWebDepositSchedule(Paging paging) {
//		Map<String, Object> map = new HashMap<String, Object>();
//		map.put("paging", paging);
//		return webDataMapper.listWebDepositSchedule(map);
//	}
	public Integer countWebDepositLog(String from, String to, String member_id, String display_name_match, String unit_match, String point_over, String complete) {
		Map<String, Object> map = new HashMap<String, Object>();
		map.put("from", from);
		map.put("to", to);
		map.put("member_id", member_id);
		map.put("display_name_match", display_name_match);
		map.put("unit_match", unit_match);
		map.put("point_over", point_over);
		map.put("complete", complete);
		return webDataMapper.countWebDepositLog(map);
	}
	
	public List<WebDepositLog> listWebDepositLog(Paging paging, String from, String to, String member_id, String display_name_match, String unit_match, String point_over, String complete) {
		Map<String, Object> map = new HashMap<String, Object>();
		map.put("paging", paging);
		map.put("from", from);
		map.put("to", to);
		map.put("member_id", member_id);
		map.put("display_name_match", display_name_match);
		map.put("unit_match", unit_match);
		map.put("point_over", point_over);
		map.put("complete", complete);
		
		return webDataMapper.listWebDepositLog(map);
	}
	public Integer countWebPayLog(String from, String to, String member_id, String naver_id) {
		Map<String, Object> map = new HashMap<String, Object>();
		map.put("from", from);
		map.put("to", to);
		map.put("member_id", member_id);
		map.put("naver_id", naver_id);
		return webDataMapper.countWebPayLog(map);
	}
	
	public List<WebPayLog> listWebPayLog(Paging paging, String from, String to, String member_id, String naver_id) {
		Map<String, Object> map = new HashMap<String, Object>();
		map.put("paging", paging);
		map.put("from", from);
		map.put("to", to);
		map.put("member_id", member_id);
		map.put("naver_id", naver_id);
		return webDataMapper.listWebPayLog(map);
	}
	
	public void deleteWebNaverInfo(WebNaverInfo data) {
		webNaverInfoRepositoryCrud.delete(data);
	}
	
	
	public Integer countWebRefundRequest(String refund_state, String member_id, String display_name) {
		Map<String, Object> map = new HashMap<String, Object>();
		map.put("refund_state", refund_state);
		map.put("member_id", member_id);
		map.put("display_name", display_name);
		return webDataMapper.countWebRefundRequest(map);
	}
	
	public List<WebRefundRequest> listWebRefundRequest(String refund_state, String member_id, String display_name, Paging paging) {
		Map<String, Object> map = new HashMap<String, Object>();
		map.put("paging", paging);
		
		map.put("refund_state", refund_state);
		map.put("member_id", member_id);
		map.put("display_name", display_name);
		
		return webDataMapper.listWebRefundRequest(map);
	}
	
	public WebRefundRequest getWebRefundRequest(Long rr_idx) {
		return webRefundRequestRepositoryCrud.findById(rr_idx).get(); 
	}
	public WebRefundRequest updateWebRefundRequest(WebRefundRequest data) {
		return webRefundRequestRepositoryCrud.save(data);
	}
	
	public WebRefundRequest cancleWebRefundRequest(Long rr_idx, String note) {
		WebRefundRequest data = webRefundRequestRepositoryCrud.findById(rr_idx).get();
		
		if(data != null) {
			data.setNote(note);
			data.setRefund_state(WebConst.WEBREFUNDREQUEST_STATE_CANCLE);
			webRefundRequestRepositoryCrud.save(data);
		}
		
		return data;
	}
	public WebRefundRequest completeWebRefundRequest(Long rr_idx, String note) {
		WebRefundRequest data = webRefundRequestRepositoryCrud.findById(rr_idx).get();
		
		if(data != null) {
			data.setNote(note);
			data.setRefund_state(WebConst.WEBREFUNDREQUEST_STATE_COMPLETE);
			data.setRefund_complete_date(new Date());
			
			webRefundRequestRepositoryCrud.save(data);
		}
		
		return data;
	}
	public WebRefundRequest modifyWebRefundRequest(Long rr_idx, String note) {
		WebRefundRequest data = webRefundRequestRepositoryCrud.findById(rr_idx).get();
		
		if(data != null) {
			data.setNote(note);
			
			webRefundRequestRepositoryCrud.save(data);
		}
		
		return data;
	}
	
	public Long sumMemberPoints(Long member_no) {
		Map<String, Object> map = new HashMap<String, Object>();
		map.put("member_no", member_no);
		return webDataMapper.sumMemberPoints(map);
	}
	
	public WebPayLog saveWebPayLog(WebPayLog data) {
		return webPayLogRepositoryCrud.save(data);
	}
	
	
	public WebDepositLog getWebDepositLog(Long dl_idx) {
		WebDepositLog data = webDepositLogRepositoryCrud.findById(dl_idx).get();
		return data;
	}
	
	// 입금 내역과 회원을 일치시키기
	// 기존 회원 있을시 불가
	// 회원 없을 시도 불가
	
	
	// 환불이든 포인트든 입금처리내역 넣기
	// 처리금액이 모자라면 내역 넣기 불가
	
	public WebDepositLog matchDepositLog(Long dl_idx, Long member_no, String note) {
		WebDepositLog data = webDepositLogRepositoryCrud.findById(dl_idx).get();
		
		if(data != null) {
			data.setMember_no(member_no);
			data.setNote(note);
			webDepositLogRepositoryCrud.save(data);
		}
		
		return data;
	}
	public WebDepositLog processWebDepositLogDetail(WebDepositLog wdl, WebDepositLogDetail wdld) {
		
		wdld.setProcess_date(new Date());
		
		wdld = webDepositLogDetailRepositoryCrud.save(wdld);
		if(wdld.getProcess_type().equals(WebConst.WEBDEPOSITLOGDETAIL_PROCESS_TYPE_POINT)) {
			
			WebPayLog wpl = new WebPayLog();
			wpl.setMember_no(wdl.getMember_no());
			wpl.setMessages("포인트 충전");
			wpl.setPoints(wdld.getProcess_price());
			wpl.setDld_idx(wdld.getDld_idx());
			wpl = webPayLogRepositoryCrud.save(wpl);
			
			wdld.setPl_idx(wpl.getPl_idx());
			webDepositLogDetailRepositoryCrud.save(wdld);
			
		}
		webDataMapper.updateWebDepositLogState();
//		
//		wdl.setState(WebConst.WEBDEPOSITLOG_STATE_COMPLETE);
//		wdl.setComplete_date(new Date());
//		wdl = webDepositLogRepositoryCrud.save(wdl);
		
		return wdl;
	}
	public WebDepositLog modifyWebDepositLog(Long dl_idx, String note) {
		WebDepositLog data = webDepositLogRepositoryCrud.findById(dl_idx).get();
		
		if(data != null) {
			data.setNote(note);
			
			webDepositLogRepositoryCrud.save(data);
		}
		
		return data;
	}
	public WebDepositLogDetail modifyWebDepositLogDetail(Long dld_idx, String note) {
		WebDepositLogDetail data = webDepositLogDetailRepositoryCrud.findById(dld_idx).get();
		
		if(data != null) {
			data.setNote(note);
			
			webDepositLogDetailRepositoryCrud.save(data);
		}
		
		return data;
	}
	
	public List<WebDepositLogDetail> listWebDepositLogDetail(Long dl_idx) {
		return webDepositLogDetailRepositoryCrud.findAllByDlIdx(dl_idx);
	}
	
	public WebMember getWebMemberByMemberId(String member_id) {
		List<WebMember> list = webMemberRepositoryJpa.findByMemberIds(member_id);
		if(list.size()>0) {
			return list.get(0);
		} else {
			return null;
		}
	}
	
//	public void saveWebDepositLog(String title, String postTime, String text) {
//		// kb
//		//02/28 14:12 746701-**-***922 술좀줄이자 전자금융입금 18 잔액472,013
//		
//		//ibk 
//		//[입금] 10,000원 WMON 116-******-01-015
//		WebDepositLog wdl = new WebDepositLog();
//		wdl.setPost_time(postTime);
//		
//		Long post_time_tmp = Long.parseLong(postTime);
//		Calendar cal = Calendar.getInstance();
//		cal.setTimeInMillis(post_time_tmp);
//		Date post_date = cal.getTime();
//		wdl.setPost_date(post_date);
//		wdl.setTitle(title);
//		wdl.setContents(text);
//		wdl.setState(WebConst.WEBDEPOSITLOG_STATE_INIT);
//		
//		text = text.trim();
//		
//		String[] tmps = text.split(" ");
//		String tmp3 = tmps[2];
//		String tmp5 = tmps[1];
//		tmp5 = tmp5.replaceAll(",", "");
//		tmp5 = tmp5.replaceAll("원", "");
//		
//		String depositor_name = tmp3;
//		Long deposit_price = Long.parseLong(tmp5);
//		wdl.setDepositor_name(depositor_name);
//		wdl.setDeposit_price(deposit_price);
//		
//		//depositor_name = depositor_name.toUpperCase();
//		
//		Long na = deposit_price % 1000;
//		
//		//depositor_name 으로 회원찾기
//		//List<WebMember> list = webMemberRepositoryJpa.findByDisplayNames(depositor_name);
//		
//		Map<String, Object> map = new HashMap<String, Object>();
//		map.put("display_name", depositor_name);
//		WebMember webMember = webDataMapper.getWebMemberByDisplayName(map);
//		
//		if(webMember != null && na == 0) {
//			Long member_no = webMember.getMember_no();
//			wdl.setMember_no(member_no);
//			
//			Long points = webMember.getPoints();
//			if( (points+deposit_price) > 2000000) {
//				
//			} else {
//				
//			}
//			
//			
////			wdl.setState(WebConst.WEBDEPOSITLOG_STATE_NONE_SCHEDULE);
//			
////			wdl = webDepositLogRepositoryCrud.save(wdl);
//			
//			
//			WebPayLog wpl = new WebPayLog();
//			wpl.setMember_no(member_no);
//			wpl.setMessages("포인트 충전");
//			wpl.setPoints(deposit_price);
//			wpl.setDl_idx(wdl.getDl_idx());
//			wpl = webPayLogRepositoryCrud.save(wpl);
//			
//			wdl.setPl_idx(wpl.getPl_idx());
//			wdl.setState(WebConst.WEBDEPOSITLOG_STATE_COMPLETE);
//			webDepositLogRepositoryCrud.save(wdl);
//			
//			
//			
//		} else {
//			//wdl.setState(WebConst.WEBDEPOSITLOG_STATE_MISMATCH);
//			
//			wdl = webDepositLogRepositoryCrud.save(wdl);
//		}
//		
//	}
	public void saveWebDepositLog2(String title, String postTime, String depositor_name, Long deposit_price) {
		// kb
		//02/28 14:12 746701-**-***922 술좀줄이자 전자금융입금 18 잔액472,013
		
		//ibk 
		//[입금] 10,000원 WMON 116-******-01-015
		WebDepositLog wdl = new WebDepositLog();
		wdl.setPost_time(postTime);
		
		Long post_time_tmp = Long.parseLong(postTime);
		Calendar cal = Calendar.getInstance();
		cal.setTimeInMillis(post_time_tmp);
		Date post_date = cal.getTime();
		wdl.setPost_date(post_date);
		wdl.setTitle(title);
		//wdl.setState(WebConst.WEBDEPOSITLOG_STATE_INIT);
		
		wdl.setDepositor_name(depositor_name);
		wdl.setDeposit_price(deposit_price);
		
		//depositor_name = depositor_name.toUpperCase();
		
		Long na = deposit_price % 1000;
		
		//depositor_name 으로 회원찾기
		//List<WebMember> list = webMemberRepositoryJpa.findByDisplayNames(depositor_name);
		
		Map<String, Object> map = new HashMap<String, Object>();
		map.put("display_name", depositor_name);
		WebMember webMember = webDataMapper.getWebMemberByDisplayName(map);
		
		wdl.setUnit_state(WebConst.WEBDEPOSITLOG_STATE_UNIT_MATCH);		
		if(na>0) {
			wdl.setUnit_state(WebConst.WEBDEPOSITLOG_STATE_UNIT_MISMATCH);
		}
		
		if(webMember != null) {
			Long member_no = webMember.getMember_no();
			wdl.setMember_no(member_no);
			
			Long points = webMember.getPoints();
			if( (points+deposit_price) > 2000000) {
				wdl.setMax_point_state(WebConst.WEBDEPOSITLOG_STATE_MAX_POINT_OVER);
			} else {
				wdl.setMax_point_state(WebConst.WEBDEPOSITLOG_STATE_MAX_POINT_NOT_OVER);
			}
			
			wdl = webDepositLogRepositoryCrud.save(wdl);
			
			if(wdl.getUnit_state().equals(WebConst.WEBDEPOSITLOG_STATE_UNIT_MATCH) && wdl.getMax_point_state().equals(WebConst.WEBDEPOSITLOG_STATE_MAX_POINT_NOT_OVER)) {
				System.out.println(wdl.getDl_idx());
				WebDepositLogDetail wdld = new WebDepositLogDetail();
				wdld.setProcess_price(deposit_price);
				wdld.setCommission((long) 0);
				wdld.setProcess_type(WebConst.WEBDEPOSITLOGDETAIL_PROCESS_TYPE_POINT);
				wdld.setProcess_date(new Date());
				wdld.setDl_idx(wdl.getDl_idx());
				
				wdld = webDepositLogDetailRepositoryCrud.save(wdld);
				
				WebPayLog wpl = new WebPayLog();
				wpl.setMember_no(member_no);
				wpl.setMessages("포인트 충전");
				wpl.setPoints(deposit_price);
				wpl.setDld_idx(wdld.getDld_idx());
				wpl = webPayLogRepositoryCrud.save(wpl);
				
				wdld.setPl_idx(wpl.getPl_idx());
				webDepositLogDetailRepositoryCrud.save(wdld);
				
				wdl.setState(WebConst.WEBDEPOSITLOG_STATE_COMPLETE);
				wdl.setComplete_date(new Date());
				wdl = webDepositLogRepositoryCrud.save(wdl);
			}
			
		} else {
			//wdl.setState(WebConst.WEBDEPOSITLOG_STATE_MISMATCH);
			
			wdl = webDepositLogRepositoryCrud.save(wdl);
		}
		
		androidPushNotificationsService.send("입금알림",depositor_name+" 님이 "+deposit_price+"원 입금하셨습니다");

       
		
	}
	
	public Integer countWebJobLog(String member_id, String display_name, String naver_id, String from, String to, String messages) {
		Map<String, Object> map = new HashMap<String, Object>();
		map.put("member_id", member_id);
		map.put("display_name", display_name);
		map.put("naver_id", naver_id);
		map.put("from", from);
		map.put("to", to);
		map.put("messages", messages);
		return webDataMapper.countWebJobLog(map);
	}
	
	public List<WebJobLog> listWebJobLog(Paging paging, String member_id, String display_name, String naver_id, String from, String to, String messages) {
		Map<String, Object> map = new HashMap<String, Object>();
		map.put("paging", paging);
		map.put("member_id", member_id);
		map.put("display_name", display_name);
		map.put("naver_id", naver_id);
		map.put("from", from);
		map.put("to", to);
		map.put("messages", messages);
		return webDataMapper.listWebJobLog(map);
	}
	public Integer countKeywordSearchResult(String keyword) {
		Map<String, Object> map = new HashMap<String, Object>();
		map.put("keyword", keyword);
		return jobDataMapper.countKeywordSearchResult(map);
	}
	
	public List<KeywordSearchResult> listKeywordSearchResult(Paging paging, String keyword) {
		Map<String, Object> map = new HashMap<String, Object>();
		map.put("paging", paging);
		map.put("keyword", keyword);
		return jobDataMapper.listKeywordSearchResult(map);
	}
	
	public WebNaverInfo initWebNaverInfoNaverId(WebNaverInfo data) {
		
		Map<String, Object> map = new HashMap<String, Object>();
		map.put("ni_idx", data.getNi_idx());
		webDataMapper.deleteNaverNbGroups(map);
		webDataMapper.deleteNaverNbs(map);
		
		
		data.setAuthing(false);
		data.setComplete_state(WebConst.WEBNAVERINFO_COMPLETE_STATE_STATE_FAIL);
		data.setComplete_date(null);
		data.setLast_update(null);
		data.setLogin_confirm_state(WebConst.WEBNAVERINFO_LOGIN_CONFIRM_STATE_STATE_FAIL);
		data = webNaverInfoRepositoryCrud.save(data);
		
		return data;
		
	}
	
	public void saveToken(String tk) {
		MemberToken mt = new MemberToken();
		mt.setToken(tk);
		memberTokenRepositoryCrud.save(mt);
	}
	public void sendPush(String title, String contents) throws UnsupportedEncodingException {
//		System.out.println(title);
//		System.out.println(contents);
//		title = URLDecoder.decode(title, "UTF-8");
//		contents = URLDecoder.decode(contents, "UTF-8");
//		System.out.println(title);
//		System.out.println(contents);
		androidPushNotificationsService.send(title,contents);
	}
	
	
	
	public WebNaverInfo findWebNaverInfoByNiIdx(Long ni_idx) {
		Map<String, Object> map = new HashMap<String, Object>();
		map.put("ni_idx", ni_idx);
		WebNaverInfo data = webDataMapper.selectWebNaverInfo(map);
		
		List<WebNaverNbGroup> webNaverNbGroups = webDataMapper.listWebNaverNbGroup(map);
		List<WebNaverKeyword> webNaverKeywords = webDataMapper.listWebNaverKeyword(map);
		
		data.setWebNaverNbGroups(webNaverNbGroups);
		data.setWebNaverKeywords(webNaverKeywords);
		
		return data;
	}
	
	public List<WebSeoMemo> findWebSeoMemoByMemberNo(Long member_no) {
		return webSeoMemoRepositoryCrud.findByMemberNo(member_no);
	}
	
	public List<WebDaetMemo> findWebDaetMemoByMemberNo(Long member_no) {
		return webDaetMemoRepositoryCrud.findByMemberNo(member_no);
	}
	
	@Transactional(value = "webTransactionManager")
	public void saveWebNaverInfo(WebNaverInfo data) {
		webDataMapper.updateWebNaverInfo(data);
	}

	@Transactional(value = "webTransactionManager")
	public void saveWebNaverInfo(WebNaverInfo data, String[] keyword_names, String[] prioritys, String[] group_nos) {
		webDataMapper.updateWebNaverInfo(data);

		List<WebNaverKeyword> pre_keywords = data.getWebNaverKeywords();
		
		List<WebNaverKeyword> new_keywords = new ArrayList<WebNaverKeyword>();
		
		if (keyword_names != null) {
			int size = keyword_names.length;
			
			
			for (int i = 0; i < size; i++) {
				String keyword_name = keyword_names[i];
				String priority = prioritys[i];
				String group_no = group_nos[i];
				
				//keyword 로 기검색 된 내용이 있을 경우 complete
				String state = "RESCAN";

				for (WebNaverKeyword webNaverKeyword : pre_keywords) {
					//기존꺼 일치하면 state는 기존꺼로
					if(webNaverKeyword==null) continue;
					if(webNaverKeyword.getKeyword_name()==null) continue;
					if(webNaverKeyword.getKeyword_name().equals(keyword_name)) {
						state = webNaverKeyword.getState();
					}
				}
				
				WebNaverKeyword wnk = new WebNaverKeyword();
				wnk.setKeyword_name(keyword_name);
				wnk.setPriority(Integer.parseInt(priority));
				wnk.setGroup_no(group_no);
				wnk.setState(state);

				wnk.setNi_idx(data.getNi_idx());

				new_keywords.add(wnk);
				
			}
		}
		Map<String, Object> map = new HashMap<String, Object>();
		map.put("ni_idx", data.getNi_idx());
		webDataMapper.deleteWebNaverKeywordByNiIdx(map);
		
		if(new_keywords.size()>0) webNaverKeywordRepositoryCrud.saveAll(new_keywords);

	}
	
	public Map<String, OnlyObjectSeoStat> seo_stat(Long ni_idx, String yyyyMM) {
		
		Map<String, OnlyObjectSeoStat> result = new TreeMap<String, OnlyObjectSeoStat>();
		
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
		
		String day = yyyyMM+"-01";
		
		String start_day = day;
		
		Calendar cal = Calendar.getInstance();
		try {
			cal.setTime(sdf.parse(start_day));
		} catch (ParseException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		int last_day = cal.getActualMaximum(Calendar.DAY_OF_MONTH);
		
		for(int i=1; i<=last_day; i++) {
			String tmp_day = String.valueOf(i);
			if(i<10) tmp_day = "0"+tmp_day;
			String tmp = yyyyMM+"-"+tmp_day;
			result.put(tmp, new OnlyObjectSeoStat());
		}
		
		
		Map<String, Object> map = new HashMap<String, Object>();
		map.put("ni_idx", ni_idx);
		map.put("day", day);
		
		
		
		List<Map<String, Object>> stat1 = webDataMapper.seo_stat1(map);
		List<Map<String, Object>> stat2 = webDataMapper.seo_stat2(map);
		List<Map<String, Object>> stat3 = webDataMapper.seo_stat3(map);
		
		for (Map<String, Object> map2 : stat1) {
			String _day = (String)map2.get("day");
			Integer cnt = ((Long)map2.get("cnt")).intValue();
			result.get(_day).setRequest_count(cnt);
		}
		for (Map<String, Object> map2 : stat2) {
			String _day = (String)map2.get("day");
			Integer cnt = ((Long)map2.get("cnt")).intValue();
			result.get(_day).setDay_success_count(cnt);
		}
		for (Map<String, Object> map2 : stat3) {
			String _day = (String)map2.get("day");
			Integer cnt = ((Long)map2.get("cnt")).intValue();
			result.get(_day).setSeo_day_success_count(cnt);
		}
		
		return result;
	}

}
