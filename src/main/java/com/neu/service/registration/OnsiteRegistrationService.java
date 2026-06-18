package com.neu.service.registration;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import com.neu.dao.DepartmentDao;
import com.neu.dao.EmployeeDao;
import com.neu.dao.RegistLevelDao;
import com.neu.dao.RegisterDao;

public class OnsiteRegistrationService {
	//挂号界面加载时，从数据库获取的数据
	//  - 部门列表、挂号级别表、病例号
	public void onsiteSelectData(HttpServletRequest request) {
		try {
			//部门列表
			List<Map<String, String>> deptList = new DepartmentDao().getDeptListByType("门诊");
			request.setAttribute("deptList", deptList);
			//挂号级别表
			List<Map<String,String>> registLevelList = new RegistLevelDao().getRegistLevelList();
			request.setAttribute("registLevelList", registLevelList);
			//病例号
			String caseNumber = new RegisterDao().getRegistCaseNumber();
			request.setAttribute("caseNumber", caseNumber);
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
	
	public Map<String, Object> getRegistLevelById(String id) throws SQLException {
		return new RegistLevelDao().getRegistLevelById(id);
	}
	//挂号界面,选择挂号科室时，从数据库获取出诊医生的挂号级别
	//根据医生的排班情况和当前的系统日期，进行比较，得到当天及午别出诊的医生列表
	public List<Map<String,Object>> onsiteSelectEmployee(String deptmentId, String registLevelId) {
		List<Map<String, Object>> docs = null;
		try {
			docs = this.getWorkDoctorList(deptmentId, registLevelId);
		}catch(SQLException e) {
			System.err.println("数据查询错误");
			e.printStackTrace();
		}
		return docs;
	}
	//根据医生的排班情况和当前的系统日期，进行比较，得到当天及午别出诊的医生列表
	private List<Map<String, Object>> getWorkDoctorList(String deptmentId, String registLevelId) throws SQLException{
		//根据部门名称和挂号级别，得到满足条件的医生列表
		List<Map<String, Object>> list = new EmployeeDao().getRegistDoctorList(deptmentId,registLevelId);
		//得到系统时间
		Calendar c = Calendar.getInstance();
		//获得从第几位截取医生的排班信息，从星期日作为字符串的第0位
		int ruleDay = (c.get(Calendar.DAY_OF_WEEK)-1)*2;
		//获得系统时间是上午还是下午（上午：0，下午：1）
		int amOrPm = c.get(Calendar.AM_PM);
//				String ampm = amOrPm == 0 ? "上午":"下午";
		//新创建一个List，保存符合条件的医生信息
		List<Map<String, Object>> docs = new ArrayList<>();
		//遍历获得的医生列表
		for(Map<String,Object> emp : list) {
			//得到排班规则
			String weekRule = (String)emp.get("week_rule");
			//是否上班
			char cc = weekRule.charAt(ruleDay + amOrPm);
			if(cc == '1') {
				docs.add(emp);
			}
		}
		return docs;
	}
	
	//得到挂号医生的已用号额
	public String getRegisterUsedNumber(String employee_id) {
		RegisterDao registerDao = new RegisterDao();
		String registerUsedNumber = "0";
		try {
			registerUsedNumber = registerDao.getRegisterUsedNumber(employee_id);			
		} catch (Exception e) {
			System.err.println("数据查询错误");
			e.printStackTrace();
		}
		return registerUsedNumber;
	}
	public Map<String, Object> getTotalNumber(String employee_id) {
		Map<String,Object> restMap = null;
		try {
			restMap = new RegistLevelDao().getRegistLevelById(employee_id);
		} catch (Exception e) {
			System.err.println("数据查询错误");
			e.printStackTrace();
		}		
		return restMap;
	}
	public void saveOnsiteRegistration(Map<String, String> map) {
		RegisterDao registerDao = new RegisterDao();
		try {
			registerDao.save(map);
		} catch (SQLException e) {
			System.err.println("数据保存错误");
			e.printStackTrace();
		}
	}
}
