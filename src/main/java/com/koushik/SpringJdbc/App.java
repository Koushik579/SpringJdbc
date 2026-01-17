package com.koushik.SpringJdbc;

import java.util.*;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.jdbc.core.JdbcTemplate;

import com.koushik.beans.Customers;
import com.koushik.mapper.CustomerMaper;
import com.koushik.resources.SpringConfig;

public class App {
	public static void main(String[] args) {
		String name = "Daljit";
		int age = 42;
		ApplicationContext context = 
				new AnnotationConfigApplicationContext(SpringConfig.class);
		JdbcTemplate jd = context.getBean(JdbcTemplate.class);
		
		//---------------Inert------------------------------------
		String insert = "insert into table1(tname,age) values(?,?)";
		int x = jd.update(insert, name, age);
		if (x > 0) {
			System.out.println("Insertion Complete");
			System.out.println("----------------------------------");
		} else {
			System.out.println("Un-Successful");
		}
		//--------------selection---------------------------------
		String select = "select * from table1";
		List<Customers> list = jd.query(select,new CustomerMaper());
		System.out.println("Name  ||  Age");
		System.out.println("------------------");
		for(Customers a : list) {
			System.out.println(a.getName()+"  ||  "+a.getAge());
			System.out.println("------------------");
		}
	}
}
