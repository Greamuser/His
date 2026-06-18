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

public class EmployeeDao {
	public Map<String,String> login(String realName,String password) throws SQLException{
		Map<String,String> restMap = new HashMap<>();
		Connection conn = DataBase.getConn();
		String sql = "select id,realname "
				+ " from employee "
				+ " where realname=? and password=? and delmark=1";
		PreparedStatement pred =  conn.prepareStatement(sql);
		pred.setString(1, realName);
		pred.setString(2, password);
		ResultSet rs =  pred.executeQuery();
		if(rs.next()) {
			restMap.put("id", rs.getString("id"));
			restMap.put("realname", rs.getString("realname"));
		}
		return restMap;
	}
	public List<Map<String, Object>> getRegistDoctorList(String deptmentId, String registLevelId) throws SQLException {
		List<Map<String,Object>> registDoctorList = new ArrayList<>();
		Connection con = DataBase.getConn();
		String sql = "select employee.id as id,realname,scheduling_id,week_rule "
				+ " from employee ,scheduling"
				+ " where deptment_id=? and regist_level_id=? and employee.delmark=1 "
				+ " and employee.scheduling_id = scheduling.id";
		PreparedStatement pred = con.prepareStatement(sql);
		pred.setString(1, deptmentId);
		pred.setString(2, registLevelId);
		ResultSet rs = pred.executeQuery();
		while(rs.next()) {
			Map<String,Object> map = new HashMap<>();
			map.put("id", rs.getString("id"));
			map.put("realname", rs.getString("realname"));
			map.put("deptment_id", deptmentId);
			map.put("regist_level_id", registLevelId);
			map.put("scheduling_id", rs.getString("scheduling_id"));
			map.put("week_rule", rs.getString("week_rule"));
			registDoctorList.add(map);
		}
		return registDoctorList;
	}
}
