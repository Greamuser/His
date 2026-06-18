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

public class PrescriptionDao {

	public List<Map<String, String>> getPrescriptionByRegisterId(String registerId) throws SQLException {
		List<Map<String,String>> prescriptionList = new ArrayList<>();
		Connection con = DataBase.getConn();
		String sql = "select prescription.id as id,register_id,drug_id,drug_usage,drug_number,creation_time,drug_state,"
				+ " drug_code,drug_name,drug_format,drug_unit,manufacturer,drug_dosage,drug_type,drug_price,mnemonic_code "
				+ " from prescription,drug_info "
				+ " where prescription.drug_id = drug_info.id "
				+ " and register_id = ? "
				+ " and date(creation_time)=CURDATE() ";
		PreparedStatement pred = con.prepareStatement(sql);
		pred.setString(1, registerId);
		ResultSet rs = pred.executeQuery();
		this.resultToList(rs, prescriptionList);
		return prescriptionList;
	}
	private void resultToList(ResultSet rs,List<Map<String,String>> prescriptionList) throws SQLException {
		while(rs.next()) {
			Map<String,String> map = new HashMap<>();
			map.put("id", rs.getString("id"));
			map.put("register_id", rs.getString("register_id"));
			map.put("drug_id", rs.getString("drug_id"));
			map.put("drug_usage", rs.getString("drug_usage"));
			map.put("drug_number", rs.getString("drug_number"));
			map.put("creation_time", rs.getString("creation_time"));
			map.put("drug_state", rs.getString("drug_state"));
			map.put("drug_code", rs.getString("drug_code"));
			map.put("drug_name", rs.getString("drug_name"));
			map.put("drug_format", rs.getString("drug_format"));
			map.put("drug_unit", rs.getString("drug_unit"));
			map.put("manufacturer", rs.getString("manufacturer"));
			map.put("drug_dosage", rs.getString("drug_dosage"));
			map.put("drug_type", rs.getString("drug_type"));
			map.put("drug_price", rs.getString("drug_price"));
			map.put("mnemonic_code", rs.getString("mnemonic_code"));
			
			prescriptionList.add(map);
		}
	}
	public int getDrugByDrugAndRegister(String drug_id, String register_id) throws SQLException {
		Connection con = DataBase.getConn();
		String sql = "select id"
				+ " from prescription "
				+ " where drug_id = ? "
				+ " and register_id = ? "
				+ " and date(creation_time)=CURDATE() ";
		PreparedStatement pred = con.prepareStatement(sql);
		pred.setString(1, drug_id);
		pred.setString(2, register_id);
		ResultSet rs = pred.executeQuery();
		if(rs.next()) {
			return 1;
		}else {
			return 0;
		}
	}
	public void saveDrugTypeOne(String drug_id, String register_id) throws SQLException {
		Connection con = DataBase.getConn();
		String sql = "insert into prescription(drug_id,register_id,drug_number,creation_time) "
				+ " value(?,?,1,now())";
		PreparedStatement pred = con.prepareStatement(sql);
		pred.setString(1, drug_id);
		pred.setString(2, register_id);
		int insertNum = pred.executeUpdate();
	}
	public void delPrescriptionById(String prescriptionId) throws SQLException{
		Connection con = DataBase.getConn();
		String sql = "delete from prescription "
				+ " where id=? ";
		PreparedStatement pred = con.prepareStatement(sql);
		pred.setString(1, prescriptionId);
		int insertNum = pred.executeUpdate();
	}
	public void updateById(String id, String drug_usage, String drug_number)  throws SQLException {
		Connection con = DataBase.getConn();
		String sql = "update prescription set "
				+ " drug_usage=?,drug_number=?,drug_state='已开立'"
				+ " where id=? ";
		PreparedStatement pred = con.prepareStatement(sql);		
		pred.setString(1, drug_usage);
		pred.setString(2, drug_number);
		pred.setString(3, id);
		pred.executeUpdate();
	}
	public void updateStateByRegisterId(String prescriptionDrugId) throws SQLException {
		Connection con = DataBase.getConn();
		String sql = "update prescription set "
				+ " drug_state='已发药' "
				+ " where id=? ";
		PreparedStatement pred = con.prepareStatement(sql);		
		pred.setString(1, prescriptionDrugId);
		pred.executeUpdate();
	}
}
