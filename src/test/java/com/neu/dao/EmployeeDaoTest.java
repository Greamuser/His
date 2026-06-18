package com.neu.dao;

import java.sql.SQLException;
import java.util.Map;

import org.junit.Test;

public class EmployeeDaoTest {
	@Test
	public void loginTest() {
		EmployeeDao dao = new EmployeeDao();
		try {
			Map<String,String> map = dao.login("张三有", "123");
			System.out.print(map.get("id"));
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
}
