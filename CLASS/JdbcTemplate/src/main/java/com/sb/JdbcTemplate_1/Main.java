package com.sb.JdbcTemplate_1;

import java.util.List;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.jdbc.core.JdbcTemplate;

public class Main {
	public static void main(String[] args) {
	ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);
	JdbcTemplate jt = (JdbcTemplate)context.getBean("getdata");
	
//	int id = 1;
//	String name = "Snehasis";
//	String email = "bubai@gmail.com";
//	
//	String query = "insert into user values(?, ?, ?)";
//	
//	int count = jt.update(query, id, name, email );
//	if(count > 0) {
//		System.out.println("Insert Succeccfully");
//	}else {
//		System.out.println("Insert not Succeccfully");
//	}
	
	
	String query1 = "select*from user";
	UserRowMapper sr;
	List<User> li=jt.query(query1, new UserRowMapper());
	for(User u :li) {
		System.out.println("id = "+u.getId());
		System.out.println("name = "+u.getName());
		System.out.println("email = "+u.getEmail());
	}
	
	}
}