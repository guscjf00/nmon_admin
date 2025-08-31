package com.nmon.app.config;

import javax.sql.DataSource;

import org.apache.ibatis.session.SqlSessionFactory;
import org.mybatis.spring.SqlSessionFactoryBean;
import org.mybatis.spring.SqlSessionTemplate;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.jdbc.DataSourceBuilder;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.transaction.annotation.EnableTransactionManagement;

@Configuration
@MapperScan(value= {"com.nmon.app.base.mapper", "com.nmon.app.job.mapper"}, sqlSessionFactoryRef="jobSqlSessionFactory")
@EnableTransactionManagement
public class DatabaseConfigMybatisJob {
	
	/*
	@Bean(name = "jobDataSource")
    @ConfigurationProperties(prefix = "datasource.job")

    public DataSource jobDataSource() {
        return DataSourceBuilder.create().build();
    }
    */

    @Bean(name = "jobSqlSessionFactory")
    public SqlSessionFactory jobSqlSessionFactory(@Qualifier("jobDataSource") DataSource jobDataSource, ApplicationContext applicationContext) throws Exception {
        SqlSessionFactoryBean sqlSessionFactoryBean = new SqlSessionFactoryBean();
        sqlSessionFactoryBean.setDataSource(jobDataSource);
        sqlSessionFactoryBean.setMapperLocations(applicationContext.getResources("classpath:mapper/job/*.xml"));
        sqlSessionFactoryBean.setTypeAliasesPackage("com.nmon.app.job.entity");
        return sqlSessionFactoryBean.getObject();
    }

    @Bean(name = "jobSqlSessionTemplate")
    public SqlSessionTemplate jobSqlSessionTemplate(SqlSessionFactory jobSqlSessionFactory) throws Exception {

        return new SqlSessionTemplate(jobSqlSessionFactory);
    }
}
