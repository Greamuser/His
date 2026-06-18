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

public class RegistLevelDao {

	public List<Map<String, String>> getRegistLevelList() throws SQLException {
		List<Map<String,String>> registLevelList = new ArrayList<>();
		Connection conn = DataBase.getConn();
		String sql = "select id,regist_code,regist_name,regist_fee,regist_quota "
				+ " from regist_level "
				+ " where delmark=1 "
				+ " order by sequence_no ";
		PreparedStatement pred = conn.prepareStatement(sql);
		ResultSet rs = pred.executeQuery();
		while(rs.next()) {
			Map<String,String> map = new HashMap<>();
			map.put("id", rs.getString("id"));
			map.put("regist_code", rs.getString("regist_code"));
			map.put("regist_name", rs.getString("regist_name"));
			map.put("regist_fee", rs.getString("regist_fee"));
			map.put("regist_quota", rs.getString("regist_quota"));
			registLevelList.add(map);
		}
		return registLevelList;
	}
	//根据id查询挂号级别信息
	public Map<String, Object> getRegistLevelById(String id) throws SQLException {
		Map<String,Object> map = new HashMap<>();
		Connection conn = DataBase.getConn();
		String sql = "select id,regist_code,regist_name,regist_fee,regist_quota "
				+ " from regist_level "
				+ " where id=? ";
		PreparedStatement pred = conn.prepareStatement(sql);
		pred.setString(1, id);
		ResultSet rs = pred.executeQuery();
		if(rs.next()) {			
			map.put("id", rs.getString("id"));
			map.put("regist_code", rs.getString("regist_code"));
			map.put("regist_name", rs.getString("regist_name"));
			map.put("regist_fee", rs.getString("regist_fee"));
			map.put("regist_quota", rs.getString("regist_quota"));

		}
		return map;
	}

}
