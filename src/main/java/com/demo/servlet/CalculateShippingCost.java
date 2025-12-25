package com.demo.servlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;


import com.demo.beans.Product;
import com.demo.dao.ProductDao;
import com.demo.dao.ProductDaoImpl;



/**
 * Servlet implementation class CalculateShippingCost
 */
@WebServlet("/CalculateShippingCost")
public class CalculateShippingCost extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		PrintWriter out=null;
		try {
			 out = response.getWriter();
		} catch (IOException e) {
			System.out.println(e.getMessage());
		}
		
		
		HttpSession session = request.getSession();
		response.setContentType("text/html");
		double sum=0.0;
		String[] ProductIds = request.getParameterValues("checkedProducts");
		for(String s : ProductIds) {
		//System.out.println(s);
		}
		//RequestDispatcher rd=request.getRequestDispatcher("orders.jsp");
		//rd.forward(request, response);
		}
	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
	   doPost(request,response);
		
		
	}
}


