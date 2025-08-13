<%@page import="org.apache.jasper.tagplugins.jstl.core.ForEach"%>
<%@page import="java.util.List"%>
<%@page import="org.springframework.ui.Model"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Home page</title>
</head>
<body>
<h1>This is home page</h1>

<%
String name=(String)request.getAttribute("name");
Integer id=(Integer)request.getAttribute("id");
List<String> phone=(List<String>)request.getAttribute("ph");
%>

<h1>hello <%=name %></h1>
<h1>Id: <%=id %></h1>

<% for( String s: phone){
%>
<h1><%=s %></h1>
<% 
}%>
</body>
</html>