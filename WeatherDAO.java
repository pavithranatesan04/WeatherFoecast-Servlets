package com.wipro.weather.dao;

import java.util.Date;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import com.wipro.weather.bean.WeatherBean;
import com.wipro.weather.util.DBUtil;

public class WeatherDAO {
	public String createForecast(WeatherBean weatherBean) {
		
		try {
			Connection conn = DBUtil.getDBConnection();
			String query = "INSERT INTO WEATHER_TBL VALUES(?,?,?,?,?,?,?)" ;
			PreparedStatement ps = conn.prepareStatement(query);
			ps.setString(1,  weatherBean.getReportId());
			ps.setString(2,  weatherBean.getLocation());
			
			java.sql.Date sqlDate = new java.sql.Date(weatherBean.getDate().getTime());
			
			ps.setDate(3,  sqlDate);
			ps.setInt(4,  weatherBean.getTemperature());
			ps.setInt(5,  weatherBean.getHumidity());
			ps.setString(6,  weatherBean.getWind());
			ps.setString(7,  weatherBean.getForecast());
			
			int rows = ps.executeUpdate();
			if(rows  >0) { return weatherBean.getReportId(); }
			
			ps.close();
			conn.close();
		}catch(Exception e) {
			e.printStackTrace();
		}
		return "FAIL" ;
		}

   
	public WeatherBean fetchForecast(String location, Date date) {
		WeatherBean wb = null;
		try {
			Connection conn = DBUtil.getDBConnection();
			PreparedStatement ps = conn.prepareStatement("select * from WEATHER_TBl where location=? and r_date=?");
			ps.setString(1, location);
            java.sql.Date sqlDate =new java.sql.Date(date.getTime());
            ps.setDate(2, sqlDate);
            ResultSet rs = ps.executeQuery();
            if(rs.next()) {
                wb = new WeatherBean();

                wb.setReportId(rs.getString("REPORTID"));
                wb.setLocation(rs.getString("LOCATION"));
               wb.setDate(rs.getDate("R_DATE"));
                wb.setTemperature(rs.getInt("TEMPERATURE"));
                wb.setHumidity(rs.getInt("HUMIDITY"));
                wb.setWind(rs.getString("WIND"));
                wb.setForecast(rs.getString("FORECAST"));
            }

        } catch(Exception e) {
            e.printStackTrace();
        }

        return wb;
		}


public String generateReportID(String location, Date date) {
    String reportId = null;
    try {
        Connection con = DBUtil.getDBConnection();
        PreparedStatement ps =con.prepareStatement("select WEATHER_SEQ.nextval from dual");
        ResultSet rs = ps.executeQuery();
        if(rs.next()) {
            int seq = rs.getInt(1);
            DateFormat format =new SimpleDateFormat("yyyyMMdd");
            String temp = format.format(date);
            String loc =location.substring(0, 2).toUpperCase();
            reportId = temp + loc +String.format("%02d", seq);
        }
    } catch(Exception e) {
        e.printStackTrace();
    }
    return reportId;
}
    public boolean reportExists(String location, Date date) {
    WeatherBean bean =fetchForecast(location, date);
    return bean != null;
    }
}
