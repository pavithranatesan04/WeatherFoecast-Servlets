package com.wipro.weather.servlets;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import com.wipro.weather.bean.WeatherBean;
import com.wipro.weather.service.Administrator;
@WebServlet("/MainServlet")
public class MainServlet extends HttpServlet {
    public String addForecast(HttpServletRequest request) {
        try {
            WeatherBean bean = new WeatherBean();
            bean.setLocation(request.getParameter("location"));
            Date date =new SimpleDateFormat("yyyy-MM-dd").parse(request.getParameter("date"));
            bean.setDate(date);
            bean.setTemperature(Integer.parseInt(request.getParameter("temperature")));
            bean.setHumidity(Integer.parseInt(request.getParameter("humidity")));
            bean.setWind(request.getParameter("wind"));
            bean.setForecast(request.getParameter("forecast"));
            Administrator admin =new Administrator();
            return admin.addForecast(bean);
        } catch(Exception e) {
            return "FAIL";
        }
    }
    public WeatherBean viewForecast(HttpServletRequest request) {
        try {
            String location =request.getParameter("location");
            Date date =new SimpleDateFormat("yyyy-MM-dd").parse(request.getParameter("date"));
            Administrator admin =new Administrator();
            return admin.viewForecast(location, date);
        } catch(Exception e) {
            return null;
        }
    }
    @Override
    protected void doPost(HttpServletRequest request,HttpServletResponse response)throws ServletException, IOException {
        String operation =request.getParameter("operation");
        if("newForecast".equals(operation)) {
            String result = addForecast(request);
            if(result.equals("FAIL") ||result.equals("INVALID INPUT")) {
                response.sendRedirect("error.html");
            }
            else {
                response.sendRedirect("success.html");
            }
        }
        else if("viewForecast".equals(operation)) {
            WeatherBean bean =viewForecast(request);
            if(bean == null) {
                request.setAttribute( "message", "No matching records exists! Please try again!");
                RequestDispatcher rd =request.getRequestDispatcher("displayForecast.jsp");
                rd.forward(request, response);
            }else {
                request.setAttribute("weatherBean",bean);
                RequestDispatcher rd =request.getRequestDispatcher("displayForecast.jsp");
                rd.forward(request, response);
            }
        }
    }
}