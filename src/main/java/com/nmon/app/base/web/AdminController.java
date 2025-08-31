package com.nmon.app.base.web;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Consumer;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.core.env.Environment;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.method.annotation.RequestMappingHandlerMapping;

import com.google.gson.Gson;
import com.nmon.app.base.entity.Member;
import com.nmon.app.base.entity.SecurityMember;
import com.nmon.app.job.entity.JobPc;
import com.nmon.app.job.entity.KeywordSearchResult;
import com.nmon.app.job.entity.MemberToken;
import com.nmon.app.job.entity.PcState;
import com.nmon.app.job.entity.RJob;
import com.nmon.app.job.entity.SeoResultDetail;
import com.nmon.app.job.service.JobService;
import com.nmon.app.util.Paging;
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
import com.nmon.app.web.entity.WebPayLog;
import com.nmon.app.web.entity.WebPayProduct;
import com.nmon.app.web.entity.WebRefundRequest;
import com.nmon.app.web.entity.WebSeoMemo;
import com.nmon.app.web.service.WebService;


@Controller
@RequestMapping("/admin")
public class AdminController {
	
	private final String PREFIX = "admin";
	
	@Autowired
	private WebService webService;
	
	@Autowired
	private JobService jobService;
	
	@Autowired
	Environment environment;
	
	 @Autowired
	 private ApplicationContext ac;
	 @Autowired
     private RequestMappingHandlerMapping handlerMapping;
	
	 
	 
	@GetMapping("/main")
	public String main(@AuthenticationPrincipal Member member) {
//			memberService.init();
		SeoResultDetail srd = new SeoResultDetail();
		return PREFIX+"/main";
	}
	 
	@GetMapping("/member/list")
	public String list(Model model) {
		
		return "redirect:/admin/member/list/1";
	}
	
	@GetMapping("/member/list/{page}")
	public String list(Model model, HttpServletRequest request, @PathVariable Integer page,
			@RequestParam(defaultValue = "") String member_id, @RequestParam(defaultValue = "") String email
			) {
		Integer blockList = Integer.parseInt(environment.getProperty("pagination.blockList"));
		Integer blockPage = Integer.parseInt(environment.getProperty("pagination.blockPage"));
		
		
		Integer numberOfRecords = webService.count(member_id, email);
		Integer enable_cnt = webService.memberCountEnable();
		Integer disable_cnt = webService.memberCountDisable();
		
		Paging paging = new Paging(page, 6, 5, numberOfRecords);
		
		List<WebMember> list = webService.list(member_id, email);
		
		model.addAttribute("list",list);
		model.addAttribute("paging",paging);
		model.addAttribute("enable_cnt",enable_cnt);
		model.addAttribute("disable_cnt",disable_cnt);
		
		Long total_remain_points = webService.getTotalRemainPoints(member_id, email);
		model.addAttribute("total_remain_points",total_remain_points);
		
		//파라미터 세팅해보기
		String params = "";
		Map<String, String[]> paramMap = request.getParameterMap();
		Set<String> _keys = paramMap.keySet();
		Iterator<String> keys = _keys.iterator();
		while(keys.hasNext()) {
			String key = keys.next();
			String[] values = paramMap.get(key);
			for (String value : values) {
				params += "&"+key+"="+value;
			}
		}
		
		model.addAttribute("params",params);
		
		return PREFIX+"/member/list";
	}
	@GetMapping("/member/manage/{member_no}")
	public String manage(Model model, HttpServletRequest request, @PathVariable Long member_no) {
		
		WebMember data = webService.get(member_no);
		model.addAttribute("webMember", data);
		
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
		
		Calendar cal = Calendar.getInstance();
		Date now = new Date();
		cal.setTime(now);
		
		cal.add(Calendar.DAY_OF_YEAR, 30);
		cal.set(Calendar.HOUR_OF_DAY,23);
		cal.set(Calendar.MINUTE,59);
		cal.set(Calendar.SECOND,59);
		
		Date auth_date = cal.getTime();
		
		model.addAttribute("now", sdf.format(now));
		model.addAttribute("auth_date", sdf.format(auth_date));
		
		
		return PREFIX+"/member/manage";
	}
	@PostMapping("/member/manage/naver_add")
	public String naver_add(Model model, HttpServletRequest request, WebNaverInfo webNaverInfo) {
		webService.addUpdateWebNaverInfo(webNaverInfo);
		
		return "redirect:/admin/member/manage/"+webNaverInfo.getMember_no();
	}
	@PostMapping("/member/manage/naver_update")
	public String naver_update(Model model, HttpServletRequest request, WebNaverInfo data, @RequestParam(defaultValue = "") String naver_login_init) {
		
		WebNaverInfo existData = webService.getWebNaverInfo(data.getNi_idx());
		if(existData!=null) {
			
			existData.setKeyword_count(data.getKeyword_count());
			existData.setSeo_max_count(data.getSeo_max_count());
			existData.setGong_max_count(data.getGong_max_count());
			existData.setDaet_max_count(data.getDaet_max_count());
			existData.setJob_reserv_time(data.getJob_reserv_time());
			existData.setStart_date_seo(data.getStart_date_seo());
			existData.setAuth_date_seo(data.getAuth_date_seo());
			existData.setStart_date_gong(data.getStart_date_gong());
			existData.setAuth_date_gong(data.getAuth_date_gong());
			existData.setStart_date_daet(data.getStart_date_daet());
			existData.setAuth_date_daet(data.getAuth_date_daet());
			existData.setSeo_messages(data.getSeo_messages());
			existData.setDaet_messages(data.getDaet_messages());
			existData.setNaver_id(data.getNaver_id());
			existData.setNaver_pwd(data.getNaver_pwd());
			existData.setStart_enable(data.getStart_enable());
			
			existData.setSeo_memo_random(data.getSeo_memo_random());
			existData.setDaet_memo_random(data.getDaet_memo_random());
			existData.setExecute_option(data.getExecute_option());
			existData.setClear_seo_day(data.getClear_seo_day());
			
			String group_excess_create_check = data.getGroup_excess_create_check();
			if(group_excess_create_check!=null && "yes".equals(group_excess_create_check)) {
				existData.setGroup_excess_create_yn(true);
			} else {
				existData.setGroup_excess_create_yn(false);
			}
			
			
			webService.addUpdateWebNaverInfo(existData);
		}
		
		
		return "redirect:/admin/member/manage/"+data.getMember_no();
	}
	
