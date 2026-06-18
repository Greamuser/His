package com.neu.service.physician;

import java.sql.SQLException;
import java.util.List;
import java.util.Map;

import com.neu.dao.RegisterDao;

public class PhysicianPatientService {
	//得到医生已经挂号的患者信息
	public Object patientSelectData(String caseNumber, String realName, String employeeId) {
		RegisterDao dao = new RegisterDao();
		List<Map<String,String>> registerList = null;
		try {
			if(caseNumber==null || caseNumber.length()==0) {
				if(realName==null || realName.length()==0) {
					registerList = dao.getRegisterByVisitStateEmployeeId("1",employeeId);

				}else {
					registerList = dao.getRegisterByRealNameEmployeeId(realName,"1",employeeId);

				}
			}else {
				if(realName==null || realName.length()==0) {
					registerList = dao.getRegisterByCaseNmberEmployeeId(caseNumber,"1",employeeId);

				}else {
					registerList = dao.getRegisterByAllSearchEmployeeId(caseNumber,realName,"1",employeeId);

				}
			}
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return registerList;
	}

}
