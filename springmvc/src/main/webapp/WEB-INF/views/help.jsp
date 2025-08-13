<%@page import="java.util.Date"%>
<%@page import="java.time.LocalDateTime"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<h1>this is help page</h1>

<%
String helpline=(String)request.getAttribute("helpline");
Integer number=(Integer) request.getAttribute("no");
LocalDateTime time=(LocalDateTime)request.getAttribute("time");
Date date=(Date)request.getAttribute("date");
%>

<h1>Help:<%=helpline %></h1>
<h1>Help No:<%=number %></h1>
<h1>Date and time:<%=time %></h1>

<h1>Date::<%=date %></h1>
<hr>

</body>
</html>