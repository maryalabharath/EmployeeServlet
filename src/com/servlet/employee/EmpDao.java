package com.servlet.employee;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import org.postgresql.jdbc2.ArrayAssistantRegistry;

public class EmpDao {

	public static Connection getConnection(){  
        Connection con=null;  
        try{  
            Class.forName("org.postgresql.Driver");  
            con=DriverManager.getConnection("jdbc:postgresql://localhost:5432/testdb","postgres","pgadmin");  
        }catch(Exception e){System.out.println(e);}  
        return con;  
    } 
	
	  public static int save(EmployeeDomain e)
	  {  
	        int status=0;  
	        try{  
	            Connection con= EmpDao.getConnection();  
	            PreparedStatement ps=con.prepareStatement(  
	                         "insert into emp(name1,password1,email,country) values (?,?,?,?)");  
	            ps.setString(1,e.getName());  
	            ps.setString(2,e.getPassword());  
	            ps.setString(3,e.getEmail());  
	            ps.setString(4,e.getCountry());  
	              
	            status = ps.executeUpdate();  
	              
	            con.close();  
	        }catch(Exception ex){ex.printStackTrace();}  
	          
	        return status;  
	    }  
	  
	  
	  public static EmployeeDomain getEmployeeByName(String name){  
		  EmployeeDomain e=new EmployeeDomain();  
	          
	        try{  
	            Connection con= EmpDao.getConnection();  
	            PreparedStatement ps = con.prepareStatement("select * from emp where name1=?");  
	            ps.setString(1,"Shiva" );  
	            ResultSet rs = ps.executeQuery();  
	            if(rs.next()){ 
	                e.setName(rs.getString(1));  
	                e.setPassword(rs.getString(2));  
	                e.setEmail(rs.getString(3));  
	                e.setCountry(rs.getString(4));  
	            }  
	            con.close();  
	        }catch(Exception ex){ex.printStackTrace();}  
	          
	        return e;  
	    }  
	  
	  
	  public static List<EmployeeDomain> getAllEmployeeDetails()
	  {
		  List<EmployeeDomain> liEmployeeDomains = new ArrayList<>();
				  
	//	 List<EmployeeDomain>  
		  try{  
	            Connection con= EmpDao.getConnection();  
	            PreparedStatement ps = con.prepareStatement("select * from emp");  
	            ResultSet rs = ps.executeQuery();  
	            while(rs.next()){ 
	            	EmployeeDomain e=new EmployeeDomain();  
	                e.setName(rs.getString(1));  
	                e.setPassword(rs.getString(2));  
	                e.setEmail(rs.getString(3));  
	                e.setCountry(rs.getString(4));  
	                liEmployeeDomains.add(e);
	                
	            }  
	            con.close();  
	        }catch(Exception ex){ex.printStackTrace();}  
		  return liEmployeeDomains;  
	  }
	  
	  // variable = single 
	  //object = single
	  //Data structure = to store multiple variable/objects
	  //Array,Array,vector, Collections - to store multiple objects 
	
}
