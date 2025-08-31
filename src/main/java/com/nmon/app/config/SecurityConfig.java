package com.nmon.app.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.builders.WebSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityConfigurerAdapter;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;

import com.nmon.app.base.service.CustomUserDetailsService;


@EnableWebSecurity
//@EnableOAuth2Client
public class SecurityConfig extends WebSecurityConfigurerAdapter {
	@Autowired
	CustomUserDetailsService customUserDetailsService;

	@Autowired
	private PasswordEncoder passwordEncoder;
//	@Autowired
//	OAuth2ClientContext oauth2ClientContext;

	@Override
	public void configure(WebSecurity web) throws Exception {
		web.ignoring().antMatchers("/css/**", "/script/**", "/image/**", "/fonts/**", "/lib/**");
	}

	@Override
	protected void configure(HttpSecurity http) throws Exception {
		
		http.authorizeRequests()
		 .antMatchers( "/", "/login","/logout","/html/**","/default/loginSuccess","/deposit_process").permitAll()
		.antMatchers("/admin/**").access("hasRole('ADMIN')")
		//.antMatchers("/default/**").access("hasRole('ADMIN') or hasRole('WORKER')")
		//.antMatchers("/admin/**").hasRole("ADMIN")
		
				
		//.antMatchers("/**").permitAll()
		
		.and().formLogin().loginPage("/login").loginProcessingUrl("/login")
		.defaultSuccessUrl("/default/loginSuccess").successHandler(successHandler()).failureUrl("/login")
		.and().logout()
		
		//.and().csrf().ignoringAntMatchers("/html/rec/ach_rec_register","/html/auth/kakao_auth","/html/auth/uuid","/html/buy/result","/html/auth/init","/html/auth/free_share", "/html/mypage/qna_save","/html/auth/main_init")
		;
		
		http.headers().frameOptions().sameOrigin();
		
//		http
//        .authorizeRequests()
//            .antMatchers("/", "/login","/html/**").permitAll()
//            .antMatchers("/admin").hasRole("ADMIN")
//            .anyRequest().authenticated()
//            .and()
//       .formLogin()
//            .permitAll()
//            .and()
//        .logout()
//            .permitAll();
		
//		http.authorizeRequests()
////		.antMatchers("/user/**").hasRole("WORKER")
////		.antMatchers("/user/**").access("hasRole('ADMIN') or hasRole('WORKER')")
////		.antMatchers("/default/**").access("hasRole('ADMIN') or hasRole('WORKER')")
////		.antMatchers("/admin/**").hasRole("ADMIN")
//		
//		//("hasRole('ADMIN_MASTER') or hasRole('ADMIN') and hasRole('DBA')")
//
//		
//		
////		.antMatchers("/admin").hasRole("ADMIN")
//		.antMatchers("/", "/login","/html/**").permitAll()
//		.antMatchers("/admin/**").hasRole("ADMIN")
////		.antMatchers("/admin/*/**").hasRole("ADMIN")
//		//.antMatchers("/**").permitAll()
//		.anyRequest().authenticated()
//		//.and().formLogin().loginPage("/login").loginProcessingUrl("/login").permitAll()
//		.and().formLogin().defaultSuccessUrl("/default/loginSuccess").successHandler(successHandler()).failureUrl("/login").permitAll()
//		.and().logout().permitAll()
//		.and().csrf().disable()
//		//ignoringAntMatchers("/html/rec/ach_rec_register","/html/auth/kakao_auth","/html/auth/uuid","/html/buy/result","/html/auth/init","/html/auth/free_share", "/html/mypage/qna_save")
//		
//				//.and().addFilterBefore(ssoFilter(), BasicAuthenticationFilter.class)
//				;
	}

	@Bean
	public AuthenticationSuccessHandler successHandler() {
		return new CustomLoginSuccessHandler("/default/loginSuccess");
	}


	@Autowired
	public void configureGlobal(AuthenticationManagerBuilder auth) throws Exception {
		auth.userDetailsService(customUserDetailsService).passwordEncoder(passwordEncoder);
	}

//	private Filter ssoFilter() {
//		CompositeFilter filter = new CompositeFilter();
//		List<Filter> filters = new ArrayList<>();
//		filters.add(ssoFilter(facebook(), "/login/facebook"));
//		filters.add(ssoFilter(github(), "/login/github"));
//		filter.setFilters(filters);
//		return filter;
//	}
//
//	private Filter ssoFilter(ClientResources client, String path) {
//		OAuth2ClientAuthenticationProcessingFilter filter = new OAuth2ClientAuthenticationProcessingFilter(path);
//		OAuth2RestTemplate template = new OAuth2RestTemplate(client.getClient(), oauth2ClientContext);
//		filter.setRestTemplate(template);
//		UserInfoTokenServices tokenServices = new UserInfoTokenServices(client.getResource().getUserInfoUri(),
//				client.getClient().getClientId());
//		tokenServices.setRestTemplate(template);
//		filter.setTokenServices(tokenServices);
//		return filter;
//	}

	/*
	class ClientResources {
		@NestedConfigurationProperty
		private AuthorizationCodeResourceDetails client = new AuthorizationCodeResourceDetails();
		@NestedConfigurationProperty
		private ResourceServerProperties resource = new ResourceServerProperties();

		public AuthorizationCodeResourceDetails getClient() {
			return client;
		}

		public ResourceServerProperties getResource() {
			return resource;
		}
	}
	*/

//	@Bean
//	@ConfigurationProperties("github")
//	public ClientResources github() {
//		return new ClientResources();
//	}
//
//	@Bean
//	@ConfigurationProperties("facebook")
//	public ClientResources facebook() {
//		return new ClientResources();
//	}
//
//	@Bean
//	public FilterRegistrationBean oauth2ClientFilterRegistration(OAuth2ClientContextFilter filter) {
//		FilterRegistrationBean registration = new FilterRegistrationBean();
//		registration.setFilter(filter);
//		registration.setOrder(-100);
//		return registration;
//	}
}