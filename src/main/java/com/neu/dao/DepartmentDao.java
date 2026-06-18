package com.neu.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.neu.utils.DataBase;

public class DepartmentDao {
	//挂号界面，查询部门表中类型是门诊的科室
	public List<Map<String,String>> getDeptListByType(String deptType) throws SQLException {
		List<Map<String,String>> deptList = new ArrayList<>();
		Connection conn = DataBase.getConn();
		String sql = "select id,dept_code,dept_name,dept_type "
				+ " from department "
				+ " where delmark=1 and dept_type=?";
		PreparedStatement pred = conn.prepareStatement(sql);
		pred.setString(1, deptType);
		ResultSet rs = pred.executeQuery();
		while(rs.next()) {
			Map<String,String> map = new HashMap<>();
			map.put("id", rs.getString("id"));
			map.put("dept_code", rs.getString("dept_code"));
			map.put("dept_name", rs.getString("dept_name"));
			map.put("dept_type", rs.getString("dept_type"));
			deptList.add(map);
		}
		return deptList;
	}
}