	@GetMapping("/member/manage/naver_delete")
	public String naver_delete(Model model, HttpServletRequest request, Long ni_idx) {
		
		WebNaverInfo data = webService.getWebNaverInfo(ni_idx);
		Long member_no = data.getMember_no();
		
		boolean id_fixed = data.getId_fixed();
		if(id_fixed) {
			model.addAttribute("msg","아이디고정(인증된것)이라 삭제가 안됩니다");
			model.addAttribute("url","/admin/member/manage/"+member_no);
			return "inc/alert";
		}
		
		
		webService.deleteWebNaverInfo(data);
		
		model.addAttribute("msg","삭제되었습니다");
		model.addAttribute("url","/admin/member/manage/"+member_no);
		return "inc/alert";
	}
	@GetMapping("/member/manage/naver_id_init")
	public String naver_id_init(Model model, HttpServletRequest request, Long ni_idx) {
		
		WebNaverInfo data = webService.getWebNaverInfo(ni_idx);
		
		if(data==null) {
			model.addAttribute("msg","없어요");
			model.addAttribute("url","/admin/member/list");
			return "inc/alert";
		}
		
		Long member_no = data.getMember_no();
		
		webService.initWebNaverInfoNaverId(data);
		
		model.addAttribute("msg","초기화 되었습니다");
		model.addAttribute("url","/admin/member/manage/"+member_no);
		return "inc/alert";
	}
	
	@GetMapping("/member/manage/auth_request/{member_no}/{ni_idx}")
	public String auth_request(Model model, @PathVariable Long member_no, @PathVariable Long ni_idx) {
		webService.authRequest(ni_idx);
		return "redirect:/admin/member/manage/"+member_no;
	}
	@GetMapping("/member/manage/cancle_auth_request/{member_no}/{ni_idx}")
	public String cancle_auth_request(Model model, @PathVariable Long member_no, @PathVariable Long ni_idx) {
		webService.cancleRequest(ni_idx);
		return "redirect:/admin/member/manage/"+member_no;
	}
	
