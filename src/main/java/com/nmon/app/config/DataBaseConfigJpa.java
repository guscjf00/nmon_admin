package com.nmon.app.config;

import java.util.HashMap;
import java.util.Map;

import javax.sql.DataSource;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.jdbc.DataSourceBuilder;
import org.springframework.boot.orm.jpa.EntityManagerFactoryBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.orm.jpa.JpaTransactionManager;
import org.springframework.orm.jpa.LocalContainerEntityManagerFactoryBean;
import org.springframework.transaction.PlatformTransactionManager;

@Configuration
public class DataBaseConfigJpa {
  private static final String DEFAULT_NAMING_STRATEGY
      = "org.springframework.boot.orm.jpa.hibernate.SpringNamingStrategy";

  @Bean
  @Primary
  @ConfigurationProperties(prefix = "datasource.job")
  public DataSource jobDataSource() {
    return DataSourceBuilder.create().build();
  }

  @Primary
  @Bean(name = "jobEntityManagerFactory")
  public LocalContainerEntityManagerFactoryBean jobEntityManagerFactory(
      EntityManagerFactoryBuilder builder) {

    Map<String, String> propertiesHashMap = new HashMap<>();
    propertiesHashMap.put("hibernate.ejb.naming_strategy",DEFAULT_NAMING_STRATEGY);

    return builder.dataSource(jobDataSource())
      // entity 위치
      .packages("com.nmon.app.base.entity", "com.nmon.app.job.entity")
      .properties(propertiesHashMap)
      .build();
  }
  
  @Primary
  @Bean(name = "jobTransactionManager")
  PlatformTransactionManager jobTransactionManager(
      EntityManagerFactoryBuilder builder) {
    return new JpaTransactionManager(jobEntityManagerFactory(builder).getObject());
  }

  @Configuration
  @EnableJpaRepositories(
	  // repository 위치
      basePackages= {"com.nmon.app.base.repository", "com.nmon.app.job.repository"},
      entityManagerFactoryRef = "jobEntityManagerFactory",
      transactionManagerRef = "jobTransactionManager")
  static class DbJobJpaRepositoriesConfig {
  }

  // ------------------------------------
  @Bean
  @ConfigurationProperties(prefix = "datasource.web")
  public DataSource webDataSource() {
    return DataSourceBuilder.create().build();
  }

  @Bean(name = "webEntityManagerFactory")
  public LocalContainerEntityManagerFactoryBean webEntityManagerFactory(
      EntityManagerFactoryBuilder builder) {

    return builder.dataSource(webDataSource())
    	.packages("com.nmon.app.web.entity")
        .build();
  }

  @Bean(name = "webTransactionManager")
  @Primary
  PlatformTransactionManager webTransactionManager(
      EntityManagerFactoryBuilder builder) {
   return new JpaTransactionManager(webEntityManagerFactory(builder).getObject());
  }
  
  @Configuration
  @EnableJpaRepositories(
      basePackages= {"com.nmon.app.web.repository", "com.nmon.app.web.repository"},
      entityManagerFactoryRef = "webEntityManagerFactory",
      transactionManagerRef = "webTransactionManager")
  static class DbWebJpaRepositoriesConfig {
  }
}