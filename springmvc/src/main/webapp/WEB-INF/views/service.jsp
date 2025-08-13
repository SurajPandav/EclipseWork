<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    
    <%@ page isELIgnored='false' %>
    <%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>                   
<h1>This is service page</h1>           
<h1>hello from ${serve }</h1>                      <%--accessing data using expression language --%>
<h1>id:${id}</h1>
<h1>time and date:${time }</h1>
<h1>date:${date }</h1>
<hr>
<c:forEach var="item" items="${ph }">
<h1>${item}</h1>

</c:forEach>

</body>
</html>