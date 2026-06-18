package com.neu.service.registration;

import java.sql.SQLException;
import java.util.List;
import java.util.Map;

import com.neu.dao.RegisterDao;

public class RegistrationRecordService {
	//得到已经挂号的患者信息
	public List<Map<String,String>> recordSelectData(String caseNumber,String realName){
		RegisterDao dao = new RegisterDao();
		List<Map<String,String>> registerList = null;
		try {
			if(caseNumber==null || caseNumber.length()==0) {
				if(realName==null || realName.length()==0) {
					registerList = dao.getRegisterByVisitState("1");

				}else {
					registerList = dao.getRegisterByRealName(realName,"1");

				}
			}else {
				if(realName==null || realName.length()==0) {
					registerList = dao.getRegisterByCaseNmber(caseNumber,"1");

				}else {
					registerList = dao.getRegisterByAllSearch(caseNumber,realName,"1");

				}
			}
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return registerList;
	}

	public int doRecord(String id) {
		int num = 0;
		try {
			num = new RegisterDao().doRecord(id);
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return num;
	}
}
