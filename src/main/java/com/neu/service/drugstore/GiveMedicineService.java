package com.neu.service.drugstore;

import java.sql.SQLException;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import com.neu.dao.PrescriptionDao;
import com.neu.dao.RegisterDao;

public class GiveMedicineService {
	public void toDoGiveMedicine(HttpServletRequest request) {
		try {
			List<Map<String,String>> registerList = new RegisterDao().getRegisterByVistiState();
			request.setAttribute("registerList", registerList);
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	public void showDrug(String registerId, HttpServletRequest request) {
		try {
			List<Map<String,String>> drugList = new PrescriptionDao().getPrescriptionByRegisterId(registerId);
			request.setAttribute("drugList", drugList);
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	public void giveDrug(String prescriptionDrugId) {
		try {
			new PrescriptionDao().updateStateByRegisterId(prescriptionDrugId);
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
}
