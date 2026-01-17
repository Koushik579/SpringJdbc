package com.koushik.resources;

import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.datasource.DriverManagerDataSource;

@Configuration
public class SpringConfig {
	@Bean
	public DriverManagerDataSource getSource() {
		DriverManagerDataSource dm = new DriverManagerDataSource();
		dm.setDriverClassName("org.postgresql.Driver");
		dm.setUrl("jdbc:postgresql://localhost:5432/kk1");
		dm.setPassword("admin");
		dm.setUsername("koushik");
		return dm;
	}
	@Bean
	public JdbcTemplate setSource() {
		JdbcTemplate jd = new JdbcTemplate();
		jd.setDataSource(getSource());
		return jd;
	}

}
