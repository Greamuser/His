package com.neu.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import com.neu.utils.DataBase;

public class MedicalRecordDiseaseDao {

	public void delByMedicalAnddisease(String diseaseId, String medicalRecordId) throws SQLException {

		Connection con = DataBase.getConn();
		String sql = "delete from medical_record_disease "
				+ " where disease_id=? and medical_record_id=? ";
		PreparedStatement pred = con.prepareStatement(sql);
		pred.setString(1, diseaseId);
		pred.setString(2, medicalRecordId);
		int insertNum = pred.executeUpdate();
	}
	public void saveDiseaseTypeOne(String diseaseId, String medicalRecordId) throws SQLException {

		Connection con = DataBase.getConn();
		String sql = "insert into medical_record_disease(disease_id,medical_record_id,disease_type) "
				+ " value(?,?,1)";
		PreparedStatement pred = con.prepareStatement(sql);
		pred.setString(1, diseaseId);
		pred.setString(2, medicalRecordId);
		int insertNum = pred.executeUpdate();
	}
}
