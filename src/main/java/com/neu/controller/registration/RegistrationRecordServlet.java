package com.neu.controller.registration;

import java.io.IOException;

import com.neu.controller.BaseServlet;
import com.neu.service.registration.RegistrationRecordService;
import com.neu.utils.Ajax;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
@WebServlet("/registration/RegistrationRecordServlet")
public class RegistrationRecordServlet  extends BaseServlet {
	private static final long serialVersionUID = 1L;


	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String action = this.getString("action", request);
		switch(action) {
		case "toDo":
			this.toDo(request, response);
			break;
		case "doRecord":
			this.doRecord(request, response);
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
		RegistrationRecordService recordService = new RegistrationRecordService();
		request.setAttribute("registerList", recordService.recordSelectData(caseNumber,realName));
		this.forward(this.prefix+"registration/registration_record.jsp",request,response);
	}
	private void doRecord(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String id = this.getString("id", request);
		int num = new RegistrationRecordService().doRecord(id);
		if(num == 1) {
			this.write(new Ajax(true, "成功"), response);
		}else {
			this.write(new Ajax(false, "失败"), response);
		}
		
	}
}
