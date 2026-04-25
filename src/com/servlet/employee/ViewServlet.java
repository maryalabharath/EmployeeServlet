package com.servlet.employee;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class ViewServlet
 */
public class ViewServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public ViewServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		  response.getWriter().append("Served at: ").append(request.getContextPath());
		  String name=request.getParameter("name");  
		//  EmployeeDomain employeeDomain = EmpDao.getEmployeeByName(name);
		  List<EmployeeDomain> employeeDomain = EmpDao.getAllEmployeeDetails();
		// TODO Auto-generated method stub
		//  response.getWriter().append("<h1> Hello this is My First Servlet Program </h1>").append("<h1> Served at: </h1>").append("<h1>" + employeeDomain.toString() + "</h1>");
		  response.setContentType("text/html");  
	       PrintWriter out=response.getWriter();  
		  
		  out.print("<table border='1' width='100%'");  
	      out.print("<tr><th>Name</th><th>Password</th><th>Email</th><th>Country</th> <th>Edit</th><th>Delete</th></tr>");  
	        for(EmployeeDomain e:employeeDomain){  
	         out.print("<tr><td>"+e.getName()+"</td><td>"+e.getPassword()+"</td> <td>"+e.getEmail()+"</td><td>"+e.getCountry()+"</td><td><a href='EditServlet?id="+e.getId()+"'>edit</a></td><td><a href='DeleteServlet?id="+e.getId()+"'>delete</a></td></tr>");  
	        }  
	        out.print("</table>");  
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
