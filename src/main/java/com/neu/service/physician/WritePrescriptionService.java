package com.neu.service.physician;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import com.neu.dao.DrugInfoDao;
import com.neu.dao.PrescriptionDao;
import com.neu.dao.RegisterDao;

public class WritePrescriptionService {

	public void toWritePrescription(String registerId, HttpServletRequest request) {
		
		try {
			if(registerId==null || registerId.length()==0) {
				Object map = request.getSession().getAttribute("register");
				if(map == null) {					
					return;
				}else {
					registerId = ((Map<String,String>)map).get("id");
				}				
			}
			//患者信息
			Map<String, String> register = new RegisterDao().getRegisterById(registerId);
			request.getSession().setAttribute("register", register);
			
			//根据患者病例id得到患者处方信息
			List<Map<String,String>> prescriptionList = new ArrayList<>();
			prescriptionList = new PrescriptionDao().getPrescriptionByRegisterId(registerId);
			request.setAttribute("prescriptionList", prescriptionList);
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
	}

	public Object searchDrug(String drugCode, String drugName, HttpServletRequest request) {
		DrugInfoDao dao = new DrugInfoDao();
		List<Map<String,String>> drugList = null;
		try {
			if(drugCode==null || drugCode.length()==0) {
				if(drugName==null || drugName.length()==0) {
					drugList = dao.searchDrug();

				}else {
					drugList = dao.searchDrugByName(drugName);

				}
			}else {
				if(drugName==null || drugName.length()==0) {
					drugList = dao.searchDrugByCode(drugCode);

				}else {
					drugList = dao.searchDrugByCodeAndName(drugCode, drugName);

				}
			}
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return drugList;
	}

	public void saveDrug(String[] drugIds, HttpServletRequest request) {
		try {
			String registerId = "";
			Object map = request.getSession().getAttribute("register");
			if(map == null) {					
				return;
			}else {
				registerId = ((Map<String,String>)map).get("id");
			}				
			
			PrescriptionDao dao = new PrescriptionDao();
			if(drugIds!=null) {
				for(int i=0;i<drugIds.length;i++) {					
					//如果处方中存在药品，不在处方中重复增加该药品
					int num = dao.getDrugByDrugAndRegister(drugIds[i],registerId);
					if(num == 0) {
						dao.saveDrugTypeOne(drugIds[i],registerId);
					}			
				}			
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	public void toDelDrug(String prescriptionId) {
		try {
			new PrescriptionDao().delPrescriptionById(prescriptionId);
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	public void addPrescription(HttpServletRequest request) {
		String[] ids = request.getParameterValues("id");
		String[] drug_usage = request.getParameterValues("drug_usage");
		String[] drug_number = request.getParameterValues("drug_number");
		PrescriptionDao dao = new PrescriptionDao();
		if(ids!=null) {
			for(int i=0;i<ids.length;i++) {
				try {
					dao.updateById(ids[i],drug_usage[i],drug_number[i]);
				} catch (SQLException e) {
					e.printStackTrace();
				}
			}
		}
	}
}
