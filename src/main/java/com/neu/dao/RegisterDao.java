package com.neu.dao;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.neu.utils.DataBase;

public class RegisterDao {
	//挂号界面，调用存储过程产生的随机数，作为病例号的编号
	public String getRegistCaseNumber() throws SQLException {
		String caseNumber = "";
		Connection con = DataBase.getConn();
		String sql = "{ ? = call get_regist_case_number()}";
		CallableStatement pred = con.prepareCall(sql);
		pred.registerOutParameter(1, Types.VARCHAR);
		pred.execute();
		caseNumber = pred.getString(1);
		return caseNumber;
	}
	//挂号界面，得到看诊医生已用号额的数据
	public String getRegisterUsedNumber(String employee_id) throws SQLException{
		String registerUsedNumber = "0";
		Connection con = DataBase.getConn();
		String sql = "select count(*) as register_used_number "
				+ " from register "
				+ " where visit_date between concat(curdate(),' 00:00:00') "
				+ " and concat(curdate(),' 23:59:59') "
				+ "	and employee_id = ? "
				+ " and visit_state!=4 ";
		PreparedStatement pred = con.prepareStatement(sql);
		pred.setString(1, employee_id);
		ResultSet rs = pred.executeQuery();
		while(rs.next()) {
			registerUsedNumber = rs.getString("register_used_number");
		}
		return registerUsedNumber;
	}
	//挂号的患者的数据加入到集合中的通用方法
	private void resultToList(ResultSet rs,List<Map<String,String>> registerList) throws SQLException {
		while(rs.next()) {
			Map<String,String> map = new HashMap<>();
			map.put("id", rs.getString("id"));
			map.put("case_number", rs.getString("case_number"));
			map.put("real_name", rs.getString("real_name"));
			map.put("gender", rs.getString("gender"));
			map.put("age", rs.getString("age"));
			map.put("age_type", rs.getString("age_type"));
			map.put("birthday", rs.getString("birthday"));
			map.put("card_number", rs.getString("card_number"));
			map.put("home_address", rs.getString("home_address"));
			map.put("settle_id", rs.getString("settle_category_id"));
			map.put("visit_date", rs.getString("visit_date"));
			map.put("register_noon", rs.getString("noon"));
			map.put("deptment_id", rs.getString("deptment_id"));
			map.put("regist_level_id", rs.getString("regist_level_id"));
			map.put("register_employee", rs.getString("employee_id"));
			map.put("is_book", rs.getString("is_book"));
			map.put("regist_money", rs.getString("regist_money"));
			map.put("regist_method", rs.getString("regist_method"));
			registerList.add(map);
		}
	}
	//发药界面，得到当天患者的数据
	public List<Map<String,String>> getRegisterByVistiState() throws SQLException{
		List<Map<String,String>> registerList = new ArrayList<>();
		Connection con = DataBase.getConn();
		String sql = "select id,"
				+ "case_number,real_name,gender,age,age_type,"
				+ "birthday,card_number,home_address,settle_category_id,visit_date,"
				+ "noon,deptment_id,regist_level_id,employee_id,is_book,"
				+ "regist_money,regist_method,visit_state "
				+ " from register "
				+ " where date(visit_date)=CURDATE() "
				+ " order by id desc";
		PreparedStatement pred = con.prepareStatement(sql);
		ResultSet rs = pred.executeQuery();
		this.resultToList(rs, registerList);
		return registerList;
	}
	//退号界面，得到已经挂号的患者的数据
	public List<Map<String,String>> getRegisterByVisitState(String visitState) throws SQLException{
		List<Map<String,String>> registerList = new ArrayList<>();
		Connection con = DataBase.getConn();
		String sql = "select id,"
				+ "case_number,real_name,gender,age,age_type,"
				+ "birthday,card_number,home_address,settle_category_id,visit_date,"
				+ "noon,deptment_id,regist_level_id,employee_id,is_book,"
				+ "regist_money,regist_method,visit_state "
				+ " from register "
				+ " where visit_state=? "
				+ " and date(visit_date)=CURDATE() "
				+ " order by id desc";
		PreparedStatement pred = con.prepareStatement(sql);
		pred.setString(1, visitState);
		ResultSet rs = pred.executeQuery();
		this.resultToList(rs, registerList);
		return registerList;
	}
	//退号界面，病例号搜索得到已经挂号的患者的数据
	public List<Map<String,String>> getRegisterByCaseNmber(String caseNumber,String visitState) throws SQLException{
		List<Map<String,String>> registerList = new ArrayList<>();
		Connection con = DataBase.getConn();
		String sql = "select id,"
				+ "case_number,real_name,gender,age,age_type,"
				+ "birthday,card_number,home_address,settle_category_id,visit_date,"
				+ "noon,deptment_id,regist_level_id,employee_id,is_book,"
				+ "regist_money,regist_method,visit_state "
				+ " from register "
				+ " where visit_state=? "
				+ " and case_number=? "
				+ " and date(visit_date)=CURDATE() "
				+ " order by id desc";
		PreparedStatement pred = con.prepareStatement(sql);
		pred.setString(1, visitState);
		pred.setString(2, caseNumber);		
		ResultSet rs = pred.executeQuery();
		this.resultToList(rs, registerList);
		return registerList;
	}
	//退号界面，患者姓名搜索得到已经挂号的患者的数据
	public List<Map<String,String>> getRegisterByRealName(String realName,String visitState) throws SQLException{
		List<Map<String,String>> registerList = new ArrayList<>();
		Connection con = DataBase.getConn();
		String sql = "select id,"
				+ "case_number,real_name,gender,age,age_type,"
				+ "birthday,card_number,home_address,settle_category_id,visit_date,"
				+ "noon,deptment_id,regist_level_id,employee_id,is_book,"
				+ "regist_money,regist_method,visit_state "
				+ " from register "
				+ " where visit_state=? "
				+ " and real_name=? "
				+ " and date(visit_date)=CURDATE() "
				+ " order by id desc";
		PreparedStatement pred = con.prepareStatement(sql);
		pred.setString(1, visitState);
		pred.setString(2, realName);		
		ResultSet rs = pred.executeQuery();
		this.resultToList(rs, registerList);
		return registerList;
	}
	//退号界面，病例号和患者姓名搜索得到已经挂号的患者的数据
	public List<Map<String,String>> getRegisterByAllSearch(String caseNumber,String realName,String visitState) throws SQLException{
		List<Map<String,String>> registerList = new ArrayList<>();
		Connection con = DataBase.getConn();
		String sql = "select id,"
				+ "case_number,real_name,gender,age,age_type,"
				+ "birthday,card_number,home_address,settle_category_id,visit_date,"
				+ "noon,deptment_id,regist_level_id,employee_id,is_book,"
				+ "regist_money,regist_method,visit_state "
				+ " from register "
				+ " where visit_state=? "
				+ " and case_number=? "
				+ " and real_name=? "
				+ " and date(visit_date)=CURDATE() "
				+ " order by id desc";
		PreparedStatement pred = con.prepareStatement(sql);
		pred.setString(1, visitState);
		pred.setString(2, caseNumber);
		pred.setString(3, realName);		
		ResultSet rs = pred.executeQuery();
		this.resultToList(rs, registerList);
		return registerList;
	}
	//医生看诊界面，得到已经挂号的患者的数据
	public List<Map<String,String>> getRegisterByVisitStateEmployeeId(String visitState,String employeeId) throws SQLException{
		List<Map<String,String>> registerList = new ArrayList<>();
		Connection con = DataBase.getConn();
		String sql = "select id,"
				+ "case_number,real_name,gender,age,age_type,"
				+ "birthday,card_number,home_address,settle_category_id,visit_date,"
				+ "noon,deptment_id,regist_level_id,employee_id,is_book,"
				+ "regist_money,regist_method,visit_state "
				+ " from register "
				+ " where visit_state=? "
				+ " and employee_id=? "
				+ " and date(visit_date)=CURDATE() "
				+ " order by id desc";
		PreparedStatement pred = con.prepareStatement(sql);
		pred.setString(1, visitState);
		pred.setString(2, employeeId);
		ResultSet rs = pred.executeQuery();
		this.resultToList(rs, registerList);
		return registerList;
	}
	//医生看诊界面，病例号搜索得到已经挂号的患者的数据
	public List<Map<String,String>> getRegisterByCaseNmberEmployeeId(String caseNumber,String visitState,String employeeId) throws SQLException{
		List<Map<String,String>> registerList = new ArrayList<>();
		Connection con = DataBase.getConn();
		String sql = "select id,"
				+ "case_number,real_name,gender,age,age_type,"
				+ "birthday,card_number,home_address,settle_category_id,visit_date,"
				+ "noon,deptment_id,regist_level_id,employee_id,is_book,"
				+ "regist_money,regist_method,visit_state "
				+ " from register "
				+ " where visit_state=? "
				+ " and case_number=? "
				+ " and employee_id=? "
				+ " and date(visit_date)=CURDATE() "
				+ " order by id desc";
		PreparedStatement pred = con.prepareStatement(sql);
		pred.setString(1, visitState);
		pred.setString(2, caseNumber);
		pred.setString(3, employeeId);
		ResultSet rs = pred.executeQuery();
		this.resultToList(rs, registerList);
		return registerList;
	}
	//医生看诊界面，患者姓名搜索得到已经挂号的患者的数据
	public List<Map<String,String>> getRegisterByRealNameEmployeeId(String realName,String visitState,String employeeId) throws SQLException{
		List<Map<String,String>> registerList = new ArrayList<>();
		Connection con = DataBase.getConn();
		String sql = "select id,"
				+ "case_number,real_name,gender,age,age_type,"
				+ "birthday,card_number,home_address,settle_category_id,visit_date,"
				+ "noon,deptment_id,regist_level_id,employee_id,is_book,"
				+ "regist_money,regist_method,visit_state "
				+ " from register "
				+ " where visit_state=? "
				+ " and real_name=? "
				+ " and employee_id=? "
				+ " and date(visit_date)=CURDATE() "
				+ " order by id desc";
		PreparedStatement pred = con.prepareStatement(sql);
		pred.setString(1, visitState);
		pred.setString(2, realName);
		pred.setString(3, employeeId);
		ResultSet rs = pred.executeQuery();
		this.resultToList(rs, registerList);
		return registerList;
	}
	//医生看诊界面，病例号和患者姓名搜索得到已经挂号的患者的数据
	public List<Map<String,String>> getRegisterByAllSearchEmployeeId(String caseNumber,String realName,String visitState,String employeeId) throws SQLException{
		List<Map<String,String>> registerList = new ArrayList<>();
		Connection con = DataBase.getConn();
		String sql = "select id,"
				+ "case_number,real_name,gender,age,age_type,"
				+ "birthday,card_number,home_address,settle_category_id,visit_date,"
				+ "noon,deptment_id,regist_level_id,employee_id,is_book,"
				+ "regist_money,regist_method,visit_state "
				+ " from register "
				+ " where visit_state=? "
				+ " and case_number=? "
				+ " and real_name=? "
				+ " and employee_id=? "
				+ " and date(visit_date)=CURDATE() "
				+ " order by id desc";
		PreparedStatement pred = con.prepareStatement(sql);
		pred.setString(1, visitState);
		pred.setString(2, caseNumber);
		pred.setString(3, realName);
		pred.setString(4, employeeId);	
		ResultSet rs = pred.executeQuery();
		this.resultToList(rs, registerList);
		return registerList;
	}
	//根据患者病例id得到患者病例信息
	public Map<String,String> getRegisterById(String id) throws SQLException {
		List<Map<String,String>> registerList = new ArrayList<>();
		Connection con = DataBase.getConn();
		String sql = "select id,"
				+ "case_number,real_name,gender,age,age_type,"
				+ "birthday,card_number,home_address,settle_category_id,visit_date,"
				+ "noon,deptment_id,regist_level_id,employee_id,is_book,"
				+ "regist_money,regist_method,visit_state "
				+ " from register "
				+ " where id=? ";
		PreparedStatement pred = con.prepareStatement(sql);
		pred.setString(1, id);
		ResultSet rs = pred.executeQuery();
		this.resultToList(rs, registerList);
		return registerList.get(0);
	}
	//保存挂号信息
	public void save(Map<String, String> map) throws SQLException {
		Connection con = DataBase.getConn();
		String sql = "insert into register("
				+ "case_number,real_name,gender,age,age_type,"
				+ "birthday,card_number,home_address,settle_category_id,visit_date,"
				+ "noon,deptment_id,regist_level_id,employee_id,is_book,"
				+ "regist_money,regist_method,visit_state) "
				+ " values(?,?,?,?,?,?,?,?,?,?, ?,?,?,?,?,?,?,1) ";
		PreparedStatement pred = con.prepareStatement(sql);
		pred.setString(1, map.get("case_number"));
		pred.setString(2, map.get("real_name"));
		pred.setString(3, map.get("gender"));
		pred.setString(4, map.get("age"));
		pred.setString(5, map.get("age_type"));
		pred.setString(6, map.get("birthday"));
		pred.setString(7, map.get("card_number"));
		pred.setString(8, map.get("home_address"));
		pred.setString(9, map.get("settle_id"));
		pred.setString(10, map.get("visit_date"));
		pred.setString(11, map.get("register_noon"));
		pred.setString(12, map.get("deptment_id"));
		pred.setString(13, map.get("regist_level_id"));
		pred.setString(14, map.get("register_employee"));
		pred.setString(15, map.get("is_book"));
		pred.setString(16, map.get("regist_money"));
		pred.setString(17, map.get("regist_method"));
		pred.executeUpdate();
		pred.close();
	}
	public int doRecord(String id) throws SQLException {
		Connection con = DataBase.getConn();
		String sql = "update register "
				+ " set visit_state=4 "
				+ " where id=? ";
		PreparedStatement pred = con.prepareStatement(sql);
		pred.setString(1, id);
		return pred.executeUpdate();
	}
}
