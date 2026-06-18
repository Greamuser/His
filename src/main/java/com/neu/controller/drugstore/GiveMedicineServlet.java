package com.neu.controller.drugstore;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.neu.controller.BaseServlet;
import com.neu.service.drugstore.GiveMedicineService;
@WebServlet("/drugstore/GiveMedicineServlet")
public class GiveMedicineServlet  extends BaseServlet {
	private static final long serialVersionUID = 1L;


	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String action = this.getString("action", request);
		switch(action) {
		case "toDo":
			this.toDo(request, response);
			break;
		case "showDrug":
			this.showDrug(request, response);
			break;
		case "giveDrug":
			this.giveDrug(request, response);
			break;
		default:
		}
	}
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doGet(request, response);
	}
	private void toDo(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		new GiveMedicineService().toDoGiveMedicine(request);
		this.forward(this.prefix+"drugstore/give_medicine.jsp",request,response);
	}
	private void showDrug(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String registerId = this.getString("registerId", request);
		new GiveMedicineService().showDrug(registerId,request);
		this.toDo(request, response);
	}
	private void giveDrug(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String prescriptionDrugId = this.getString("prescriptionDrugId", request);
		String registerId = this.getString("registerId", request);
		GiveMedicineService giveMedicineService = new GiveMedicineService();
		giveMedicineService.giveDrug(prescriptionDrugId);
		
		giveMedicineService.showDrug(registerId,request);
		this.toDo(request, response);
	}
}
