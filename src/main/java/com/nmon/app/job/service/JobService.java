package com.nmon.app.job.service;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.PostConstruct;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nmon.app.job.entity.JobLog;
import com.nmon.app.job.entity.JobPc;
import com.nmon.app.job.entity.KeywordSearchResult;
import com.nmon.app.job.entity.PcStateStd;
import com.nmon.app.job.entity.RJob;
import com.nmon.app.job.mapper.JobDataMapper;
import com.nmon.app.job.repository.JobLogRepositoryCrud;
import com.nmon.app.job.repository.JobPcRepositoryCrud;
import com.nmon.app.job.repository.PcStateStdRepositoryCrud;
import com.nmon.app.job.repository.RJobRepositoryCrud;
import com.nmon.app.util.JobConst;
import com.nmon.app.web.entity.WebJobLog;
import com.nmon.app.web.entity.WebNaverInfo;
import com.nmon.app.web.mapper.WebDataMapper;
import com.nmon.app.web.repository.WebJobLogRepositoryCrud;
import com.nmon.app.web.repository.WebMemberRepositoryJpa;
import com.nmon.app.web.repository.WebMemberRepositoryPage;
import com.nmon.app.web.repository.WebNaverInfoRepositoryCrud;

@Service
public class JobService {
	
	@Autowired
	private WebMemberRepositoryJpa webMemberRepositoryJpa;
	
	@Autowired
	private WebMemberRepositoryPage webMemberRepositoryPage;
	
	@Autowired
	private WebNaverInfoRepositoryCrud webNaverInfoRepositoryCrud;
	
	@Autowired
	private JobPcRepositoryCrud jobPcRepositoryCrud;
	
	@Autowired
	private RJobRepositoryCrud rJobRepositoryCrud;
	
	@Autowired
	private JobLogRepositoryCrud JobLogRepositoryCrud;
	
	@Autowired
	private PcStateStdRepositoryCrud pcStateStdRepositoryCrud;
	
	@Autowired
	private JobLogRepositoryCrud jobLogRepositoryCrud;
	
	@Autowired
	private WebJobLogRepositoryCrud webJobLogRepositoryCrud;
	
	@Autowired
	private WebDataMapper webDataMapper;
	
	@Autowired
	private JobDataMapper jobDataMapper;
	
	@PostConstruct
	public void init() {
		Long cnt = pcStateStdRepositoryCrud.count();
		if(cnt ==0) {
			SimpleDateFormat sdf = new SimpleDateFormat("HH:mm:ss");
			Calendar cal = Calendar.getInstance();
			cal.set(Calendar.HOUR, 0);
			cal.set(Calendar.MINUTE, 0);
			cal.set(Calendar.SECOND, 0);
			
			int one_day_minutes = 60*24;
			for(int i=0; i<one_day_minutes; i++) {
				cal.set(Calendar.HOUR, 0);
				cal.set(Calendar.MINUTE, 0);
				cal.set(Calendar.SECOND, 0);
				
				cal.add(Calendar.MINUTE, i);
				String start_std_hhmmss = sdf.format(cal.getTime());
				
				cal.set(Calendar.SECOND, 59);
				String end_std_hhmmss = sdf.format(cal.getTime());
				
				PcStateStd pss = new PcStateStd();
				pss.setStart_std_hhmmss(start_std_hhmmss);
				pss.setEnd_std_hhmmss(end_std_hhmmss);
				
				pcStateStdRepositoryCrud.save(pss);
			}
			
		}
	}
	
	public void resetJob() {
		jobDataMapper.resetJob();
	}
	
	/**
	 * 1. 로그인 요청을 가져옴
	 * 2. 작업할당량이 남아있는 pc를 가져옴
	 * 3. 해당 요청에 대한 작업이 진행중인지 확인
	 * 4. 진행중인 것이 없을때 작업할당
	 */
	public void assignLoginJob() {
		Map<String, Object> jobMap = new HashMap<String, Object>();
		
		List<WebNaverInfo> list = webDataMapper.findLoginJob();
		List<JobPc> pcs = jobDataMapper.findRemainJobPc();
		
		for (WebNaverInfo webNaverInfo : list) {
			jobMap.clear();
			jobMap.put("ni_idx", webNaverInfo.getNi_idx());
			Integer count = jobDataMapper.countExeRJob(jobMap);
			if(count>0) continue; // 이전에 신청한 작업 내역이 존재
			
			Long pc_no = webNaverInfo.getPc_no();
			
			for (JobPc pc : pcs) {
				
				if(pc_no != null) {
					if(pc.getPc_no() != pc_no) continue;
				}
				
				Integer remain_count = pc.getRemain_count();
				if(remain_count>0) {
					RJob job = new RJob();
					job.setJob_contents("NL");
					job.setJb_date(new Date());
					job.setJob_state(JobConst.RJOB_JOB_STATE_REQUEST);
					job.setPc_no(pc.getPc_no());
					job.setNi_idx(webNaverInfo.getNi_idx());
					job.setJob_type("NAVER_AUTO");
					
					job = rJobRepositoryCrud.save(job);
					this.saveJobLog(webNaverInfo.getNi_idx(), job.getJob_idx(), webNaverInfo.getNaver_id()+" 아이디 확인(로그인시도)1", JobConst.JOBLOG_JOB_TYPE_NAVER_LOGIN_REQUEST);
										
					webNaverInfo.setAuth_request("NO");
					webDataMapper.updateWebNaverInfo(webNaverInfo);
					//webNaverInfoRepositoryCrud.save(webNaverInfo);
					
					pc.setRemain_count(remain_count-1);
					break;
				}
				
			}
		}
		
		
	}
	
