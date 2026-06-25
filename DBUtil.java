package com.wipro.weather.util;
import java.sql.*;
import java.util.*;
public class DBUtil {
	public static Connection getDBConnection() throws Exception{
		Class.forName("oracle.jdbc.driver.OracleDriver");
		Connection con = DriverManager.getConnection(
				"jdbc:oracle:thin:@localhost:1521:xe" , "weatherproj" , "weatherproj");
				
		return con;
	}

}
