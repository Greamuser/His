package com.neu.controller.physician;

import java.io.IOException;

import com.neu.controller.BaseServlet;
import com.neu.service.physician.PhysicianPatientService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
@WebServlet("/physician/PhysicianPatientServlet")
public class PhysicianPatientServlet  extends BaseServlet {
	private static final long serialVersionUID = 1L;


	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String action = this.getString("action", request);
		switch(action) {
		case "toDo":
			this.toDo(request, response);
			break;
		default:
		
		}
	}
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doGet(request, response);
	}
	private void toDo(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String caseNumber = this.getString("case_number", request);
		String realName = this.getString("real_name", request);
		String employeeId = (String)request.getSession().getAttribute("id");
		PhysicianPatientService recordService = new PhysicianPatientService();
		request.setAttribute("patientList", recordService.patientSelectData(caseNumber,realName,employeeId));
		this.forward(this.prefix+"physician/physician_patient.jsp",request,response);
	}
}