	/**
	 * 1. 남아 있는 작업을 가져옴
	 * 2. 작업할당량이 남아있는 pc를 가져옴
	 * 3. 해당 ni_idx 에 대한 작업이 진행중인지 확인
	 * 4. 서이추, 공감, 댓글 
	 *    권한 YES, onoff ON, max_count-use_count >0 
	 */
	public void assignOtherJob() {
		Date now = new Date();
		Map<String, Object> jobMap = new HashMap<String, Object>();
		
		List<WebNaverInfo> list = webDataMapper.findOtherJob();
		List<JobPc> pcs = jobDataMapper.findRemainJobPc();
		
		for (WebNaverInfo webNaverInfo : list) {
			Long ni_idx = webNaverInfo.getNi_idx();
			jobMap.clear();
			jobMap.put("ni_idx", ni_idx);
			Integer count = jobDataMapper.countExeRJob(jobMap);
			if(count>0) continue; // 이전에 신청한 작업 내역이 존재
			
			Long pc_no = webNaverInfo.getPc_no();
			
			for (JobPc pc : pcs) {
				
				if(pc_no != null) {
					if(pc.getPc_no() != pc_no) continue;
				}
			
				Integer remain_count = pc.getRemain_count();
				if(remain_count>0) {
					List<String> jobs = new ArrayList<String>();
					
					RJob job = new RJob();
					Date auth_date_seo = webNaverInfo.getAuth_date_seo();
					Date auth_date_gong = webNaverInfo.getAuth_date_gong();
					Date auth_date_daet = webNaverInfo.getAuth_date_daet();
					
					if(auth_date_seo.after(now)) {
						jobs.add("NS");
					}
					if(auth_date_gong.after(now)) {
						jobs.add("NG");
					}
					if(auth_date_daet.after(now)) {
						jobs.add("ND");
					}
					String job_contents = String.join(",", jobs);
					
					job.setJob_contents(job_contents);
					job.setJb_date(new Date());
					job.setJob_state(JobConst.RJOB_JOB_STATE_REQUEST);
					job.setPc_no(pc.getPc_no());
					job.setNi_idx(ni_idx);
					job.setJob_type("NAVER_AUTO");
					job = rJobRepositoryCrud.save(job);
					
					this.saveJobLog(ni_idx, job.getJob_idx(), webNaverInfo.getNaver_id()+" 네이버 작업 요청1", JobConst.JOBLOG_JOB_TYPE_NAVER);
					
					pc.setRemain_count(remain_count-1);
					break;
				}
			}
		}
	}
	
	/**
	 * web 쪽에서 RESCAN 인거 가져와서 데이터 돌림
	 * RESCAN 인데 이미 검색 결과가 있는 경우 RESCAN 에서 재변경
	 * job 쪽에서 KeywordSearchResult last_start 가 23시간 이후 인거 돌림 
	 */
	