	@GetMapping("/member/detail/{ni_idx}")
	public String detail(Model model, HttpServletRequest request, @PathVariable Long ni_idx) {
		
		WebNaverInfo data = webService.findWebNaverInfoByNiIdx(ni_idx);
		
		Long member_no = data.getMember_no();
		
		List<WebSeoMemo> sm_list = webService.findWebSeoMemoByMemberNo(member_no);
		List<WebDaetMemo> dm_list = webService.findWebDaetMemoByMemberNo(member_no);
		
		model.addAttribute("sm_list",sm_list);
		model.addAttribute("dm_list",dm_list);
		model.addAttribute("data",data);
		
		
		return PREFIX+"/member/detail";
	}
	@GetMapping("/member/seo_stat/{ni_idx}")
	public String seo_stat(Model model, HttpServletRequest request, @PathVariable Long ni_idx) {
		
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM");
		
		String yyyyMM = sdf.format(new Date());
		
		return "redirect:/admin/member/seo_stat/"+ni_idx+"/"+yyyyMM;
	}
	@GetMapping("/member/seo_stat/{ni_idx}/{yyyyMM}")
	public String seo_stat2(Model model, HttpServletRequest request, @PathVariable Long ni_idx, @PathVariable String yyyyMM) {
		
		
		
		
		Map<String, OnlyObjectSeoStat> r = webService.seo_stat(ni_idx, yyyyMM);
		
		/*
		r.forEach((key,data)->{
			
		});
		*/
		Gson gson = new Gson();
		model.addAttribute("data",gson.toJson(r));
		model.addAttribute("ni_idx",ni_idx);
		model.addAttribute("yyyyMM",yyyyMM);
		
		// 이전달 이후달 구하기
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM");
		
		String current_yyyyMM = sdf.format(new Date());
		
		try {
			Calendar cal = Calendar.getInstance();
			
			Date date1 = sdf.parse(yyyyMM);
			cal.setTime(date1);
			
			//이전달 구하기
			cal.add(Calendar.MONTH, -1);
			String prev_yyyyMM = sdf.format(cal.getTime());
			model.addAttribute("prev_yyyyMM",prev_yyyyMM);
			//다음달 구하기
			if(!current_yyyyMM.equals(yyyyMM)) {
				cal.setTime(date1);
				cal.add(Calendar.MONTH, 1);
				
				String next_yyyyMM = sdf.format(cal.getTime());
				
				model.addAttribute("next_yyyyMM",next_yyyyMM);
			}
		} catch (ParseException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
		
		return PREFIX+"/member/seo_stat";
	}
	
	@PostMapping("/member/save_info")
	public String save_info(@AuthenticationPrincipal SecurityMember member, HttpServletRequest request, WebNaverInfo data, Model model, Integer page, String params) {
		
		String msg = "완료되었습니다";
		String url = "/admin/member/detail/"+data.getNi_idx();
		
		WebNaverInfo existData = webService.findWebNaverInfoByNiIdx(data.getNi_idx());
		
		if(existData != null) {
			if(data.getDaet_enable_yn()) {
				existData.setDaet_messages(data.getDaet_messages());
				existData.setDaet_memo_random(data.getDaet_memo_random());
			}
			
			if(data.getGong_enable_yn() || data.getDaet_enable_yn()) {
				existData.setNew_post_group_no(data.getNew_post_group_no());
				existData.setNew_post_nb_option(data.getNew_post_nb_option());
			}
			
			if(data.getSeo_enable_yn()) {
				existData.setSeo_messages(data.getSeo_messages());
				existData.setSeo_memo_random(data.getSeo_memo_random());
				
				String group_excess_create_check = data.getGroup_excess_create_check();
				if(group_excess_create_check!=null && "yes".equals(group_excess_create_check)) {
					existData.setGroup_excess_create_yn(true);
				} else {
					existData.setGroup_excess_create_yn(false);
				}
				
				String[] keyword_names = request.getParameterValues("keyword_name");
				String[] prioritys = request.getParameterValues("priority");
				String[] group_nos = request.getParameterValues("group_no");
				
				if( ( keyword_names != null ) && ( ( keyword_names.length + prioritys.length + group_nos.length ) != ( keyword_names.length*3 ) ) ) {
					model.addAttribute("msg","잘못된 접근입니다");
					model.addAttribute("url",url);
					return "inc/alert";
				} else {
					webService.saveWebNaverInfo(existData, keyword_names, prioritys, group_nos);
				}
			} else {
				webService.saveWebNaverInfo(existData);
			}
				
		} else {
			model.addAttribute("msg","잘못된 접근입니다");
			model.addAttribute("url",url);
			return "inc/alert";
		}
		
		model.addAttribute("msg",msg);
		model.addAttribute("url",url);
		return "inc/alert";
	}
	

	
	@GetMapping("/jobpc/list")
	public String jobpc_list(Model model) {
		
		return "redirect:/admin/jobpc/list/1";
	}
	
	@GetMapping("/jobpc/list/{page}")
	public String jobpc_list(Model model, HttpServletRequest request, @PathVariable Integer page) {
		
		Integer numberOfRecords = webService.countJobPcs();
		Paging paging = new Paging(page, 10, 10, numberOfRecords);
		
		List<JobPc> list = webService.getJobPcs(paging);
		
		model.addAttribute("list",list);
		model.addAttribute("paging",paging);
		
		String params = "";
		Map<String, String[]> paramMap = request.getParameterMap();
		Set<String> _keys = paramMap.keySet();
		Iterator<String> keys = _keys.iterator();
		while(keys.hasNext()) {
			String key = keys.next();
			String[] values = paramMap.get(key);
			for (String value : values) {
				params += "&"+key+"="+value;
			}
		}
		
		model.addAttribute("params",params);
		model.addAttribute("page",page);
		String today = new SimpleDateFormat("yyyy-MM-dd").format(new Date());
		model.addAttribute("today",today);
		
		return PREFIX+"/jobpc/list";
	}
	@GetMapping("/jobpc_state/list")
	public String jobpc_state(Model model) {
		
		String today = new SimpleDateFormat("yyyy-MM-dd").format(new Date());
		
		return "redirect:/admin/jobpc_state/list/"+today+"/1";
	}
	
	@GetMapping("/jobpc_state/list/{day}/{page}")
	public String jobpc_state(Model model, HttpServletRequest request, @PathVariable String day, @PathVariable Integer page) {
		Gson gson = new Gson();
		
		Integer numberOfRecords = webService.countJobPcs();
		Paging paging = new Paging(page, 5, 10, numberOfRecords);
		
		List<JobPc> list = webService.getJobPcs(paging);
		
		List<String> categories = new ArrayList<String>();
		int cnt = 0;
		
		for (JobPc jobPc : list) {
			List<Object> job_cnts = new ArrayList<Object>();
			List<Object> memory_usage_percents = new ArrayList<Object>();
			List<Object> system_cpu_load_percents = new ArrayList<Object>();
			
			Long pc_no = jobPc.getPc_no();
			List<Map<String, Object>> r = jobService.getPcState(pc_no, day);
			for (Map<String, Object> map : r) {
				String category = (String)map.get("category");
				if(cnt==0) {
					categories.add(category);
				}
				
				Object job_cnt = map.get("job_cnt");
				Object memory_usage_percent = map.get("memory_usage_percent");
				Object system_cpu_load_percent = map.get("system_cpu_load_percent");
				//System.out.println(category+":"+job_cnt+","+memory_usage_percent+","+system_cpu_load_percent);
				
				job_cnts.add(job_cnt);
				memory_usage_percents.add(memory_usage_percent);
				system_cpu_load_percents.add(system_cpu_load_percent);
			}
			
			jobPc.setJob_cnts(job_cnts);
			jobPc.setMemory_usage_percents(memory_usage_percents);
			jobPc.setSystem_cpu_load_percents(system_cpu_load_percents);
			
			
			cnt++;
		}
		
		
		model.addAttribute("categories_json",gson.toJson(categories));
		model.addAttribute("list_json",gson.toJson(list));
		//model.addAttribute("cnt", list.size());
		
		
		model.addAttribute("day",day);
		model.addAttribute("list",list);
		model.addAttribute("paging",paging);
		
		String params = "";
		Map<String, String[]> paramMap = request.getParameterMap();
		Set<String> _keys = paramMap.keySet();
		Iterator<String> keys = _keys.iterator();
		while(keys.hasNext()) {
			String key = keys.next();
			String[] values = paramMap.get(key);
			for (String value : values) {
				params += "&"+key+"="+value;
			}
		}
		
		model.addAttribute("params",params);
		model.addAttribute("page",page);
		
		
		return PREFIX+"/jobpc_state/list";
	}
	
	@PostMapping("/jobpc/save")
	public String jobpc_save(Model model, HttpServletRequest request, JobPc jobPc, Integer page, String params ) {
		JobPc existData = webService.getJobPcByIdx(jobPc.getPc_no());
		
		existData.setPc_name(jobPc.getPc_name());
		existData.setJob_allow_count(jobPc.getJob_allow_count());
		existData.setUse_yn(jobPc.getUse_yn());
		existData.setKeyword_job_allow_count(jobPc.getKeyword_job_allow_count());
		existData.setKeyword_use_yn(jobPc.getKeyword_use_yn());
		
		webService.saveOrUpdateJobPc(existData);
		
		return "redirect:/admin/jobpc/list/"+page+"?"+params;
	}
	
	@GetMapping("/jobpc/delete")
	public String jobpc_delete(Model model, HttpServletRequest request, JobPc jobPc, Integer page, String params ) {
		JobPc existData = webService.getJobPcByIdx(jobPc.getPc_no());
		
		webService.deleteJobPc(existData);
		
		return "redirect:/admin/jobpc/list/"+page+"?"+params;
	}
	
	@GetMapping("/jobpc/state/{pc_no}/{day}")
	public String state(Model model, HttpServletRequest request, @PathVariable Long pc_no, @PathVariable String day) {
		Gson gson = new Gson();
		
		JobPc jobPc = webService.getJobPcByIdx(pc_no);
		
		List<String> categories = new ArrayList<String>();
		int cnt = 0;
		
		List<Object> job_cnts = new ArrayList<Object>();
		List<Object> memory_usage_percents = new ArrayList<Object>();
		List<Object> system_cpu_load_percents = new ArrayList<Object>();
		
		List<Map<String, Object>> r = jobService.getPcState(pc_no, day);
		for (Map<String, Object> map : r) {
			String category = (String)map.get("category");
			if(cnt==0) {
				categories.add(category);
			}
			
			Object job_cnt = map.get("job_cnt");
			Object memory_usage_percent = map.get("memory_usage_percent");
			Object system_cpu_load_percent = map.get("system_cpu_load_percent");
			//System.out.println(category+":"+job_cnt+","+memory_usage_percent+","+system_cpu_load_percent);
			
			job_cnts.add(job_cnt);
			memory_usage_percents.add(memory_usage_percent);
			system_cpu_load_percents.add(system_cpu_load_percent);
		}
		
		jobPc.setJob_cnts(job_cnts);
		jobPc.setMemory_usage_percents(memory_usage_percents);
		jobPc.setSystem_cpu_load_percents(system_cpu_load_percents);
			
		jobPc.setRJobs(new ArrayList<RJob>());	
		jobPc.setPcStates(new ArrayList<PcState>());
		
		model.addAttribute("categories_json",gson.toJson(categories));
		model.addAttribute("data",gson.toJson(jobPc));
		//model.addAttribute("cnt", list.size());
		model.addAttribute("pc_no",pc_no);
		model.addAttribute("day",day);
		
		return PREFIX+"/jobpc/state";
	}
	
	
	
	@GetMapping("/jobresult/list")
	public String jobresult(Model model) {
		
		String today = new SimpleDateFormat("yyyy-MM-dd").format(new Date());
		
		return "redirect:/admin/jobresult/list/"+today+"/1";
	}
	
	@GetMapping("/jobresult/list/{day}/{page}")
	public String jobresult(Model model, HttpServletRequest request,@PathVariable String day, @PathVariable Integer page,
			String naver_id, String member_id, String email, String display_name
			) {
		Integer blockList = Integer.parseInt(environment.getProperty("pagination.blockList"));
		Integer blockPage = Integer.parseInt(environment.getProperty("pagination.blockPage"));
		
		Integer numberOfRecords = webService.countJobResult(day, naver_id, member_id, email, display_name);
		
		Paging paging = new Paging(page, 15, 10, numberOfRecords);
		
		List<WebJobResult> list = webService.listJobResult(day, naver_id, member_id, email, display_name,paging);
		
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
		String today = sdf.format(new Date()); 
		
		model.addAttribute("today",today);
		model.addAttribute("day",day);
		model.addAttribute("naver_id",naver_id);
		model.addAttribute("member_id",member_id);
		model.addAttribute("email",email);
		model.addAttribute("display_name",display_name);
		model.addAttribute("list",list);
		model.addAttribute("paging",paging);
		
		//파라미터 세팅해보기
		String params = "";
		Map<String, String[]> paramMap = request.getParameterMap();
		Set<String> _keys = paramMap.keySet();
		Iterator<String> keys = _keys.iterator();
		while(keys.hasNext()) {
			String key = keys.next();
			String[] values = paramMap.get(key);
			for (String value : values) {
				params += "&"+key+"="+value;
			}
		}
		
		model.addAttribute("params",params);
		
		return PREFIX+"/jobresult/list";
	}
	@GetMapping("/jobresult/reset/{jr_idx}/{day}/{page}")
	public String reset(Model model, HttpServletRequest request,@PathVariable Long jr_idx,
			@PathVariable String day, @PathVariable Integer page
//			String naver_id, String member_id, String email, String display_name
			) {
		
		webService.resetWebJobResult(jr_idx);
		
		//파라미터 세팅해보기
		String params = "";
		Map<String, String[]> paramMap = request.getParameterMap();
		Set<String> _keys = paramMap.keySet();
		Iterator<String> keys = _keys.iterator();
		while(keys.hasNext()) {
			String key = keys.next();
			String[] values = paramMap.get(key);
			for (String value : values) {
				params += "&"+key+"="+value;
			}
		}
		String msg = "완료되었습니다";
		String url = "/admin/jobresult/list/"+day+"/"+page+"?"+params;
		
		model.addAttribute("msg",msg);
		model.addAttribute("url",url);
		
		return "inc/alert";
	}
	@GetMapping("/jobresult/count_reset/{jr_idx}/{ni_idx}/{day}/{page}")
	public String count_reset(Model model, HttpServletRequest request,@PathVariable Long jr_idx,
			@PathVariable Long ni_idx,
			@PathVariable String day, @PathVariable Integer page
//			String naver_id, String member_id, String email, String display_name
			) {
		
		webService.resetWebJobResultCount(jr_idx);
		
		//파라미터 세팅해보기
		String params = "";
		Map<String, String[]> paramMap = request.getParameterMap();
		Set<String> _keys = paramMap.keySet();
		Iterator<String> keys = _keys.iterator();
		while(keys.hasNext()) {
			String key = keys.next();
			String[] values = paramMap.get(key);
			for (String value : values) {
				params += "&"+key+"="+value;
			}
		}
		String msg = "완료되었습니다";
		String url = "/admin/jobresult/list/"+day+"/"+page+"?"+params;
		
		model.addAttribute("msg",msg);
		model.addAttribute("url",url);
		
		return "inc/alert";
	}
	@PostMapping("/jobresult/update_count/{day}/{page}")
	public String update_count(Model model, HttpServletRequest request,
			@PathVariable String day, @PathVariable Integer page,
			@RequestParam String params,
			WebJobResult data
//			String naver_id, String member_id, String email, String display_name
			) {
		
		webService.updateWebJobResultCount(data);
		
		String msg = "완료되었습니다";
		String url = "/admin/jobresult/list/"+day+"/"+page+"?"+params;
		
		model.addAttribute("msg",msg);
		model.addAttribute("url",url);
		
		return "inc/alert";
	}
	
	//공지사항관리
	@GetMapping("/notice")
	public String notice() {
		return "redirect:/admin/notice/list/1";
	}
	
	
	@GetMapping("/notice/list/{page}")
	public String notice(@AuthenticationPrincipal SecurityMember member,HttpServletRequest request, Model model, @PathVariable Integer page) {

		Integer numberOfRecords = webService.countNotice();
		
		Paging paging = new Paging(page, 10, 5, numberOfRecords);
		
		List<WebBoardNotice> list = webService.getListWebBoardNotice(paging);
		
		model.addAttribute("list",list);
		model.addAttribute("paging",paging);
		
		String params = "";
		Map<String, String[]> paramMap = request.getParameterMap();
		Set<String> _keys = paramMap.keySet();
		Iterator<String> keys = _keys.iterator();
		while(keys.hasNext()) {
			String key = keys.next();
			String[] values = paramMap.get(key);
			for (String value : values) {
				params += "&"+key+"="+value;
			}
		}
		
		model.addAttribute("params",params);
		model.addAttribute("page",page);

		return PREFIX + "/notice/list";
	}
	@GetMapping({"/notice/edit","/notice/edit/{page}/{board_no}"})
	public String notice(@AuthenticationPrincipal SecurityMember member,HttpServletRequest request, Model model, @PathVariable(required = false) Integer page, @PathVariable(required = false) Long board_no) {
		
		WebBoardNotice data = new WebBoardNotice();
		
		if(page==null) page=1;
		if(board_no!=null) data = webService.getWebBoardNotice(board_no);
		model.addAttribute("data",data);
		
		String params = "";
		Map<String, String[]> paramMap = request.getParameterMap();
		Set<String> _keys = paramMap.keySet();
		Iterator<String> keys = _keys.iterator();
		while(keys.hasNext()) {
			String key = keys.next();
			String[] values = paramMap.get(key);
			for (String value : values) {
				params += "&"+key+"="+value;
			}
		}
		
		model.addAttribute("params",params);
		model.addAttribute("page",page);
		
		
		return PREFIX + "/notice/edit";
	}
	@PostMapping("/notice/save")
	public String notice_save(@AuthenticationPrincipal SecurityMember member,HttpServletRequest request, Model model, Integer page, String params, WebBoardNotice data) {
		
		webService.saveWebBoardNotice(data);
		
		return "redirect:/admin/notice/list/"+page+"?"+params;
	}
	
	@GetMapping({"/notice/delete/{page}/{board_no}"})
	public String notice_delete(@AuthenticationPrincipal SecurityMember member,HttpServletRequest request, Model model, @PathVariable(required = false) Integer page, @PathVariable(required = false) Long board_no) {
		
		if(page==null) page=1;
		if(board_no!=null) {
			webService.deleteWebBoardNotice(board_no);
		}
		
		String params = "";
		Map<String, String[]> paramMap = request.getParameterMap();
		Set<String> _keys = paramMap.keySet();
		Iterator<String> keys = _keys.iterator();
		while(keys.hasNext()) {
			String key = keys.next();
			String[] values = paramMap.get(key);
			for (String value : values) {
				params += "&"+key+"="+value;
			}
		}
		
		model.addAttribute("msg","삭제되었습니다");
		model.addAttribute("url","/admin/notice/list/"+page+"?"+params);
		
		
		return "inc/alert";
	}
	
	//공지사항관리끝
	
	//기본서이추메모관리
	@GetMapping("/sm/manage")
	public String sm(@AuthenticationPrincipal SecurityMember member, Model model) {
		List<WebDefaultSeoMemo> list = webService.listWebDefaultSeoMemo();
		
		model.addAttribute("list",list);
		
		return PREFIX + "/sm/manage";
	}
	@PostMapping("/sm/save")
	public String sm_save(@AuthenticationPrincipal SecurityMember member, WebDefaultSeoMemo webDefaultSeoMemo, Model model) {
		String msg = "완료되었습니다";
		String url = "/admin/sm/manage";
			
		
		webService.saveOrUpdateWebDefaultSeoMemo(webDefaultSeoMemo);
		
		model.addAttribute("msg",msg);
		model.addAttribute("url",url);
		return "inc/alert";
	}
	@GetMapping("/sm/delete")
	public String sm_delete(@AuthenticationPrincipal SecurityMember member, WebDefaultSeoMemo webDefaultSeoMemo, Model model) {
		String msg = "완료되었습니다";
		String url = "/admin/sm/manage";
		
		webService.deleteWebDefaultSeoMemo(webDefaultSeoMemo);
		
		model.addAttribute("msg",msg);
		model.addAttribute("url",url);
		return "inc/alert";
	}
	//기본서이추메모관리끝
	
	//기본댓글메모관리
	@GetMapping("/dm/manage")
	public String dm(@AuthenticationPrincipal SecurityMember member, Model model) {
		List<WebDefaultDaetMemo> list = webService.listWebDefaultDaetMemo();
		
		model.addAttribute("list",list);
		
		return PREFIX + "/dm/manage";
	}
	@PostMapping("/dm/save")
	public String dm_save(@AuthenticationPrincipal SecurityMember member, WebDefaultDaetMemo webDefaultDaetMemo, Model model) {
		String msg = "완료되었습니다";
		String url = "/admin/dm/manage";
			
		
		webService.saveOrUpdateWebDefaultDaetMemo(webDefaultDaetMemo);
		
		model.addAttribute("msg",msg);
		model.addAttribute("url",url);
		return "inc/alert";
	}
	@GetMapping("/dm/delete")
	public String dm_delete(@AuthenticationPrincipal SecurityMember member, WebDefaultDaetMemo webDefaultDaetMemo, Model model) {
		String msg = "완료되었습니다";
		String url = "/admin/dm/manage";
		
		webService.deleteWebDefaultDaetMemo(webDefaultDaetMemo);
		
		model.addAttribute("msg",msg);
		model.addAttribute("url",url);
		return "inc/alert";
	}
	//기본댓글메모관리끝
	
	//상품관리
	@GetMapping("/pay_product_first/manage")
	public String pay_product_first(@AuthenticationPrincipal SecurityMember member, Model model) {
		List<WebPayProduct> list = webService.listWebPayProductFirst();
		
		model.addAttribute("list",list);
		
		return PREFIX + "/pay_product_first/manage";
	}
	@PostMapping("/pay_product_first/save")
	public String pay_product_first_save(@AuthenticationPrincipal SecurityMember member, WebPayProduct webPayProduct, Model model) {
		String msg = "완료되었습니다";
		String url = "/admin/pay_product_first/manage";
		
		webService.saveOrUpdateWebPayProduct(webPayProduct);
		
		model.addAttribute("msg",msg);
		model.addAttribute("url",url);
		return "inc/alert";
	}
	@GetMapping("/pay_product_first/delete")
	public String pay_product_first_delete(@AuthenticationPrincipal SecurityMember member, WebPayProduct webPayProduct, Model model) {
		String msg = "완료되었습니다";
		String url = "/admin/pay_product_first/manage";
		
		webService.deleteWebPayProduct(webPayProduct);
		
		model.addAttribute("msg",msg);
		model.addAttribute("url",url);
		return "inc/alert";
	}
	@GetMapping("/pay_product_ext/manage")
	public String pay_product_ext(@AuthenticationPrincipal SecurityMember member, Model model) {
		List<WebPayProduct> list = webService.listWebPayProductExt();
		
		model.addAttribute("list",list);
		
		return PREFIX + "/pay_product_ext/manage";
	}
	@PostMapping("/pay_product_ext/save")
	public String pay_product_ext_save(@AuthenticationPrincipal SecurityMember member, WebPayProduct webPayProduct, Model model) {
		String msg = "완료되었습니다";
		String url = "/admin/pay_product_ext/manage";
		
		webService.saveOrUpdateWebPayProduct(webPayProduct);
		
		model.addAttribute("msg",msg);
		model.addAttribute("url",url);
		return "inc/alert";
	}
	@GetMapping("/pay_product_ext/delete")
	public String pay_product_ext_delete(@AuthenticationPrincipal SecurityMember member, WebPayProduct webPayProduct, Model model) {
		String msg = "완료되었습니다";
		String url = "/admin/pay_product_ext/manage";
		
		webService.deleteWebPayProduct(webPayProduct);
		
		model.addAttribute("msg",msg);
		model.addAttribute("url",url);
		return "inc/alert";
	}
	
	//상품관리끝
	
	//입금상품관리
//	@GetMapping("/deposit_product/manage")
//	public String deposit_product(@AuthenticationPrincipal SecurityMember member, Model model) {
//		List<WebDepositProduct> list = webService.listWebDepositProduct();
//		
//		model.addAttribute("list",list);
//		
//		return PREFIX + "/deposit_product/manage";
//	}
//	@PostMapping("/deposit_product/save")
//	public String deposit_product_save(@AuthenticationPrincipal SecurityMember member, WebDepositProduct webDepositProduct, Model model) {
//		String msg = "완료되었습니다";
//		String url = "/admin/deposit_product/manage";
//		
//		webService.saveOrUpdateWebDepositProduct(webDepositProduct);
//		
//		model.addAttribute("msg",msg);
//		model.addAttribute("url",url);
//		return "inc/alert";
//	}
//	@GetMapping("/deposit_product/delete")
//	public String deposit_product_delete(@AuthenticationPrincipal SecurityMember member, WebDepositProduct webDepositProduct, Model model) {
//		String msg = "완료되었습니다";
//		String url = "/admin/deposit_product/manage";
//		
//		webService.deleteWebDepositProduct(webDepositProduct);
//		
//		model.addAttribute("msg",msg);
//		model.addAttribute("url",url);
//		return "inc/alert";
//	}
	//입금상품관리끝
	
	//입금예정관리
//	@GetMapping("/deposit_schedule/list")
//	public String deposit_schedule(Model model) {
//		
//		return "redirect:/admin/deposit_schedule/list/1";
//	}
//	
//	@GetMapping("/deposit_schedule/list/{page}")
//	public String deposit_schedule(Model model, HttpServletRequest request, @PathVariable Integer page) {
//		Integer blockList = Integer.parseInt(environment.getProperty("pagination.blockList"));
//		Integer blockPage = Integer.parseInt(environment.getProperty("pagination.blockPage"));
//		
//		Integer numberOfRecords = webService.countWebDepositSchedule();
//		
//		Paging paging = new Paging(page, 20, 5, numberOfRecords);
//		
//		List<WebDepositSchedule> list = webService.listWebDepositSchedule(paging);
//		
//		model.addAttribute("list",list);
//		model.addAttribute("paging",paging);
//		
//		//파라미터 세팅해보기
//		String params = "";
//		Map<String, String[]> paramMap = request.getParameterMap();
//		Set<String> _keys = paramMap.keySet();
//		Iterator<String> keys = _keys.iterator();
//		while(keys.hasNext()) {
//			String key = keys.next();
//			String[] values = paramMap.get(key);
//			for (String value : values) {
//				params += "&"+key+"="+value;
//			}
//		}
//		
//		model.addAttribute("params",params);
//		
//		return PREFIX+"/deposit_schedule/list";
//	}
//	
	//입금예정관리끝
	
	//입금내역관리
	@GetMapping("/deposit_log/list")
	public String deposit_log(Model model) {
		
		return "redirect:/admin/deposit_log/list/1";
	}
	
	@GetMapping("/deposit_log/list/{page}")
	public String deposit_log(Model model, HttpServletRequest request, @PathVariable Integer page,
			
			@RequestParam(defaultValue = "") String from,
			@RequestParam(defaultValue = "") String to,
			@RequestParam(defaultValue = "") String member_id,
			@RequestParam(defaultValue = "") String display_name_match,
			@RequestParam(defaultValue = "") String unit_match,
			@RequestParam(defaultValue = "") String point_over,
			@RequestParam(defaultValue = "") String complete
			) {
		Integer blockList = Integer.parseInt(environment.getProperty("pagination.blockList"));
		Integer blockPage = Integer.parseInt(environment.getProperty("pagination.blockPage"));
		
		Integer numberOfRecords = webService.countWebDepositLog(from, to, member_id, display_name_match, unit_match, point_over, complete);
		
		Paging paging = new Paging(page, 20, 5, numberOfRecords);
		
		List<WebDepositLog> list = webService.listWebDepositLog(paging, from, to, member_id, display_name_match, unit_match, point_over, complete);
		
		model.addAttribute("list",list);
		model.addAttribute("paging",paging);
		
		//파라미터 세팅해보기
		String params = "";
		Map<String, String[]> paramMap = request.getParameterMap();
		Set<String> _keys = paramMap.keySet();
		Iterator<String> keys = _keys.iterator();
		while(keys.hasNext()) {
			String key = keys.next();
			String[] values = paramMap.get(key);
			for (String value : values) {
				params += "&"+key+"="+value;
			}
		}
		
		model.addAttribute("params",params);
		model.addAttribute("display_name_match",display_name_match);
		model.addAttribute("unit_match",unit_match);
		model.addAttribute("point_over",point_over);
		model.addAttribute("complete",complete);
		
		return PREFIX+"/deposit_log/list";
	}
	
	@PostMapping("/deposit_log_match")
	public String deposit_log_refund(Model model, HttpServletRequest request, Integer page, Long dl_idx, String match_member_id, String note, String params) {
		
		
		WebDepositLog data = webService.getWebDepositLog(dl_idx);
		
		if(data==null) {
			model.addAttribute("msg","잘못된 접근입니다");
			model.addAttribute("url","/admin/deposit_log/list/"+page+"?"+params);
			return "inc/alert";
		}
		
		if(data.getMember_no()!=null) {
			model.addAttribute("msg","잘못된 접근입니다");
			model.addAttribute("url","/admin/deposit_log/list/"+page+"?"+params);
			return "inc/alert";
		}
		
		WebMember member = webService.getWebMemberByMemberId(match_member_id);
		if(member==null) {
			model.addAttribute("msg","그런 사람 없습니다");
			model.addAttribute("url","/admin/deposit_log/list/"+page+"?"+params);
			return "inc/alert";
		}
		
		webService.matchDepositLog(dl_idx, member.getMember_no(), note);
		
		model.addAttribute("msg","매칭 완료 되었습니다");
		model.addAttribute("url","/admin/deposit_log/list/"+page+"?"+params);
		
		return "inc/alert";
	}
	
	@PostMapping("/deposit_log_modify")
	public String deposit_log_modify(Model model, HttpServletRequest request, Integer page, Long dl_idx, String note, String params) {
		
		webService.modifyWebDepositLog(dl_idx, note);
		
		model.addAttribute("msg","수정되었습니다");
		model.addAttribute("url","/admin/deposit_log/list/"+page+"?"+params);
		
		
		return "inc/alert";
	}	
	@PostMapping("/deposit_log_detail_modify")
	public String deposit_log_detail_modify(Model model, HttpServletRequest request, Integer page, Long dld_idx, String note, String params) {
		
		webService.modifyWebDepositLogDetail(dld_idx, note);
		
		model.addAttribute("msg","수정되었습니다");
		model.addAttribute("url","/admin/deposit_log/list/"+page+"?"+params);
		
		
		return "inc/alert";
	}	
	
	@PostMapping("/deposit_log_detail_process")
	public String deposit_log_complete(Model model, HttpServletRequest request, Integer page, String params, WebDepositLogDetail data) {
		
		WebDepositLog wdl = webService.getWebDepositLog(data.getDl_idx());
		
		if(wdl==null) {
			model.addAttribute("msg","잘못된 접근입니다1");
			model.addAttribute("url","/admin/deposit_log/list/"+page+"?"+params);
			return "inc/alert";
		}
		if(wdl.getMember_no()==null) {
			model.addAttribute("msg","잘못된 접근입니다2");
			model.addAttribute("url","/admin/deposit_log/list/"+page+"?"+params);
			return "inc/alert";
		}
		
		if(data.getCommission()==null) {
			data.setCommission((long) 0);
		}
		
		Long sum_price = (long) 0;
		sum_price += data.getProcess_price();
		sum_price += data.getCommission();
		
		List<WebDepositLogDetail> details = webService.listWebDepositLogDetail(data.getDl_idx());
		for (WebDepositLogDetail detail : details) {
			Long process_price = detail.getProcess_price();
			Long commission = detail.getCommission();
			sum_price += process_price;
			sum_price += commission;
		}
		
		Long deposit_price = wdl.getDeposit_price();
		if(sum_price > deposit_price) {
			model.addAttribute("msg","처리 금액 초과 입니다");
			model.addAttribute("url","/admin/deposit_log/list/"+page+"?"+params);
			return "inc/alert";
		}
		
		
		
		data.setProcess_date(new Date());
		

		webService.processWebDepositLogDetail(wdl, data);
		
		model.addAttribute("msg","완료되었습니다");
		model.addAttribute("url","/admin/deposit_log/list/"+page+"?"+params);
		
		
		return "inc/alert";
	}
	
	
	//입금내역관리끝
	
	//포인트사용내역관리
	@GetMapping("/pay_log/list")
	public String pay_log(Model model) {
		
		return "redirect:/admin/pay_log/list/1";
	}
	
	@GetMapping("/pay_log/list/{page}")
	public String pay_log(Model model, HttpServletRequest request, @PathVariable Integer page,
			@RequestParam(defaultValue = "") String from,
			@RequestParam(defaultValue = "") String to,
			@RequestParam(defaultValue = "") String member_id,
			@RequestParam(defaultValue = "") String naver_id
			) {
		Integer blockList = Integer.parseInt(environment.getProperty("pagination.blockList"));
		Integer blockPage = Integer.parseInt(environment.getProperty("pagination.blockPage"));
		
		Integer numberOfRecords = webService.countWebPayLog(from, to, member_id,naver_id);
		
		Paging paging = new Paging(page, 20, 5, numberOfRecords);
		
		List<WebPayLog> list = webService.listWebPayLog(paging,from, to, member_id,naver_id);
		
		model.addAttribute("list",list);
		model.addAttribute("paging",paging);
		
		//파라미터 세팅해보기
		String params = "";
		Map<String, String[]> paramMap = request.getParameterMap();
		Set<String> _keys = paramMap.keySet();
		Iterator<String> keys = _keys.iterator();
		while(keys.hasNext()) {
			String key = keys.next();
			String[] values = paramMap.get(key);
			for (String value : values) {
				params += "&"+key+"="+value;
			}
		}
		
		model.addAttribute("params",params);
		
		return PREFIX+"/pay_log/list";
	}
	//포인트사용내역관리끝
	
	//포인트환불내역
	@GetMapping("/refund_request/list")
	public String point_refund(Model model) {
		
		return "redirect:/admin/refund_request/list/1";
	}
	
	@GetMapping("/refund_request/list/{page}")
	public String point_refund(Model model, HttpServletRequest request, @PathVariable Integer page,
			@RequestParam(defaultValue = "") String refund_state,
			@RequestParam(defaultValue = "") String member_id,
			@RequestParam(defaultValue = "") String display_name
			) {
		Integer blockList = Integer.parseInt(environment.getProperty("pagination.blockList"));
		Integer blockPage = Integer.parseInt(environment.getProperty("pagination.blockPage"));
		
		Integer numberOfRecords = webService.countWebRefundRequest(refund_state, member_id, display_name);
		
		Paging paging = new Paging(page, 20, 5, numberOfRecords);
		
		List<WebRefundRequest> list = webService.listWebRefundRequest(refund_state, member_id, display_name, paging);
		
		model.addAttribute("list",list);
		model.addAttribute("paging",paging);
		
		//파라미터 세팅해보기
		String params = "";
		Map<String, String[]> paramMap = request.getParameterMap();
		Set<String> _keys = paramMap.keySet();
		Iterator<String> keys = _keys.iterator();
		while(keys.hasNext()) {
			String key = keys.next();
			String[] values = paramMap.get(key);
			for (String value : values) {
				params += "&"+key+"="+value;
			}
		}
		
		model.addAttribute("params",params);
		model.addAttribute("refund_state",refund_state);
		
		return PREFIX+"/refund_request/list";
	}
	
	@PostMapping("/refund_request_cancle")
	public String point_refund_cancle(Model model, HttpServletRequest request, Integer page, Long rr_idx, String note, String params) {
		
		
		WebRefundRequest data = webService.getWebRefundRequest(rr_idx);
		
		String refund_state = data.getRefund_state();
		
		if(!( refund_state.equals("REQUEST") || refund_state.equals("EXCESS") )) {
			model.addAttribute("msg","취소는 요청,시간초과 상태일 경우에만 가능합니다");
			model.addAttribute("url","/admin/refund_request/list/"+page+"?"+params);
			return "inc/alert";
		}
		
		webService.cancleWebRefundRequest(rr_idx, note);
		
		model.addAttribute("msg","취소되었습니다");
		model.addAttribute("url","/admin/refund_request/list/"+page+"?"+params);
		
		
		return "inc/alert";
	}
	@PostMapping("/refund_request_complete")
	public String point_refund_complete(Model model, HttpServletRequest request, Integer page, Long rr_idx, String note, String params) {
		
		
		WebRefundRequest data = webService.getWebRefundRequest(rr_idx);
		
		String refund_state = data.getRefund_state();
		
		if(!( refund_state.equals("REQUEST") || refund_state.equals("EXCESS") )) {
			model.addAttribute("msg","완료는 요청,시간초과 상태일 경우에만 가능합니다");
			model.addAttribute("url","/admin/refund_request/list/"+page+"?"+params);
			return "inc/alert";
		}
		
		Long member_no = data.getMember_no();
		
		Long remain_points = webService.sumMemberPoints(member_no);
		
		Long refund_point = data.getRefund_point();
		
		if(remain_points < refund_point) {
			model.addAttribute("msg","남은 포인트가 모자랍니다");
			model.addAttribute("url","/admin/refund_request/list/"+page+"?"+params);
			
			
			return "inc/alert";
		}
		
		WebPayLog wpl = new WebPayLog();
		wpl.setMember_no(member_no);
		wpl.setMessages("포인트 환불");
		wpl.setPoints(-refund_point);
		wpl.setRr_idx(data.getRr_idx());
		wpl = webService.saveWebPayLog(wpl);
		data.setPl_idx(wpl.getPl_idx());
		webService.updateWebRefundRequest(data);
		
		webService.completeWebRefundRequest(rr_idx, note);
		
		model.addAttribute("msg","완료되었습니다");
		model.addAttribute("url","/admin/refund_request/list/"+page+"?"+params);
		
		
		return "inc/alert";
	}
	@PostMapping("/refund_request_modify")
	public String point_refund_modify(Model model, HttpServletRequest request, Integer page, Long rr_idx, String note, String params) {
		
		webService.modifyWebRefundRequest(rr_idx, note);
		
		model.addAttribute("msg","완료되었습니다");
		model.addAttribute("url","/admin/refund_request/list/"+page+"?"+params);
		
		
		return "inc/alert";
	}
	//포인트환불내역끝
	
	//기본세팅
	@GetMapping("/default_setting")
	public String default_setting(Model model) {
//			memberService.init();
		WebDefaultSetting data = webService.getWebDefaultSetting();
		model.addAttribute("data",data);		
		return PREFIX+"/default_setting";
	}
	@PostMapping("/default_setting")
	public String default_setting(Model model, WebDefaultSetting data) {
//			memberService.init();
		webService.saveWebDefaultSetting(data);
		
		model.addAttribute("msg","저장되었습니다");		
		model.addAttribute("url","/admin/default_setting");		
		return "inc/alert";
	}
	//기본세팅끝
	
	@GetMapping("/tmp")
	public String tmp(Model model) {
//			memberService.init();
		return PREFIX+"/tmp";
	}
	
	//작업로그 시작
	@GetMapping("/job_log/list")
	public String job_log(Model model) {
		
		return "redirect:/admin/job_log/list/1";
	}
	
	@GetMapping("/job_log/list/{page}")
	public String job_log(Model model, HttpServletRequest request, @PathVariable Integer page,
			@RequestParam(defaultValue = "") String member_id,
			@RequestParam(defaultValue = "") String display_name,
			@RequestParam(defaultValue = "") String naver_id,
			@RequestParam(defaultValue = "") String from,
			@RequestParam(defaultValue = "") String to,
			@RequestParam(defaultValue = "") String messages
			) {
		Integer blockList = Integer.parseInt(environment.getProperty("pagination.blockList"));
		Integer blockPage = Integer.parseInt(environment.getProperty("pagination.blockPage"));
		
		Integer numberOfRecords = webService.countWebJobLog(member_id, display_name, naver_id, from, to,messages);
		
		Paging paging = new Paging(page, 100, 10, numberOfRecords);
		
		List<WebJobLog> list = webService.listWebJobLog(paging,member_id, display_name, naver_id, from, to,messages);
		
		model.addAttribute("list",list);
		model.addAttribute("paging",paging);
		
		//파라미터 세팅해보기
		String params = "";
		Map<String, String[]> paramMap = request.getParameterMap();
		Set<String> _keys = paramMap.keySet();
		Iterator<String> keys = _keys.iterator();
		while(keys.hasNext()) {
			String key = keys.next();
			String[] values = paramMap.get(key);
			for (String value : values) {
				params += "&"+key+"="+value;
			}
		}
		
		model.addAttribute("params",params);
		
		return PREFIX+"/job_log/list";
	}
	//작업로그 끝
	
	//키워드관련
	@GetMapping("/keyword/list")
	public String keyword(Model model) {
		
		return "redirect:/admin/keyword/list/1";
	}
	
	@GetMapping("/keyword/list/{page}")
	public String keyword(Model model, HttpServletRequest request, @PathVariable Integer page,
			@RequestParam(defaultValue = "") String keyword
			) {
		Integer blockList = Integer.parseInt(environment.getProperty("pagination.blockList"));
		Integer blockPage = Integer.parseInt(environment.getProperty("pagination.blockPage"));
		
		Integer numberOfRecords = webService.countKeywordSearchResult(keyword);
		
		Paging paging = new Paging(page, 10, 10, numberOfRecords);
		
		List<KeywordSearchResult> list = webService.listKeywordSearchResult(paging,keyword);
		
		model.addAttribute("list",list);
		model.addAttribute("paging",paging);
		
		//파라미터 세팅해보기
		String params = "";
		Map<String, String[]> paramMap = request.getParameterMap();
		Set<String> _keys = paramMap.keySet();
		Iterator<String> keys = _keys.iterator();
		while(keys.hasNext()) {
			String key = keys.next();
			String[] values = paramMap.get(key);
			for (String value : values) {
				params += "&"+key+"="+value;
			}
		}
		
		model.addAttribute("params",params);
		
		return PREFIX+"/keyword/list";
	}
	
	
	//키워드관련 끝
}
