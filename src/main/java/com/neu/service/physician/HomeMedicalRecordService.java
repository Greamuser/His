package com.neu.service.physician;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import com.neu.dao.DiseaseDao;
import com.neu.dao.MedicalRecordDao;
import com.neu.dao.MedicalRecordDiseaseDao;
import com.neu.dao.RegisterDao;

public class HomeMedicalRecordService {
	//转到病例首页，查询患者id的患者信息，患者疾病信息
	public void toDoHomeMedical(String registerId,HttpServletRequest request) {		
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
			Map<String,String> register = new RegisterDao().getRegisterById(registerId);
			request.getSession().setAttribute("register", register);
			//根据患者信息查询患者病例，如果不存在则创建患者病例
			Map<String,String> medicalRecord = new MedicalRecordDao().getMedicalByRegisterId(registerId);
			String medicalRecordId = medicalRecord.get("id");
			if(medicalRecord.size()==0) {
				medicalRecordId = new MedicalRecordDao().insertNewMedicalRecord(registerId);
				request.getSession().setAttribute("medicalRecordId", medicalRecordId);
			}else {
				request.getSession().setAttribute("medicalRecordId",medicalRecordId );
				request.getSession().setAttribute("medicalRecord",medicalRecord );
			}
			
			//根据患者病例id得到患者疾病信息
			List<Map<String,String>> diseaseList = new ArrayList<>();
			diseaseList = new DiseaseDao().getDiseaseByMedicalRecordId(medicalRecordId);
			request.setAttribute("diseaseList", diseaseList);
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	public void toDelHomeMedical(String diseaseId, String medicalRecordId, HttpServletRequest request) {
		try {
			new MedicalRecordDiseaseDao().delByMedicalAnddisease(diseaseId,medicalRecordId);
			//根据患者病例id得到患者疾病信息
			List<Map<String,String>> diseaseList = new ArrayList<>();
			diseaseList = new DiseaseDao().getDiseaseByMedicalRecordId(medicalRecordId);
			request.setAttribute("diseaseList", diseaseList);
		} catch (SQLException e) {
			e.printStackTrace();
		}		
	}

	public void toAddDisease(String string, HttpServletRequest request) {
		
	}
	public List<Map<String,String>> searchDisease(String diseaseCode,String diseaseName, HttpServletRequest request) {
		DiseaseDao dao = new DiseaseDao();
		List<Map<String,String>> diseaseList = null;
		try {
			if(diseaseCode==null || diseaseCode.length()==0) {
				if(diseaseName==null || diseaseName.length()==0) {
					diseaseList = dao.searchDisease();

				}else {
					diseaseList = dao.searchDiseaseByName(diseaseName);

				}
			}else {
				if(diseaseName==null || diseaseName.length()==0) {
					diseaseList = dao.searchDiseaseByCode(diseaseCode);

				}else {
					diseaseList = dao.searchDiseaseByCodeAndName(diseaseCode, diseaseName);

				}
			}
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return diseaseList;
	}

	public void saveDisease(String[] diseaseIds, HttpServletRequest request) {
		Object str = request.getSession().getAttribute("medicalRecordId");
		String medicalRecordId = "";
		if(str == null) {					
			return;
		}else {
			medicalRecordId = (String)str;
		}
		MedicalRecordDiseaseDao dao = new MedicalRecordDiseaseDao();
		if(diseaseIds!=null) {
			for(int i=0;i<diseaseIds.length;i++) {
				try {
					dao.saveDiseaseTypeOne(diseaseIds[i],medicalRecordId);
				} catch (SQLException e) {
					e.printStackTrace();
				}
			}			
		}
	}

	public void addMedicalRecord(HttpServletRequest request) {
		Object str = request.getSession().getAttribute("medicalRecordId");
		String medicalRecordId = "";
		if(str == null) {					
			return;
		}else {
			medicalRecordId = (String)str;
		}
		Map<String,String> map = new HashMap<>();
		map.put("id", medicalRecordId);
		map.put("readme", request.getParameter("readme"));
		map.put("present", request.getParameter("present"));
		map.put("present_treat", request.getParameter("present_treat"));
		map.put("history", request.getParameter("history"));
		map.put("allergy", request.getParameter("allergy"));
		map.put("physique", request.getParameter("physique"));
		try {
			new MedicalRecordDao().updateById(map);
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
}