	public void assignOtherJobKeyword() {
		
		//System.out.println("assignOtherJobKeyword 키워드 작업시작");
		List<JobPc> pcs = jobDataMapper.findRemainJobPcKeyword();
		if(pcs.size()>0) {
			
			Map<String, Object> jobMap = new HashMap<String, Object>();
			List<String> web_keyword_list = webDataMapper.findOtherJobKeyword();
			List<KeywordSearchResult> job_keyword_list = jobDataMapper.findKeywordSearchResultUpdateTarget();
			
			for (String keyword : web_keyword_list) {
				jobMap.clear();
				jobMap.put("keyword", keyword);
				
				Integer count = jobDataMapper.countExeRJobKeyword(jobMap);
				if(count>0) continue; // 이전에 신청한 작업 내역이 존재
				
				KeywordSearchResult keywordSearchResult = jobDataMapper.findKeywordSearchResult(jobMap);
				if(keywordSearchResult!=null) {
					webDataMapper.updateKeywordAlready(jobMap);
					continue; //기존 검색된 내역 있음
				}
				
				for (JobPc pc : pcs) {
					
					Integer remain_count = pc.getRemain_count();
					if(remain_count>0) {
						RJob job = new RJob();
						job.setJob_contents("NK");
						job.setJb_date(new Date());
						job.setJob_state(JobConst.RJOB_JOB_STATE_REQUEST);
						job.setPc_no(pc.getPc_no());
						job.setJob_type("NAVER_KEYWORD");
						job.setKeyword(keyword);
						job = rJobRepositoryCrud.save(job);
						
						this.saveJobLog(null, job.getJob_idx(), keyword+" 키워드 검색 요청 web1", JobConst.JOBLOG_JOB_TYPE_NAVER_KEYWORD);
						
						pc.setRemain_count(remain_count-1);
						
						webDataMapper.updateKeywordJobRequest(jobMap);
					} else {
						break;
					}
				}
			}
			for (KeywordSearchResult keywordSearchResult : job_keyword_list) {
				String keyword = keywordSearchResult.getKeyword_name();
				
				jobMap.clear();
				jobMap.put("keyword", keyword);
				Integer count = jobDataMapper.countExeRJobKeyword(jobMap);
				if(count>0) continue; // 이전에 신청한 작업 내역이 존재
				
				for (JobPc pc : pcs) {
					Integer remain_count = pc.getRemain_count();
					if(remain_count>0) {
						RJob job = new RJob();
						job.setJob_contents("NK");
						job.setJb_date(new Date());
						job.setJob_state(JobConst.RJOB_JOB_STATE_REQUEST);
						job.setPc_no(pc.getPc_no());
						job.setJob_type("NAVER_KEYWORD");
						job.setKeyword(keyword);
						job = rJobRepositoryCrud.save(job);
						this.saveJobLog(null, job.getJob_idx(), keyword+" 키워드 검색 요청 job1", JobConst.JOBLOG_JOB_TYPE_NAVER_KEYWORD);
						pc.setRemain_count(remain_count-1);
					} else {
						break;
					}
				}
			}
		}
	}
	
	//@Async("naverCheckExecutor")
	public List<Map<String, Object>> getPcState(Long pc_no, String day) {
		Map<String, Object> map = new HashMap<String, Object>();
		
		map.put("pc_no", pc_no);
		map.put("day", day);
		
		return jobDataMapper.getPcState(map);
	}

//	public void updateWebDepositScheduleState() {
//		webDataMapper.updateWebDepositScheduleState();
//	}
	public void updateWebRefundRequestState() {
		webDataMapper.updateWebRefundRequestState();
	}
	
	public void saveJobLog(Long ni_idx, Long job_idx, String messages, String job_type, String err_messages) {
		{
			JobLog data = new JobLog();
			data.setJob_idx(job_idx);
			data.setMessages(messages);
			data.setJob_type(job_type);
			jobLogRepositoryCrud.save(data);
		}
		
		{
			if(ni_idx != null) {
				WebJobLog data = new WebJobLog();
				data.setNi_idx(ni_idx);
				data.setJob_idx(job_idx);
				data.setMessages(messages);
				data.setJob_type(job_type);
				data.setErr_messages(err_messages);
				webJobLogRepositoryCrud.save(data);
			}
		}
		
	}
	
	public void saveJobLog(Long ni_idx, Long job_idx, String messages, String job_type) {
		this.saveJobLog(ni_idx, job_idx, messages, job_type, null);
	}
	
	public void findTurnOffPcs() {
		List<JobPc> pcs = jobDataMapper.findTurnOffJobPc();
		System.out.println(pcs.size());
		if(pcs.size()>0) {
			StringBuffer sb = new StringBuffer();
			for (JobPc jobPc : pcs) {
				Boolean use_yn = jobPc.getUse_yn();
				Boolean keyword_use_yn = jobPc.getKeyword_use_yn();
				
				String pc_type = "";
				
				if(use_yn) pc_type += "작업 ";
				if(keyword_use_yn) pc_type += " 키워드";
				
				sb.append(jobPc.getPc_name()+"("+pc_type+") ");
			}
			
			String contents = sb.toString()+" PC들 멈춤";
			
			try {
				contents = URLEncoder.encode(contents, "UTF-8");
				URL url = new URL("http://15960.nmon.kr/send_push?callk=asjkdflkj234789uioskjdolfasdf&tt=작업피시알림&ct="+contents); 
				HttpURLConnection con = (HttpURLConnection) url.openConnection(); 
				con.setRequestMethod("GET"); 
				// optional default is GET 
				con.setRequestProperty("User-Agent", "Mozilla/5.0"); 
				// add request header 
				int responseCode = con.getResponseCode(); 
				BufferedReader in = new BufferedReader(new InputStreamReader(con.getInputStream())); 
				String inputLine; 
				StringBuffer response = new StringBuffer(); 
				while ((inputLine = in.readLine()) != null) { 
					response.append(inputLine); 
				} 
				in.close();
			} catch (Exception e) {
				e.printStackTrace();
			}
			
		}
	}
	
	public void resetJobResult() {
		jobDataMapper.resetJobResult();
	}
}
