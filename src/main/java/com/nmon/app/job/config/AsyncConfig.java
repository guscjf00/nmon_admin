package com.nmon.app.job.config;

import java.util.concurrent.Executor;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;

@Configuration
@EnableAsync
public class AsyncConfig {
	
	@Bean(name = "naverCheckExecutor")
	public Executor naverCheckExecutor() {
		ThreadPoolTaskExecutor taskExecutor = new ThreadPoolTaskExecutor();
		taskExecutor.setCorePoolSize(5);
		taskExecutor.setMaxPoolSize(100);
		taskExecutor.setQueueCapacity(0);
		taskExecutor.setThreadNamePrefix("naverCheckExecutor-");
		taskExecutor.initialize();
		return taskExecutor;
	}

	@Bean(name = "fooExecutor2")
	public Executor fooExecutor2() {
		ThreadPoolTaskExecutor taskExecutor = new ThreadPoolTaskExecutor();
		taskExecutor.setCorePoolSize(3);
		taskExecutor.setMaxPoolSize(3);
		taskExecutor.setQueueCapacity(0);
		taskExecutor.setThreadNamePrefix("fooExecutor2-");
		taskExecutor.initialize();
		return taskExecutor;
	}
}
