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

public class DiseaseDao {
	//数据加入到集合中的通用方法
	private void resultToList(ResultSet rs,List<Map<String,String>> registerList) throws SQLException {
		while(rs.next()) {
			Map<String,String> map = new HashMap<>();
			map.put("id", rs.getString("id"));
			map.put("disease_code", rs.getString("disease_code"));
			map.put("disease_name", rs.getString("disease_name"));
			map.put("diseaseICD", rs.getString("diseaseICD"));
			map.put("disease_category", rs.getString("disease_category"));
			registerList.add(map);
		}
	}
	public List<Map<String, String>> getDiseaseByMedicalRecordId(String id) throws SQLException {
		List<Map<String,String>> diseaseList = new ArrayList<>();
		Connection con = DataBase.getConn();
		String sql = "select id ,disease_code,disease_name,diseaseICD,disease_category "
				+ " from disease "
				+ " where id in ( "
				+ " select disease_id from medical_record_disease where medical_record_id=?)";
		PreparedStatement pred = con.prepareStatement(sql);
		pred.setString(1, id);
		ResultSet rs = pred.executeQuery();
		this.resultToList(rs, diseaseList);
		return diseaseList;
	}
	public List<Map<String, String>> searchDiseaseByCodeAndName(String diseaseCode,String diseaseName) throws SQLException {
		List<Map<String,String>> diseaseList = new ArrayList<>();
		Connection con = DataBase.getConn();
		String sql = "select id ,disease_code,disease_name,diseaseICD,disease_category "
				+ " from disease "
				+ " where disease_code=? and disease_name=?";
		PreparedStatement pred = con.prepareStatement(sql);
		pred.setString(1, diseaseCode);
		pred.setString(2, diseaseName);
		ResultSet rs = pred.executeQuery();
		this.resultToList(rs, diseaseList);
		return diseaseList;
	}
	public List<Map<String, String>> searchDiseaseByCode(String diseaseCode) throws SQLException {
		List<Map<String,String>> diseaseList = new ArrayList<>();
		Connection con = DataBase.getConn();
		String sql = "select id ,disease_code,disease_name,diseaseICD,disease_category "
				+ " from disease "
				+ " where disease_code=? ";
		PreparedStatement pred = con.prepareStatement(sql);
		pred.setString(1, diseaseCode);
		ResultSet rs = pred.executeQuery();
		this.resultToList(rs, diseaseList);
		return diseaseList;
	}
	public List<Map<String, String>> searchDiseaseByName(String diseaseName) throws SQLException {
		List<Map<String,String>> diseaseList = new ArrayList<>();
		Connection con = DataBase.getConn();
		String sql = "select id ,disease_code,disease_name,diseaseICD,disease_category "
				+ " from disease "
				+ " where disease_name=?";
		PreparedStatement pred = con.prepareStatement(sql);
		pred.setString(1, diseaseName);
		ResultSet rs = pred.executeQuery();
		this.resultToList(rs, diseaseList);
		return diseaseList;
	}
	public List<Map<String, String>> searchDisease() throws SQLException {
		List<Map<String,String>> diseaseList = new ArrayList<>();
		Connection con = DataBase.getConn();
		String sql = "select id ,disease_code,disease_name,diseaseICD,disease_category "
				+ " from disease limit 0 , 100";
		PreparedStatement pred = con.prepareStatement(sql);
		ResultSet rs = pred.executeQuery();
		this.resultToList(rs, diseaseList);
		return diseaseList;
	}
}
