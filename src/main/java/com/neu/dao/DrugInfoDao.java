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

public class DrugInfoDao {

	//数据加入到集合中的通用方法
	private void resultToList(ResultSet rs,List<Map<String,String>> drugList) throws SQLException {
		while(rs.next()) {
			Map<String,String> map = new HashMap<>();
			map.put("id", rs.getString("id"));
			map.put("drug_code", rs.getString("drug_code"));
			map.put("drug_name", rs.getString("drug_name"));
			map.put("drug_format", rs.getString("drug_format"));
			map.put("drug_unit", rs.getString("drug_unit"));
			map.put("manufacturer", rs.getString("manufacturer"));
			map.put("drug_dosage", rs.getString("drug_dosage"));
			map.put("drug_type", rs.getString("drug_type"));
			map.put("drug_price", rs.getString("drug_price"));
			map.put("mnemonic_code", rs.getString("mnemonic_code"));			
			drugList.add(map);
		}
	}
	
	public List<Map<String, String>> searchDrug() throws SQLException {
		List<Map<String,String>> drugList = new ArrayList<>();
		Connection con = DataBase.getConn();
		String sql = "select id,drug_code,drug_name,drug_format,drug_unit,manufacturer,drug_dosage,drug_type,drug_price,mnemonic_code "
				+ " from drug_info "
				+ " limit 0,100 ";
		PreparedStatement pred = con.prepareStatement(sql);
		ResultSet rs = pred.executeQuery();
		this.resultToList(rs, drugList);
		return drugList;
	}

	public List<Map<String, String>> searchDrugByName(String drugName) throws SQLException {
		List<Map<String,String>> drugList = new ArrayList<>();
		Connection con = DataBase.getConn();
		String sql = "select id,drug_code,drug_name,drug_format,drug_unit,manufacturer,drug_dosage,drug_type,drug_price,mnemonic_code "
				+ " from drug_info "
				+ " where drug_name = ? ";
		PreparedStatement pred = con.prepareStatement(sql);
		pred.setString(1, drugName);
		ResultSet rs = pred.executeQuery();
		this.resultToList(rs, drugList);
		return drugList;
	}

	public List<Map<String, String>> searchDrugByCodeAndName(String drugCode, String drugName) throws SQLException {
		List<Map<String,String>> drugList = new ArrayList<>();
		Connection con = DataBase.getConn();
		String sql = "select id,drug_code,drug_name,drug_format,drug_unit,manufacturer,drug_dosage,drug_type,drug_price,mnemonic_code "
				+ " from drug_info "
				+ " where drug_code = ? and drug_name = ?";
		PreparedStatement pred = con.prepareStatement(sql);
		pred.setString(1, drugCode);
		pred.setString(2, drugName);
		ResultSet rs = pred.executeQuery();
		this.resultToList(rs, drugList);
		return drugList;
	}

	public List<Map<String, String>> searchDrugByCode(String drugCode) throws SQLException {
		List<Map<String,String>> drugList = new ArrayList<>();
		Connection con = DataBase.getConn();
		String sql = "select id,drug_code,drug_name,drug_format,drug_unit,manufacturer,drug_dosage,drug_type,drug_price,mnemonic_code "
				+ " from drug_info "
				+ " where drug_code = ? ";
		PreparedStatement pred = con.prepareStatement(sql);
		pred.setString(1, drugCode);
		ResultSet rs = pred.executeQuery();
		this.resultToList(rs, drugList);
		return drugList;
	}
	
}
