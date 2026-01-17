package com.koushik.mapper;

import java.sql.ResultSet;

import java.sql.SQLException;

import org.springframework.jdbc.core.RowMapper;

import com.koushik.beans.Customers;


public class CustomerMaper implements RowMapper<Customers>{

	@Override
	public Customers mapRow(ResultSet rs, int rowNum) throws SQLException {
		Customers c = new Customers();
		c.setName(rs.getString("tname"));
		c.setAge(rs.getInt("age"));
		return c;
	}	
}
