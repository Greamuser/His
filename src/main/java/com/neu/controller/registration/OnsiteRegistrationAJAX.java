package com.neu.controller.registration;

import java.io.IOException;
import java.util.List;
import java.util.Map;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.neu.controller.BaseServlet;
import com.neu.service.registration.OnsiteRegistrationService;
import com.neu.utils.Ajax;

//门诊挂号AJAX
@WebServlet("/registration/OnsiteRegistrationAJAX")
public class OnsiteRegistrationAJAX extends BaseServlet{
	private static final long serialVersionUID = 1L;
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String action = this.getString("action", request);
		try {
			switch (action) {
			case "getEmployee":
				getEmployee(request, response);
				break;
			case "getRegistUsedNumber":
				getRegistUsedNumber(request, response);
				break;
			case "getTotalNumber":
				getTotalNumber(request,response);
				break;
			default:
			}
		} catch (Exception e) {
			e.printStackTrace();
			this.write(new Ajax(false, "出现错误"+e.getMessage()), response);
		}
	}
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doGet(request, response);
	}
	//ajax方法，得到出诊医生
	private void getEmployee(HttpServletRequest request, HttpServletResponse response) {
		String deptment_id = this.getString("deptment_id", request);
		String regist_level_id = this.getString("regist_level_id", request);
		OnsiteRegistrationService onsiteRegistrationService = new OnsiteRegistrationService();
		List<Map<String,Object>> registLevelList = onsiteRegistrationService.onsiteSelectEmployee(deptment_id,regist_level_id);
		this.write(registLevelList, response);
	}
	//ajax方法，得到挂号医生已用号额
	private void getRegistUsedNumber(HttpServletRequest request, HttpServletResponse response) {
		String employee_id = this.getString("employee_id", request);
		OnsiteRegistrationService onsiteRegistrationService = new OnsiteRegistrationService();
		String registerUsedNumber =  onsiteRegistrationService.getRegisterUsedNumber(employee_id);
		this.write(registerUsedNumber, response);
	}
	//ajax方法，根据医生级别得到总号额，挂号费
	private void getTotalNumber(HttpServletRequest request, HttpServletResponse response) {
		String employee_id = this.getString("regist_level_id", request);
		OnsiteRegistrationService onsiteRegistrationService = new OnsiteRegistrationService();
		Map<String,Object> restList =  onsiteRegistrationService.getTotalNumber(employee_id);
		this.write(restList, response);
	}
}
