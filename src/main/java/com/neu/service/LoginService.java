package com.neu.service;

import java.sql.SQLException;
import java.util.Map;

import com.neu.dao.EmployeeDao;

public class LoginService {
	public Map<String,String> login(String userName,String password) {
		EmployeeDao emp = new EmployeeDao();
		Map<String,String> map = null;
		try {
			map = emp.login(userName, password);
		} catch (SQLException e) {
			System.err.println("数据库错误");
			e.printStackTrace();
		}
		return map;
	}
}
