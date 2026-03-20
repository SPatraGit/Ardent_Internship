package com.sb.JdbcTemplate_1;

import javax.sql.DataSource;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.datasource.DriverManagerDataSource;

@Configuration
public class AppConfig {

	@Bean
	public DriverManagerDataSource mydata() {
		DriverManagerDataSource ds = new DriverManagerDataSource();
		ds.setDriverClassName("com.mysql.cj.jdbc.Driver");
		ds.setUrl("jdbc:mysql://localhost:3306/spring_jdbc_db");
		ds.setUsername("root");
		ds.setPassword("Spatra#2005");
		
		return ds;
	}

	@Bean
	public JdbcTemplate getdata()
	{
		JdbcTemplate jt = new JdbcTemplate();
		jt.setDataSource(mydata());
		return jt;
	}
}