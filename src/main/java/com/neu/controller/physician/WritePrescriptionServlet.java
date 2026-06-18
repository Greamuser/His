package com.neu.controller.physician;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.neu.controller.BaseServlet;
import com.neu.service.physician.WritePrescriptionService;
@WebServlet("/physician/WritePrescriptionServlet")
public class WritePrescriptionServlet  extends BaseServlet {
	private static final long serialVersionUID = 1L;


	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String action = this.getString("action", request);
		switch(action) {
		case "toDo":
			this.toDo(request, response);
			break;
		case "toAddDrug":
			this.toAddDrug(request, response);
			break;
		case "searchDrug":
			this.searchDrug(request, response);
			break;
		case "addDrug":
			this.addDrug(request, response);
			break;
		case "toDel":
			this.toDel(request,response);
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
		new WritePrescriptionService().toWritePrescription(this.getString("registerId", request),request);
		this.forward(this.prefix+"physician/write_prescription.jsp",request,response);
	}
	private void toAddDrug(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

		this.forward(this.prefix+"physician/write_prescription/add_drugs.jsp",request,response);
	}
	private void searchDrug(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String drugCode = this.getString("drug_code", request);
		String drugName = this.getString("drug_name", request);
		WritePrescriptionService writePrescriptionService = new WritePrescriptionService();
		request.setAttribute("drugList", writePrescriptionService.searchDrug(drugCode,drugName,request));
		
		this.forward(this.prefix+"physician/write_prescription/add_drugs.jsp",request,response);
	}
	private void addDrug(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{

		String[] drugIds = request.getParameterValues("drugIds");
		WritePrescriptionService writePrescriptionService = new WritePrescriptionService();
		writePrescriptionService.saveDrug(drugIds, request);
				
		this.toDo(request,response);
	}
	private void toDel(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{
		new WritePrescriptionService().toDelDrug(this.getString("prescriptionId", request));
		this.toDo(request, response);
	}
	private void toSave(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{
		new WritePrescriptionService().addPrescription(request);
		
		String registerId = this.getString("registerId", request);
		this.redirect(request.getContextPath() + "/physician/WritePrescriptionServlet?action=toDo&registerId=" + registerId, response);
	}
}
