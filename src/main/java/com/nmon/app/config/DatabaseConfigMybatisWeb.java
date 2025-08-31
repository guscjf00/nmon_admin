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
@MapperScan(value= {"com.nmon.app.base.mapper", "com.nmon.app.web.mapper"}, sqlSessionFactoryRef="webSqlSessionFactory")
@EnableTransactionManagement
public class DatabaseConfigMybatisWeb {
	
	/*
	@Bean(name = "webDataSource")
    @ConfigurationProperties(prefix = "datasource.web")

    public DataSource webDataSource() {
        return DataSourceBuilder.create().build();
    }
    */

    @Bean(name = "webSqlSessionFactory")
    public SqlSessionFactory webSqlSessionFactory(@Qualifier("webDataSource") DataSource webDataSource, ApplicationContext applicationContext) throws Exception {
        SqlSessionFactoryBean sqlSessionFactoryBean = new SqlSessionFactoryBean();
        sqlSessionFactoryBean.setDataSource(webDataSource);
        sqlSessionFactoryBean.setMapperLocations(applicationContext.getResources("classpath:mapper/web/*.xml"));
        sqlSessionFactoryBean.setTypeAliasesPackage("com.nmon.app.web.entity");
        return sqlSessionFactoryBean.getObject();
    }

    @Bean(name = "webSqlSessionTemplate")
    public SqlSessionTemplate webSqlSessionTemplate(SqlSessionFactory webSqlSessionFactory) throws Exception {

        return new SqlSessionTemplate(webSqlSessionFactory);
    }
}
