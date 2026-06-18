package com.neu.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.HashMap;
import java.util.Map;

import com.neu.utils.DataBase;

public class MedicalRecordDao {

	public String insertNewMedicalRecord(String registerId) throws SQLException {
		String medicalRecordId = "0";
		Connection con = DataBase.getConn();
		String sql = "insert into medical_record(register_id) values(?) ";
		PreparedStatement pred = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
		pred.setString(1, registerId);
		int insertNum = pred.executeUpdate();
		if(insertNum > 0) {
			ResultSet generatedKeys = pred.getGeneratedKeys();
			if(generatedKeys.next()) {
				medicalRecordId = generatedKeys.getString(1);
			}
		}
		return medicalRecordId;
	}

	public Map<String, String> getMedicalByRegisterId(String registerId) throws SQLException {
		Map<String,String> medicalRecord = new HashMap<>();
		Connection con = DataBase.getConn();
		String sql = "select id,"
				+ "register_id,readme,present,present_treat,history,"
				+ "allergy,physique,proposal,careful,diagnosis,cure "
				+ " from medical_record "
				+ " where register_id=? ";
		PreparedStatement pred = con.prepareStatement(sql);
		pred.setString(1, registerId);
		ResultSet rs = pred.executeQuery();
		if(rs.next()) {
			medicalRecord.put("id", rs.getString("id"));
			medicalRecord.put("register_id", rs.getString("register_id"));
			medicalRecord.put("readme", rs.getString("readme"));
			medicalRecord.put("present", rs.getString("present"));
			medicalRecord.put("present_treat", rs.getString("present_treat"));
			medicalRecord.put("history", rs.getString("history"));
			medicalRecord.put("allergy", rs.getString("allergy"));
			medicalRecord.put("physique", rs.getString("physique"));
			medicalRecord.put("proposal", rs.getString("proposal"));
			medicalRecord.put("careful", rs.getString("careful"));
			medicalRecord.put("diagnosis", rs.getString("diagnosis"));
			medicalRecord.put("cure", rs.getString("cure"));
		}
		return medicalRecord;
	}

	public void updateById(Map<String, String> map) throws SQLException {
		Connection con = DataBase.getConn();
		String sql = "update medical_record set "
				+ " readme=?,present=?,present_treat=?, "
				+ " history=?,allergy=?,physique=? "
				+ " where id=? ";
		PreparedStatement pred = con.prepareStatement(sql);
		pred.setString(1, map.get("readme"));
		pred.setString(2, map.get("present"));
		pred.setString(3, map.get("present_treat"));
		pred.setString(4, map.get("history"));
		pred.setString(5, map.get("allergy"));
		pred.setString(6, map.get("physique"));
		pred.setString(7, map.get("id"));
		pred.executeUpdate();
	}

}
