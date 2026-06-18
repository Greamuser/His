package com.neu.controller.registration;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.neu.controller.BaseServlet;
import com.neu.service.registration.OnsiteRegistrationService;
//门诊挂号
@WebServlet("/registration/OnsiteRegistrationServlet")
public class OnsiteRegistrationServlet extends BaseServlet{

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String action = request.getParameter("action");
		switch(action) {
		case "toDo":
			this.toDo(request, response);
			break;
		case "save":
			this.save(request, response);
			break;
		default:
		}
	}

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		this.doGet(request, response);
	}
	private void toDo(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		new OnsiteRegistrationService().onsiteSelectData(request);
		this.forword(this.prefix +"registration/onsite_registration.jsp",request,response);
	}
	private void save(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		Map<String,String> map = new HashMap<>();
		map.put("case_number", request.getParameter("case_number"));
		map.put("real_name", request.getParameter("real_name"));
		map.put("gender", request.getParameter("gender"));
		map.put("age", request.getParameter("age"));
		map.put("age_type", request.getParameter("age_type"));
		map.put("birthday", request.getParameter("birthday"));
		map.put("card_number", request.getParameter("card_number"));
		map.put("home_address", request.getParameter("home_address"));
		map.put("settle_id", request.getParameter("settle_id"));
		map.put("visit_date", request.getParameter("visit_date"));
		map.put("register_noon", request.getParameter("register_noon"));
		map.put("deptment_id", request.getParameter("deptment_id"));
		map.put("regist_level_id", request.getParameter("regist_level_id"));
		map.put("register_employee", request.getParameter("register_employee"));
		map.put("total_number", request.getParameter("total_number"));
		map.put("used_number", request.getParameter("used_number"));
		map.put("is_book", request.getParameter("is_book"));
		map.put("regist_money", request.getParameter("regist_money"));
		map.put("regist_method", request.getParameter("regist_method"));
		OnsiteRegistrationService onsiteRegistration = new OnsiteRegistrationService();
		onsiteRegistration.saveOnsiteRegistration(map);
		this.redirect("OnsiteRegistrationServlet?action=toDo", response);
	}
}
