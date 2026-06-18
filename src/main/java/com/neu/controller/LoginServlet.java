package com.neu.controller;

import java.io.IOException;
import java.util.Map;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.neu.service.LoginService;

@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

    public LoginServlet() {

    }

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		response.setHeader("Content-Type","text/html;charset=utf-8");
		String userName = request.getParameter("userName");
		String password = request.getParameter("password");
		LoginService service = new LoginService();
		Map<String,String> restMap = service.login(userName, password);
		if(restMap.size()>0) {
			HttpSession session = request.getSession();
			session.setAttribute("realname", restMap.get("realname"));
			session.setAttribute("id", restMap.get("id"));
			response.sendRedirect("registration/OnsiteRegistrationServlet?action=toDo");
		}else {
			request.setAttribute("loginErrMessage", "用户名或密码错误！");
			request.getRequestDispatcher("index.jsp").forward(request, response);
		}
//		response.getWriter().append("用户输入的用户名为：").append(userName+"<br>密码为："+password);
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

		doGet(request, response);
	}

}
