package com.servlet.employee;

import java.io.IOException;
import javax.servlet.ServletConfig;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class Employee
 */
public class Employee extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public Employee() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see Servlet#init(ServletConfig)
	 */
	public void init(ServletConfig config) throws ServletException {
		// TODO Auto-generated method stub
		System.out.println("in method init");
	}

	/**
	 * @see Servlet#destroy()
	 */
	public void destroy() {
		// TODO Auto-generated method stub
		System.out.println("in method init");
	}

	/**
	 * @see HttpServlet#service(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void service(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		System.out.println("in method Service");
		doPost(request,response);
	}

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
//		  String name=request.getParameter("name");  
//		  EmployeeDomain employeeDomain = EmpDao.getEmployeeById(name);
//		// TODO Auto-generated method stub
		  response.getWriter().append("<h1> Hello this is My First Servlet Program </h1>").append("<h1> Served at: </h1>").append("<h1>" + request.getContextPath() + "</h1>");
	    
	}
	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		//doGet(request, response);
		
		  String name=request.getParameter("name");  
	      String password=request.getParameter("password");  
	     String email=request.getParameter("email");  
	        String country=request.getParameter("country");  
	        
	        System.out.println("Name"+name);
	        System.out.println("password"+password);
	        System.out.println("email"+email);
	        System.out.println("country"+country);
	        
	        EmployeeDomain employeeDomain= new EmployeeDomain();
	        employeeDomain.setName(name);
	        employeeDomain.setPassword(password);
	        employeeDomain.setEmail(email);
	        employeeDomain.setCountry(country);
	        
	        employeeDomain.toString();
	        
	      //  EmpDao empDao= new EmpDao();
	        
	      int insertstatus=  EmpDao.save(employeeDomain);
	      
	      if(insertstatus==1)
	      {
	    	  response.getWriter().append("<h1>Data Inserted Successfully in the Employee Table</h1>");
	      }
	        
	      
	}

}
