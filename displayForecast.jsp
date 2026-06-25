<%@page import="com.wipro.weather.bean.WeatherBean"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Forecast Details</title>
</head>
<body>

<%
WeatherBean bean =
    (WeatherBean)request.getAttribute("weatherBean");

if(bean == null)
{
%>

<h3>No matching records exists! Please try again!</h3>

<%
}
else
{
%>

<h2>Forecast Details</h2>

<table border="1">

<tr>
    <td>Report ID</td>
    <td><%=bean.getReportId()%></td>
</tr>

<tr>
    <td>Location</td>
    <td><%=bean.getLocation()%></td>
</tr>

<tr>
    <td>Date</td>
    <td><%=bean.getDate()%></td>
</tr>

<tr>
    <td>Temperature</td>
    <td><%=bean.getTemperature()%></td>
</tr>

<tr>
    <td>Humidity</td>
    <td><%=bean.getHumidity()%></td>
</tr>

<tr>
    <td>Wind</td>
    <td><%=bean.getWind()%></td>
</tr>

<tr>
    <td>Forecast</td>
    <td><%=bean.getForecast()%></td>
</tr>

</table>

<%
}
%>

</body>
</html>