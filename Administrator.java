package com.wipro.weather.service;
import java.util.Date;
import com.wipro.weather.bean.WeatherBean;
import com.wipro.weather.dao.WeatherDAO;
import com.wipro.weather.util.InvalidInputException;

public class Administrator {
    public String addForecast(WeatherBean weatherBean) {
        try {
            if(weatherBean == null ||weatherBean.getLocation() == null ||weatherBean.getDate() == null) {
                throw new InvalidInputException();
            }
            if(weatherBean.getLocation().length() < 2) return "INVALID LOCATION";
            Date today = new Date();
            if(!weatherBean.getDate().after(today))
                return "INVALID DATE";
            WeatherDAO dao = new WeatherDAO();
            if(dao.reportExists(weatherBean.getLocation(),weatherBean.getDate())) {
                return "ALREADY EXISTS";
            }
            String reportId =dao.generateReportID(weatherBean.getLocation(),weatherBean.getDate());
            weatherBean.setReportId(reportId);
            return dao.createForecast(weatherBean);
        }
        catch(InvalidInputException e) {
            return e.toString().toUpperCase();
        }
    }
    public WeatherBean viewForecast(String location,Date date) {
        WeatherDAO dao = new WeatherDAO();
        return dao.fetchForecast(location, date);
    }
}