package com.nmon.app.base.web;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.UnsupportedEncodingException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.logout.SecurityContextLogoutHandler;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.servlet.mvc.method.annotation.RequestMappingHandlerMapping;

import com.nmon.app.base.entity.Member;
import com.nmon.app.base.service.MemberService;
import com.nmon.app.firebase.service.AndroidPushNotificationsService;
import com.nmon.app.job.service.JobService;
import com.nmon.app.web.entity.WebDepositLog;
import com.nmon.app.web.entity.WebPayLog;
import com.nmon.app.web.service.WebService;



@Controller
public class DefaultController {
	
	@Autowired
	private MemberService memberService;
	@Autowired
	private WebService webService;
	
	 @Autowired
	 private ApplicationContext ac;
	 @Autowired
     private RequestMappingHandlerMapping handlerMapping;
	 
	 @Autowired
	 private JobService jobService;
	 
	 @Autowired
	 private AndroidPushNotificationsService androidPushNotificationsService;
	 /*
	 @RequestMapping("/sms_test")
		public @ResponseBody String init() throws Exception {
			Long memberCount = memberService.countMember ();
			System.out.println("memberCount:"+memberCount);
			
			if(memberCount==0) {
				memberService.init();
			}
			
			jobDataService.init();
		 //awsSmsService.sendSMS("발송테스", "+821046183395");
			return "Hello, Spring Boot!";
		}
*/
	
//	@RequestMapping("/init")
//	public @ResponseBody String init() {
//		/*
//		Long memberCount = memberService.countMember ();
//		System.out.println("memberCount:"+memberCount);
//		
//		if(memberCount==0) {
//			memberService.init();
//		}
//		
//		jobDataService.init();
//		*/
//		return "Hello, Spring Boot!";
//	}
//	@GetMapping("/login")
//	public String loginForm(HttpServletRequest req) {
//		String referer = req.getHeader("Referer");
//		req.getSession().setAttribute("prevPage", referer);
//		return "login";
//	}
	@GetMapping({"/",""})
	public String index() {
		try {
//			memberService.init();
//			jobService.init();
		} catch (Exception e) {
			// TODO: handle exception
		}
		return "index";
	}
		
	
	@GetMapping("/login")
	public String login(@AuthenticationPrincipal Member member) {
//		memberService.init();
		return "login";
	}
	
	@GetMapping("/default/loginSuccess")
	public String loginSuccess(@AuthenticationPrincipal Member member) {
		
		return "redirect:/admin/main";
	}
	
	
	
	@GetMapping("/error")
	public String error(@AuthenticationPrincipal Member member) {
//		memberService.init();
		return "error";
	}
	
	@RequestMapping(value = "/logout", method = RequestMethod.GET)
	public String loout(HttpServletRequest request, HttpServletResponse response) throws Exception {
		Authentication auth = SecurityContextHolder.getContext().getAuthentication();
		if (auth != null) {
			new SecurityContextLogoutHandler().logout(request, response, auth);
		}
		return "redirect:/";
	}
	
	
	@GetMapping("/deposit_process")
//	public void deposit_process(String title, String postTime, String , String callk) {
	public String deposit_process(String tt, String pt, String dn, Long dp, String callk) {
//		memberService.init();
		//text : 02/28 14:12 746701-**-***922 술좀줄이자 전자금융입금 18 잔액472,013
		//2020-02-28 14:12:28.025 3387-3387/com.codechacha.notificationlistener D/MyNotificationListener: onNotificationPosted ~  packageName: com.kbstar.starpush id: -1976184324 postTime: 1582866747915 title: KB스타알림 text : 02/28 14:12 746701-**-***922 술좀줄이자 전자금융입금 18 잔액472,013 subText: null
		Map<String, Object> map = new HashMap<String, Object>();
		
		if(callk.equals("asjkdflkj234789uioskjdolfasdf")) {
			webService.saveWebDepositLog2(tt, pt, dn, dp);
		}
		map.put("response", true);
		return "tmp";
	}
	@GetMapping("/add_token")
//	public void deposit_process(String title, String postTime, String , String callk) {
	public String add_token(String tk, String callk) {
//		memberService.init();
		//text : 02/28 14:12 746701-**-***922 술좀줄이자 전자금융입금 18 잔액472,013
		//2020-02-28 14:12:28.025 3387-3387/com.codechacha.notificationlistener D/MyNotificationListener: onNotificationPosted ~  packageName: com.kbstar.starpush id: -1976184324 postTime: 1582866747915 title: KB스타알림 text : 02/28 14:12 746701-**-***922 술좀줄이자 전자금융입금 18 잔액472,013 subText: null
		Map<String, Object> map = new HashMap<String, Object>();
		
		if(callk.equals("asjkdflkj234789uioskjdolfasdf")) {
			webService.saveToken(tk);
		}
		map.put("response", true);
		return "tmp";
	}
	
	@GetMapping("/send_push")
//	public void deposit_process(String title, String postTime, String , String callk) {
	public String add_token(String tt, String ct, String callk) throws UnsupportedEncodingException {
//		memberService.init();
		//text : 02/28 14:12 746701-**-***922 술좀줄이자 전자금융입금 18 잔액472,013
		//2020-02-28 14:12:28.025 3387-3387/com.codechacha.notificationlistener D/MyNotificationListener: onNotificationPosted ~  packageName: com.kbstar.starpush id: -1976184324 postTime: 1582866747915 title: KB스타알림 text : 02/28 14:12 746701-**-***922 술좀줄이자 전자금융입금 18 잔액472,013 subText: null
		Map<String, Object> map = new HashMap<String, Object>();
		
		if(callk.equals("asjkdflkj234789uioskjdolfasdf")) {
			webService.sendPush(tt, ct);
		}
		map.put("response", true);
		return "tmp";
	}
	
	@GetMapping("/test")
//	public void deposit_process(String title, String postTime, String , String callk) {
	public String test()  {
		
		String subject = "테스트";
		String contents = "test 테스트 test";
		
		try {
			subject = URLEncoder.encode(subject, "UTF-8");
			contents = URLEncoder.encode(contents, "UTF-8");
			URL url = new URL("http://localhost:15960/send_push?callk=asjkdflkj234789uioskjdolfasdf&tt="+subject+"&ct="+contents); 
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
			
		}
		return "tmp";
	}
	
}
