package com.neu.controller.physician;

import java.io.IOException;
import java.sql.SQLException;
import java.util.Map;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.neu.controller.BaseServlet;
import com.neu.service.physician.HomeMedicalRecordService;
import com.neu.service.physician.PhysicianPatientService;
@WebServlet("/physician/HomeMedicalRecordServlet")
public class HomeMedicalRecordServlet  extends BaseServlet {
	private static final long serialVersionUID = 1L;


	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String action = this.getString("action", request);
		switch(action) {
		case "toDo":
			this.toDo(request, response);
			break;
		case "toDel":
			this.toDel(request,response);
			break;
		case "toAddDisease":
			this.toAddDisease(request, response);
			break;
		case "searchDisease":
			this.searchDisease(request, response);
			break;
		case "addDisease":
			this.addDisease(request, response);
			break;
		case "toSave":
			this.toSave(request, response);
			break;
		default:
		}
		
	}
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doGet(request, response);
	}
	private void toDo(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		new HomeMedicalRecordService().toDoHomeMedical(this.getString("registerId", request),request);
		this.forward(this.prefix+"physician/home_medical_record.jsp",request,response);
	}
	private void toDel(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{
		new HomeMedicalRecordService().toDelHomeMedical(this.getString("diseaseId", request),this.getString("medicalRecordId", request),request);
		this.toDo(request, response);
	}
	private void toAddDisease(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{
//		new HomeMedicalRecordService().toAddDisease(this.getString("medicalRecordId", request),request);
		this.forward(this.prefix+"physician/home_medical_record/add_disease.jsp",request,response);
	}
	private void searchDisease(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{
		String diseaseCode = this.getString("disease_code", request);
		String diseaseName = this.getString("disease_name", request);
//		String medicalRecordId = (String)request.getSession().getAttribute("medicalRecordId");
		HomeMedicalRecordService homeMedicalRecordService = new HomeMedicalRecordService();
		request.setAttribute("diseaseList", homeMedicalRecordService.searchDisease(diseaseCode,diseaseName,request));
		this.forward(this.prefix+"physician/home_medical_record/add_disease.jsp",request,response);
	}
	private void addDisease(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{
//		new HomeMedicalRecordService().toAddDisease(this.getString("medicalRecordId", request),request);
		String[] diseaseIds = request.getParameterValues("diseaseIds");
		HomeMedicalRecordService homeMedicalRecordService = new HomeMedicalRecordService();
		homeMedicalRecordService.saveDisease(diseaseIds, request);
				
		this.toDo(request,response);
	}
	private void toSave(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{
		new HomeMedicalRecordService().addMedicalRecord(request);
		
		String registerId = this.getString("registerId", request);
		this.redirect(request.getContextPath() + "/physician/WritePrescriptionServlet?action=toDo&registerId=" + registerId, response);
	}
}
