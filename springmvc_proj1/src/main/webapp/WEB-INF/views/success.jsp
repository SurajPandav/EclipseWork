<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ page isELIgnored="false"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>

<h1>Name:${student.name }</h1>
<h1>ID:${student.id }</h1>
<h1>Date:${student.date }</h1>
<h1>Cources:${student.cources }</h1>
<h1>Gender:${student.gender }</h1>
<h1>Type:${student.type }</h1>
<h1>Address:${student.address.street },${student.address.city }</h1>
</body>
</html>