package com.neu.controller;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.alibaba.fastjson.JSON;

public class BaseServlet extends HttpServlet{
	
	protected static final String prefix = "/WEB-INF/view/";
	
	public void forword(String url,HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		request.getRequestDispatcher(url).forward(request, response);
	}
	public String getString(String name,HttpServletRequest request) {
		return request.getParameter(name);
	}
	//直接转json写出去
	public void write(Object o,HttpServletResponse response) {
		PrintWriter out = null;
		response.setCharacterEncoding("UTF-8");
		response.setContentType("text/html;charset=utf-8");
		try {
			out = response.getWriter();
			out.print(JSON.toJSON(o));
			out.flush();
		} catch (IOException e) {
			e.printStackTrace();
		} finally {
			if(out != null) {
				out.close();
			}
		}
	}
    public void forward(String url, HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.getRequestDispatcher(url).forward(request, response);
    }

    public void redirect(String url, HttpServletResponse response) throws IOException {
        response.sendRedirect(url);
    }
}
