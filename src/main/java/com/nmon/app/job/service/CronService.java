package com.nmon.app.job.service;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class CronService {
	
	@Autowired
	private JobService jobService;
	
//	@Scheduled(fixedDelay  = 60000)
	@Scheduled(cron = "0,20,40 * * * * *")
	public void cron1() {
		//하루 지난거 캔슬 시켜버리기
		jobService.resetJob();
		jobService.assignLoginJob();
		jobService.assignOtherJob();
		jobService.assignOtherJobKeyword();
		
		//System.setProperty("webdriver.chrome.driver", "c:/nmon/chromedriver.exe");
		//jobService.naverCheck();
		//jobService.naverCheck();
		//broswerStart();
		//broswerStart();
		
	}
	
	@Scheduled(cron = "0 */1 * * * *")
	public void cron2() {
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
		String now = sdf.format(new Date());
		System.out.println("cron2:"+now);
		
//		jobService.updateWebDepositScheduleState();
		jobService.updateWebRefundRequestState();
		
		//System.setProperty("webdriver.chrome.driver", "c:/nmon/chromedriver.exe");
		//jobService.naverCheck();
		//jobService.naverCheck();
		//broswerStart();
		//broswerStart();
		
	}
	
	//작업 피시 멈췄나 확인
	//@Scheduled(cron = "0,20,40 * * * * *")
	@Scheduled(cron = "0 0/5 * * * *")
	public void cron3() {
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
		String now = sdf.format(new Date());
		System.out.println("cron3:"+now);
		
		System.out.println("jobpc state - push");
		jobService.findTurnOffPcs();
	}
	@Scheduled(cron = "0 50 * * * *")
	public void cron4() {
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
		String now = sdf.format(new Date());
		System.out.println("cron4:"+now);
		
		//jobService.resetJobResult();
	}
	
}
